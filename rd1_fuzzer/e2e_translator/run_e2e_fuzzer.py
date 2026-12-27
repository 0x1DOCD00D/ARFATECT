#!/usr/bin/env python3
"""ARFATECT End-to-End Automated VLP-to-TLP Differential Compiler Fuzzer.

Pipeline (zero bug-specific templates, strict source-file air-gap):
  1. Generate N standalone, ordinary Scala 3 VLP source files (`generated/vlp/VLP_XXXX.scala`).
  2. Parse EVERY VLP `.scala` file back from disk via `vlp_ast.parse_vlp_scala`.
  3. Mechanically translate each parsed VLP AST via `tlp_translator.translate_program`
     into K1 (closed match-type + compiletime.ops), K2 (HKT type lambda),
     K4 (`inline match`/`inline if`), and K5 (dependent match-type branch-provenance witness)
     files (`generated/tlp/TLP_VLP_XXXX.scala`).
  4. Compile and run all untouched VLPs on the live JVM (`scala 3.10.1`) to obtain
     ground-truth VLP oracle outputs.
  5. Compile and run all automatically translated TLPs under `scalac 3.10.1` + `scala 3.10.1`,
     comparing every K1/K2/K4/K5 result against the VLP JVM oracle and checking
     `-Wall -Werror` zero-warning acceptance on witness bug pairs.
"""

from __future__ import annotations

import argparse
import csv
import json
import os
import shutil
import subprocess
import sys
import tempfile
import time
from collections import Counter, defaultdict
from pathlib import Path
from typing import Dict, List, Tuple

from tlp_translator import translate_program
from vlp_ast import emit_vlp_scala, parse_vlp_scala
from vlp_generator import generate_vlp_corpus


BASE_DIR = Path(__file__).resolve().parent
GEN_VLP_DIR = BASE_DIR / "generated" / "vlp"
GEN_TLP_DIR = BASE_DIR / "generated" / "tlp"
RESULTS_DIR = BASE_DIR / "results"


def find_tool(env_key: str, default_name: str, fallback: str) -> str:
    env_val = os.environ.get(env_key)
    if env_val and os.path.exists(env_val):
        return env_val
    found = shutil.which(default_name)
    if found:
        return found
    if os.path.exists(fallback):
        return fallback
    raise FileNotFoundError(f"Could not locate {default_name}")


def get_version(scalac: str) -> str:
    p = subprocess.run([scalac, "-version"], capture_output=True, text=True)
    return (p.stdout + p.stderr).strip()


def run_batch(
    scalac: str,
    scala: str,
    files: List[Path],
    driver_name: str,
    driver_code: str,
) -> Tuple[int, str, str, int, str, str, float]:
    t0 = time.perf_counter()
    with tempfile.TemporaryDirectory(prefix="arfatect_e2e_") as tmp:
        drv = os.path.join(tmp, f"{driver_name}.scala")
        with open(drv, "w", encoding="utf-8") as fh:
            fh.write(driver_code)
        cmd_c = [scalac, "-d", tmp, drv] + [str(f) for f in files]
        rc_c = subprocess.run(cmd_c, capture_output=True, text=True)
        if rc_c.returncode != 0:
            return rc_c.returncode, rc_c.stdout, rc_c.stderr, -1, "", "", time.perf_counter() - t0
        cmd_r = [scala, "-cp", tmp, "-M", driver_name]
        rc_r = subprocess.run(cmd_r, cwd=tmp, capture_output=True, text=True)
        return (
            rc_c.returncode,
            rc_c.stdout,
            rc_c.stderr,
            rc_r.returncode,
            rc_r.stdout,
            rc_r.stderr,
            time.perf_counter() - t0,
        )


