#!/usr/bin/env python3
"""export_artifacts.py -- deterministically exports all 3,000 synthesized programs
and all intermediate specialization, compression, binding-time analysis,
continuation-form, and differential verification results."""
import csv
import gzip
import json
import os
import random
import sys
from collections import defaultdict

BASE_DIR = os.path.dirname(os.path.abspath(__file__))
if BASE_DIR not in sys.path:
    sys.path.insert(0, BASE_DIR)

from refspec import (
    Budget,
    D,
    S,
    ScalaTL,
    bta,
    cform,
    cform_program,
    closure,
    compress,
    holes_of,
    link,
    mix,
    show_prog,
    size,
)
from selftest import ETA, H1DEF, H2DEF, dparams_used, gen_prog, outcome
from cformcheck import in_T


def export_all(n_programs=3000, seed=20261213, out_dir=None):
    if out_dir is None:
        out_dir = os.path.join(BASE_DIR, "artifacts")
    os.makedirs(out_dir, exist_ok=True)

    prog_jsonl_path = os.path.join(out_dir, f"synthesized_programs_{n_programs}.jsonl")
    inter_gz_path = os.path.join(out_dir, f"intermediate_results_{n_programs}.jsonl.gz")
    csv_path = os.path.join(out_dir, f"program_summary_{n_programs}.csv")
    metrics_path = os.path.join(out_dir, "summary_metrics.json")

    r = random.Random(seed)
    global_stats = defaultdict(int)
    cform_over = []

    with (
        open(prog_jsonl_path, "w", encoding="utf-8") as prog_f,
        gzip.open(inter_gz_path, "wt", encoding="utf-8", compresslevel=9) as inter_f,
        open(csv_path, "w", newline="", encoding="utf-8") as csv_f,
    ):
        writer = csv.writer(csv_f)
        writer.writerow([
            "program_id",
            "total_ast_nodes",
            "reachable_defs",
            "reachable_holes",
            "checks_passed",
            "val_outcomes",
            "undef_outcomes",
            "bta_static_hits",
            "mix_budget_hits",
            "cform_budget_hits",
            "sum_residual_nodes",
            "sum_cform_nodes",
            "max_cform_growth_pct",
        ])

        for pid in range(n_programs):
            P = gen_prog(r)
            total_nodes = sum(size(d.body) for d in P.defs.values())
            reach_defs, reach_holes = closure(P, P.main)
            scala_src = ScalaTL(P).source(f"GenProg{pid:04d}")

            prog_f.write(json.dumps({
                "program_id": pid,
                "seed": seed,
                "total_ast_nodes": total_nodes,
                "reachable_defs": sorted(reach_defs),
                "reachable_holes": sorted(reach_holes),
                "source": show_prog(P),
                "scala_open_tlp": scala_src,
            }) + "\n")

            p_checks = 0
            p_val = 0
            p_undef = 0
            p_bta_static = 0
            p_mix_budget = 0
            p_cform_budget = 0
            p_sum_res = 0
            p_sum_cf = 0
            p_max_growth = 100

            variants = [
                ("open", P, ETA),
                ("linked", link(P, {"h1": H1DEF, "h2": H2DEF}), {}),
                ("half", link(P, {"h1": H1DEF}), ETA),
            ]
            for label, Q, eta in variants:
                for x in (-1, 0, 2):
                    assert outcome(Q, [x, 1], eta) == outcome(P, [x, 1], ETA), "link"

                for st in (("x",), ("y",), ("x", "y"), ()):
                    for sx in (-1, 0, 2, 5):
                        sv = {"x": sx, "y": 3 - sx}
                        static = {p: sv[p] for p in st}
                        div, res = bta(Q, [S if p in st else D for p in ("x", "y")])
                        rec = {
                            "program_id": pid,
                            "variant": label,
                            "static_params": list(st),
                            "static_vals": static,
                            "bta_main": res[Q.main],
                        }
                        try:
                            R, _ = mix(Q, static, budget=20000, max_variants=6)
                        except Budget:
                            global_stats["mix-budget"] += 1
                            p_mix_budget += 1
                            rec["mix_budget_exceeded"] = True
                            inter_f.write(json.dumps(rec) + "\n")
                            continue

                        C = compress(R)
                        body = C.defs[C.main].body
                        dparams = C.defs[C.main].params
                        sz_r = size(R.defs[R.main].body)
                        sz_c = size(body)
                        global_stats["specializations"] += 1

                        cf_in_t_raw = None
                        cf_in_t_norm = None
                        cform_exceeded = False
                        if sz_c <= 4000:
                            e1 = cform(body)
                            cf_in_t_raw = in_T(e1)
                            global_stats["cf-in-T" if cf_in_t_raw else "cf-not-in-T"] += 1
                        else:
                            global_stats["skipped-large"] += 1

                        try:
                            K = cform_program(C)
                            kb = K.defs[K.main].body
                            cf_in_t_norm = in_T(kb)
                            callfree = len(C.defs) == 1
                            if callfree:
                                global_stats["callfree"] += 1
                                if cf_in_t_norm:
                                    global_stats["callfree-normalized-in-T"] += 1
                            else:
                                global_stats["with-residual-functions"] += 1
                                if cf_in_t_norm:
                                    global_stats["with-functions-normalized-in-T"] += 1
                        except Budget:
                            K = C
                            kb = body
                            cform_exceeded = True
                            global_stats["cform-budget"] += 1
                            p_cform_budget += 1
                            cform_over.append({
                                "program_id": pid,
                                "variant": label,
                                "static_params": list(st),
                                "static_vals": static,
                                "residual_nodes": sz_c,
                                "raw_cform_nodes": size(e1) if sz_c <= 4000 else None,
                                "residual_defs": len(C.defs),
                            })

                        sz_k = size(kb)
                        growth = sz_k * 100 // max(1, sz_c)
                        p_max_growth = max(p_max_growth, growth)
                        global_stats["max-growth-x100"] = max(global_stats["max-growth-x100"], growth)
                        global_stats["size-residual"] += sz_c
                        global_stats["size-cform"] += sz_k
                        p_sum_res += sz_c
                        p_sum_cf += sz_k

                        dyn_outcomes = []
                        for dx in (-2, 0, 1, 4):
                            full = [sv[p] if p in st else dx for p in ("x", "y")]
                            dyn = [dx for p in ("x", "y") if p not in st]
                            o = outcome(Q, full, eta)
                            assert outcome(R, dyn, eta) == o, "mix"
                            assert outcome(C, dyn, eta) == o, "compress"
                            assert outcome(K, dyn, eta) == o, "cform"
                            global_stats["checked"] += 1
                            global_stats[o[0]] += 1
                            p_checks += 1
                            if o[0] == "val":
                                p_val += 1
                            else:
                                p_undef += 1
                            dyn_outcomes.append([dx, o[0], o[1] if o[0] == "val" else None])

                        if res[Q.main] == S:
                            assert not holes_of(body) and not dparams_used(body, dparams), "bta"
                            global_stats["bta-static"] += 1
                            p_bta_static += 1

                        rec.update({
                            "mix_nodes": sz_r,
                            "compressed_nodes": sz_c,
                            "cform_nodes": sz_k,
                            "residual_defs": len(C.defs),
                            "cform_in_T_raw": cf_in_t_raw,
                            "cform_in_T_norm": cf_in_t_norm,
                            "cform_budget_exceeded": cform_exceeded,
                            "outcomes": dyn_outcomes,
                        })
                        # Include verbatim residual & continuation-form text for primary split and budget blowups
                        if (label == "open" and st == ("x",) and sx == 2) or cform_exceeded:
                            rec["compressed_source"] = show_prog(C)
                            rec["cform_source"] = show_prog(K)
                        inter_f.write(json.dumps(rec) + "\n")

            writer.writerow([
                pid,
                total_nodes,
                len(reach_defs),
                ";".join(sorted(reach_holes)),
                p_checks,
                p_val,
                p_undef,
                p_bta_static,
                p_mix_budget,
                p_cform_budget,
                p_sum_res,
                p_sum_cf,
                p_max_growth,
            ])

    summary = {
        "n_programs": n_programs,
        "seed": seed,
        "stats": dict(global_stats),
        "cform_budget_cases": cform_over,
    }
    with open(metrics_path, "w", encoding="utf-8") as mf:
        json.dump(summary, mf, indent=2, sort_keys=True)
    print(json.dumps(summary["stats"], indent=2, sort_keys=True))


if __name__ == "__main__":
    n = int(sys.argv[1]) if len(sys.argv) > 1 else 3000
    export_all(n)