def classify_discrepancy(
    category: str, boundary: str, tlp_val: str, vlp_val: str, prog_src: str
) -> str:
    """Classify an automatically discovered end-to-end discrepancy by compiler bug family."""
    if boundary == "K5_CCE":
        if category == "match_cross_numeric":
            return "Bug03_K5_CrossNumeric_Singleton_CCE"
        if "CNaN" in prog_src and ("Br2 cannot be cast to class" in tlp_val or "Br0" in tlp_val and "Br1" not in tlp_val):
            return "Bug05_K5_NaN_MatchType_CCE"
        return "Bug04_K5_SignedZero_MatchType_CCE"
    if boundary in ("K1", "K2"):
        if category in ("arith_cmp", "nested_expr_stress") and (
            (tlp_val == "true(Boolean)" and vlp_val == "false(Boolean)")
            or (tlp_val == "false(Boolean)" and vlp_val == "true(Boolean)")
            or (category == "nested_expr_stress" and "999" in vlp_val)
        ):
            return "Bug01_K1K2_OpsAny_NaN_MisReduction"
        if category in ("match_float", "nested_expr_stress"):
            if "CNaN" in prog_src and "NaN" in prog_src and tlp_val != vlp_val:
                # Distinguish call on NaN (branch 0 vs branch 2) vs call on 0.0f (branch 2 vs branch 1)
                if "case CNaN => " + tlp_val.split("(")[0] in prog_src or "case CNaNF => " + tlp_val.split("(")[0] in prog_src:
                    return "Bug05_K1K2_NaN_MatchType_Divergence"
            return "Bug04_K1K2_SignedZero_MatchType_Divergence"
        if category == "match_cross_numeric":
            return "Bug03_K1K2_CrossNumeric_MatchType_Divergence"
        return f"Other_{boundary}_Divergence"
    if boundary == "K4":
        if category in ("match_float", "nested_expr_stress"):
            if "case CNaN => " + tlp_val.split("(")[0] in prog_src or "case CNaNF => " + tlp_val.split("(")[0] in prog_src:
                return "Bug07_K4_InlineMatch_NaN_Divergence"
            return "Bug07_K4_InlineMatch_SignedZero_Divergence"
        if category == "match_cross_numeric":
            return "Bug07_K4_InlineMatch_CrossNumeric_Divergence"
        return "Other_K4_Divergence"
    return f"Other_{boundary}"


def verify_witness_wall_werror(scalac: str, tlp_file: Path) -> int:
    with tempfile.TemporaryDirectory(prefix="arfatect_werr_") as tmp:
        r = subprocess.run(
            [scalac, "-Wall", "-Werror", "-d", tmp, str(tlp_file)],
            capture_output=True,
            text=True,
        )
        return r.returncode


def main() -> int:
    parser = argparse.ArgumentParser(description="ARFATECT End-to-End VLP->TLP Fuzzer")
    parser.add_argument("--count", type=int, default=200, help="Number of VLP programs (default: 200)")
    parser.add_argument("--seed", type=int, default=42, help="PRNG seed (default: 42)")
    args = parser.parse_args()

    scalac = find_tool("SCALAC", "scalac", "/opt/homebrew/bin/scalac")
    scala = find_tool("SCALA", "scala", "/opt/homebrew/bin/scala")
    version = get_version(scalac)

    for d in (GEN_VLP_DIR, GEN_TLP_DIR, RESULTS_DIR):
        if d.exists():
            shutil.rmtree(d)
        d.mkdir(parents=True, exist_ok=True)

    print(f"Compiler: {version}")
    print(f"Generating {args.count} standalone Scala 3 VLP programs (seed={args.seed})...")

    # Step 1: Generate standalone VLP .scala files on disk
    corpus = generate_vlp_corpus(args.count, args.seed)
    vlp_files: List[Path] = []
    prog_categories: Dict[str, str] = {}
    prog_sources: Dict[str, str] = {}
    for prog in corpus:
        src = emit_vlp_scala(prog)
        p = GEN_VLP_DIR / f"{prog.prog_id}.scala"
        p.write_text(src, encoding="utf-8")
        vlp_files.append(p)
        prog_categories[prog.prog_id] = prog.category
        prog_sources[prog.prog_id] = src

    # Step 2: Air-gapped parse from disk + mechanical VLP->TLP translation
    print("Parsing VLP .scala files from disk and translating via automated VLP->TLP translator...")
    tlp_files: List[Path] = []
    k5_count = 0
    for vf in vlp_files:
        parsed_ast = parse_vlp_scala(vf.read_text(encoding="utf-8"))
        translated = translate_program(parsed_ast)
        if translated.has_k5:
            k5_count += 1
        tf = GEN_TLP_DIR / f"TLP_{translated.prog_id}.scala"
        tf.write_text(translated.k1_k2_k4_k5_scala, encoding="utf-8")
        tlp_files.append(tf)
    print(f"Translated {len(tlp_files)}/{len(vlp_files)} VLPs (K1, K2, K4 on all {len(tlp_files)}; K5 on {k5_count} match VLPs).")

    # Step 3: Execute all untouched VLPs on live JVM in batches of 50
    print("Compiling and running untouched VLPs on live JVM...")
    vlp_oracle: Dict[Tuple[str, int], str] = {}
    vlp_time = 0.0
    batch_size = 50
    for b_idx in range(0, len(vlp_files), batch_size):
        batch = vlp_files[b_idx : b_idx + batch_size]
        ids = [p.stem for p in batch]
        drv_code = (
            "object RunVLPBatch:\n"
            "  def main(args: Array[String]): Unit =\n"
            + "".join(f"    {pid}.main(Array.empty)\n" for pid in ids)
        )
        rc_c, _, err_c, rc_r, out_r, err_r, dt = run_batch(scalac, scala, batch, "RunVLPBatch", drv_code)
        vlp_time += dt
        if rc_c != 0 or rc_r != 0:
            print(f"[ERROR] VLP batch {b_idx} failed: scalac={rc_c}, scala={rc_r}")
            print(err_c[:1500])
            print(err_r[:1500])
            return 1
        for line in out_r.splitlines():
            if line.startswith("CALL|"):
                _, pid, cidx, val = line.split("|", 3)
                vlp_oracle[(pid, int(cidx))] = val
    print(f"VLP JVM oracle collected: {len(vlp_oracle)} evaluations across {len(vlp_files)} VLPs in {vlp_time:.2f}s.")

    # Step 4: Compile and run all automatically translated TLPs in batches of 50
    print("Compiling and running automatically translated TLPs (K1, K2, K4, K5) under scalac 3.10.1...")
    tlp_results: List[Tuple[str, str, int, str]] = []
    tlp_time = 0.0
    for b_idx in range(0, len(tlp_files), batch_size):
        batch = tlp_files[b_idx : b_idx + batch_size]
        objs = [p.stem for p in batch]
        drv_code = (
            "object RunTLPBatch:\n"
            "  def main(args: Array[String]): Unit =\n"
            + "".join(f"    {obj}.run()\n" for obj in objs)
        )
        rc_c, _, err_c, rc_r, out_r, err_r, dt = run_batch(scalac, scala, batch, "RunTLPBatch", drv_code)
        tlp_time += dt
        if rc_c != 0 or rc_r != 0:
            print(f"[ERROR] TLP batch {b_idx} failed: scalac={rc_c}, scala={rc_r}")
            print(err_c[:2000])
            print(err_r[:1500])
            return 1
        for line in out_r.splitlines():
            if line.startswith("TLP|"):
                _, pid, boundary, cidx, val = line.split("|", 4)
                tlp_results.append((pid, boundary, int(cidx), val))
    print(f"TLP evaluations completed: {len(tlp_results)} checks in {tlp_time:.2f}s.\n")

    # Step 5: Differential comparison against live JVM VLP oracle + internal K1 vs K2 & K1 vs K4 checks
    cat_stats: Dict[str, Dict[str, int]] = defaultdict(lambda: {"vlps": 0, "checks": 0, "discrepancies": 0})
    for pid, cat in prog_categories.items():
        cat_stats[cat]["vlps"] += 1

    boundary_stats: Dict[str, Dict[str, int]] = defaultdict(lambda: {"checks": 0, "discrepancies": 0})
    bug_counts: Counter = Counter()
    bug_witnesses: Dict[str, dict] = {}
    discrepancy_rows: List[dict] = []

    # Track K1 vs K4 internal disagreements (metamorphic split within compiler)
    by_call: Dict[Tuple[str, int], Dict[str, str]] = defaultdict(dict)

    for pid, boundary, cidx, val in tlp_results:
        cat = prog_categories[pid]
        vlp_val = vlp_oracle[(pid, cidx)]
        b_key = "K5" if boundary == "K5_CCE" else boundary
        cat_stats[cat]["checks"] += 1
        boundary_stats[b_key]["checks"] += 1
        by_call[(pid, cidx)][boundary] = val

        is_discrepancy = (boundary == "K5_CCE") or (val != vlp_val)
        if is_discrepancy:
            cat_stats[cat]["discrepancies"] += 1
            boundary_stats[b_key]["discrepancies"] += 1
            bug_cls = classify_discrepancy(cat, boundary, val, vlp_val, prog_sources[pid])
            bug_counts[bug_cls] += 1
            rec = {
                "prog_id": pid,
                "category": cat,
                "boundary": boundary,
                "call_idx": cidx,
                "bug_class": bug_cls,
                "tlp_output": val,
                "vlp_oracle": vlp_val,
                "vlp_file": f"generated/vlp/{pid}.scala",
                "tlp_file": f"generated/tlp/TLP_{pid}.scala",
            }
            discrepancy_rows.append(rec)
            if bug_cls not in bug_witnesses:
                bug_witnesses[bug_cls] = rec

    # Check K1 vs K2 consistency and K1 vs K4 internal compiler splits
    k1_vs_k2_splits = 0
    k1_vs_k4_splits = 0
    for (pid, cidx), bmap in by_call.items():
        if "K1" in bmap and "K2" in bmap and bmap["K1"] != bmap["K2"]:
            k1_vs_k2_splits += 1
        if "K1" in bmap and "K4" in bmap and bmap["K1"] != bmap["K4"]:
            k1_vs_k4_splits += 1

    # Verify -Wall -Werror on one witness translated TLP file per discovered bug class
    print("Verifying representative translated TLP witnesses under `scalac -Wall -Werror`...")
    witness_werror: Dict[str, int] = {}
    for bug_cls, rec in sorted(bug_witnesses.items()):
        tf = BASE_DIR / rec["tlp_file"]
        rc_w = verify_witness_wall_werror(scalac, tf)
        witness_werror[bug_cls] = rc_w
        print(
            f"  {bug_cls:46s} | hits={bug_counts[bug_cls]:3d} | "
            f"witness={rec['prog_id']} (call {rec['call_idx']}, -Wall -Werror rc={rc_w})"
        )
        print(f"      TLP({rec['boundary']})={rec['tlp_output']}  vs  VLP(JVM)={rec['vlp_oracle']}")

    print("\n--- Per-Category Summary ---")
    for cat in sorted(cat_stats):
        st = cat_stats[cat]
        print(f"  {cat:22s} | vlps={st['vlps']:3d} | tlp_checks={st['checks']:4d} | discrepancies={st['discrepancies']:3d}")

    print("\n--- Per-Boundary Summary ---")
    for b in ("K1", "K2", "K4", "K5"):
        st = boundary_stats[b]
        print(f"  {b:6s} | checks={st['checks']:4d} | discrepancies={st['discrepancies']:3d}")
    print(f"  Internal metamorphic splits: K1!=K2: {k1_vs_k2_splits}, K1!=K4: {k1_vs_k4_splits}")

    total_checks = sum(st["checks"] for st in boundary_stats.values())
    total_disc = sum(st["discrepancies"] for st in boundary_stats.values())
    print(
        f"\nTOTAL E2E TRANSLATED CHECKS: {total_checks} | DISCREPANCIES: {total_disc} | "
        f"DISTINCT BUG CLASSES: {len(bug_counts)} | TOTAL TIME: {vlp_time + tlp_time:.2f}s"
    )

    report = {
        "compiler_version": version,
        "seed": args.seed,
        "vlp_program_count": len(vlp_files),
        "vlp_oracle_evaluations": len(vlp_oracle),
        "total_tlp_checks": total_checks,
        "total_discrepancies": total_disc,
        "k1_vs_k2_internal_splits": k1_vs_k2_splits,
        "k1_vs_k4_internal_splits": k1_vs_k4_splits,
        "vlp_elapsed_sec": round(vlp_time, 2),
        "tlp_elapsed_sec": round(tlp_time, 2),
        "per_category": dict(cat_stats),
        "per_boundary": {b: boundary_stats[b] for b in ("K1", "K2", "K4", "K5")},
        "bug_class_counts": dict(bug_counts),
        "witness_wall_werror_rc": witness_werror,
        "witnesses": bug_witnesses,
    }
    json_path = RESULTS_DIR / "e2e_report.json"
    json_path.write_text(json.dumps(report, indent=2), encoding="utf-8")

    csv_path = RESULTS_DIR / "e2e_discrepancies.csv"
    with open(csv_path, "w", encoding="utf-8", newline="") as fh:
        w = csv.DictWriter(
            fh,
            fieldnames=[
                "prog_id",
                "category",
                "boundary",
                "call_idx",
                "bug_class",
                "tlp_output",
                "vlp_oracle",
                "vlp_file",
                "tlp_file",
            ],
        )
        w.writeheader()
        for row in discrepancy_rows:
            w.writerow(row)

    print(f"Wrote {json_path.relative_to(BASE_DIR)} and {csv_path.relative_to(BASE_DIR)}")
    return 0


if __name__ == "__main__":
    sys.exit(main())
