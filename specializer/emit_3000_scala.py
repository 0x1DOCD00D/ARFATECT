#!/usr/bin/env python3
"""emit_3000_scala.py -- generates 3,000 standalone Scala 3 source files
(each containing paired Scala 3 VLP defs, open TLP match types with SafeDiv/SafeMod
and strictness forcing, a specialized RTLO from mix, and compiler-checked summon
obligations) organized into 30 batches of 100 files under artifacts/scala_3000/."""
import json
import os
import random
import subprocess
import sys
import tempfile
import time

BASE_DIR = os.path.dirname(os.path.abspath(__file__))
if BASE_DIR not in sys.path:
    sys.path.insert(0, BASE_DIR)

from refspec import (
    BOUND,
    Budget,
    Def,
    Program,
    ScalaTL,
    Undef,
    compress,
    mix,
    run,
    sc_pat,
    sc_val,
    tname,
)
from selftest import ETA, H1DEF, H2DEF, gen_prog


def vlp_val(v):
    if type(v) is bool:
        return "true" if v else "false"
    if isinstance(v, int):
        return f"({v})" if v < 0 else str(v)
    return str(v)


def vlp_pat(p):
    if p[0] == "pvar":
        return p[1]
    if p[0] == "plit":
        return vlp_val(p[1])
    raise ValueError(f"unsupported pattern {p}")


def emit_vlp_expr(e):
    k = e[0]
    if k == "lit":
        return vlp_val(e[1])
    if k == "var":
        return e[1]
    if k == "op":
        op = e[1]
        args = [emit_vlp_expr(a) for a in e[2]]
        if op == "!":
            return f"(!{args[0]})"
        return f"({args[0]} {op} {args[1]})"
    if k == "call":
        args = ", ".join(emit_vlp_expr(a) for a in e[2])
        return f"{e[1]}({args})"
    if k == "hole":
        fn = "h1model" if e[1] == "h1" else "h2impl"
        args = ", ".join(emit_vlp_expr(a) for a in e[2])
        return f"{fn}({args})"
    if k == "let":
        return f"{{ val {e[1]}: Int = {emit_vlp_expr(e[2])}; {emit_vlp_expr(e[3])} }}"
    if k == "match":
        scrut = emit_vlp_expr(e[1])
        cases = [f"case {vlp_pat(p)} => {emit_vlp_expr(b)}" for p, b in e[2]]
        has_wild = any(p[0] == "pvar" for p, _ in e[2]) or (
            len(e[2]) == 2
            and {p[1] for p, _ in e[2] if p[0] == "plit"} == {True, False}
        )
        if not has_wild:
            cases.append('case _ => throw new MatchError("unmatched")')
        return f"({scrut} match {{ {'; '.join(cases)} }})"
    raise ValueError(f"unsupported expr {e}")


def emit_vlp_defs(P):
    lines = [
        "  // Value-level Scala 3 program (VLP)",
        "  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }",
        "  def h2impl(a: Int, b: Int): Int = a * 3 - b",
    ]
    for f, d in P.defs.items():
        ps = ", ".join(f"{x}: {BOUND[s]}" for x, s in d.params)
        lines.append(f"  def {f}({ps}): {BOUND[d.ret]} = {emit_vlp_expr(d.body)}")
    return lines


class ScalaTLGuarded(ScalaTL):
    """Scala 3 TLP emitter with Rule T6 SafeDiv/SafeMod guards and Tuple1-wrapped
    pattern variable binders compatible with Scala 3.7+ / 3.10+ match types."""

    def ty(self, e, params):
        if e[0] == "op" and e[1] in ("/", "%"):
            a = [self.ty(x, params) for x in e[2]]
            fn = "SafeDiv" if e[1] == "/" else "SafeMod"
            return f"{fn}[{a[0]}, {a[1]}]"
        if e[0] == "match" and e[2]:
            has_pvar = any(p[0] == "pvar" for p, _ in e[2])
            if has_pvar:
                cases = "; ".join(
                    f"case Tuple1[{sc_pat(p)}] => {self.ty(b, params)}"
                    for p, b in e[2]
                )
                return f"(Tuple1[{self.ty(e[1], params)}] match {{ {cases} }})"
        return super().ty(e, params)

    def source_with_vlp(self, pkg, obj, vlp_lines, extra_lines=()):
        out = [
            f"package {pkg}",
            "",
            "import scala.compiletime.ops.int.*",
            "import scala.compiletime.ops.any.{==, !=}",
            "import scala.compiletime.ops.boolean.{&&, ||, !}",
            "",
            f"object {obj}:",
        ]
        out.extend(vlp_lines)
        out.extend([
            "",
            "  // Type-level Scala 3 program (open TLP + specialized RTLO)",
            "  final class NoValue",
            "  type Stuck[X] <: Int = X match { case NoValue => Nothing }",
            "  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }",
            "  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }",
        ])
        out.extend("  " + self.definition(f) for f in self.P.defs)
        out.extend("  " + l for l in extra_lines)
        return "\n".join(out) + "\n"


def generate_and_compile(n_programs=3000, seed=20261213, batch_size=100, scalac_bin=None):
    out_root = os.path.join(BASE_DIR, "artifacts", "scala_3000")
    os.makedirs(out_root, exist_ok=True)

    r = random.Random(seed)
    batches = {}
    total_closed_checks = 0
    total_rtlo_checks = 0

    for pid in range(n_programs):
        P = gen_prog(r)
        batch_idx = pid // batch_size
        pkg = f"arfatect.gen.batch{batch_idx:02d}"
        batch_dir = os.path.join(out_root, f"batch_{batch_idx:02d}")
        os.makedirs(batch_dir, exist_ok=True)

        # Build specialized RTLO with x = 2 static and y + holes open
        res_defs = []
        res_main = None
        try:
            R, _ = mix(P, {"x": 2}, budget=20000, max_variants=6)
            C = compress(R)
            # Prefix residual function names to avoid collision with f0..f3
            prefix = "res"
            rename = {fn: prefix + fn for fn in C.defs}

            def ren_expr(expr):
                ek = expr[0]
                if ek in ("lit", "var"):
                    return expr
                if ek == "op":
                    return ("op", expr[1], [ren_expr(a) for a in expr[2]])
                if ek == "hole":
                    return ("hole", expr[1], [ren_expr(a) for a in expr[2]])
                if ek == "call":
                    return ("call", rename[expr[1]], [ren_expr(a) for a in expr[2]])
                if ek == "let":
                    return ("let", expr[1], ren_expr(expr[2]), ren_expr(expr[3]))
                if ek == "match":
                    return ("match", ren_expr(expr[1]), [(p, ren_expr(b)) for p, b in expr[2]])
                return expr

            for fn, d in C.defs.items():
                res_defs.append(Def(rename[fn], d.params, d.ret, ren_expr(d.body)))
            res_main = rename[C.main]
        except Budget:
            res_defs = []
            res_main = None

        all_defs = list(P.defs.values()) + [H1DEF, H2DEF] + res_defs
        Q = Program(all_defs, P.holes, P.main)
        tl = ScalaTLGuarded(Q, strict=True)
        B = {"h1": "H1model", "h2": "H2impl"}

        checks = ["", "// Compile-time obligations (closed TLP + specialized RTLO)"]
        for idx, x in enumerate((-1, 0, 2)):
            try:
                v = run(P, [x, 1], ETA)
                checks.append(
                    f"val closedCheck{idx} = summon[{tl.apply(P.main, B, [sc_val(x), sc_val(1)])} =:= {sc_val(v)}]"
                )
                total_closed_checks += 1
            except Undef:
                pass

        if res_main is not None:
            for idx, y in enumerate((-2, 0, 1, 4)):
                try:
                    v = run(P, [2, y], ETA)
                    rparams = Q.defs[res_main].params
                    rargs = [sc_val(y)] if rparams else []
                    checks.append(
                        f"val rtloCheck{idx} = summon[{tl.apply(res_main, B, rargs)} =:= {sc_val(v)}]"
                    )
                    total_rtlo_checks += 1
                except Undef:
                    pass

        vlp_lines = emit_vlp_defs(P)
        obj_name = f"GenProg{pid:04d}"
        src = tl.source_with_vlp(pkg, obj_name, vlp_lines, checks)
        fpath = os.path.join(batch_dir, f"{obj_name}.scala")
        with open(fpath, "w", encoding="utf-8") as fh:
            fh.write(src)
        batches.setdefault(batch_idx, []).append(fpath)

    # Write portable batch compiler driver script
    driver_path = os.path.join(out_root, "compile_all.sh")
    with open(driver_path, "w", encoding="utf-8") as sh:
        sh.write(
            "#!/usr/bin/env bash\n"
            "set -euo pipefail\n"
            'SCALAC="${SCALAC:-scalac}"\n'
            'OUT="${1:-$(mktemp -d)}"\n'
            'DIR="$(cd "$(dirname "$0")" && pwd)"\n'
            'echo "Using: $($SCALAC -version 2>&1)"\n'
            'for b in "$DIR"/batch_*; do\n'
            '  echo "Compiling $(basename "$b")..."\n'
            '  "$SCALAC" -d "$OUT" "$b"/*.scala\n'
            "done\n"
            'echo "All 30 batches (3,000 files) compiled successfully."\n'
        )
    os.chmod(driver_path, 0o755)

    report = {
        "n_programs": n_programs,
        "seed": seed,
        "batches": len(batches),
        "closed_summon_checks": total_closed_checks,
        "rtlo_summon_checks": total_rtlo_checks,
        "total_summon_checks": total_closed_checks + total_rtlo_checks,
        "compiled": False,
    }

    if scalac_bin:
        ver = subprocess.run([scalac_bin, "-version"], capture_output=True, text=True)
        ver_str = (ver.stdout + ver.stderr).strip()
        report["scalac_version"] = ver_str
        passed_batches = 0
        failed_files = []
        batch_times = []
        t_all = time.time()

        with tempfile.TemporaryDirectory(prefix="arf_scala3000_out_") as out_tmp:
            for bidx in sorted(batches):
                bfiles = batches[bidx]
                t0 = time.time()
                res = subprocess.run(
                    [scalac_bin, "-color:never", "-d", out_tmp] + bfiles,
                    capture_output=True,
                    text=True,
                )
                dt = round(time.time() - t0, 2)
                batch_times.append({"batch": bidx, "files": len(bfiles), "seconds": dt, "rc": res.returncode})
                if res.returncode == 0:
                    passed_batches += 1
                else:
                    # Isolate failing files within this batch individually
                    for bf in bfiles:
                        r1 = subprocess.run([scalac_bin, "-d", out_tmp, bf], capture_output=True, text=True)
                        if r1.returncode != 0:
                            failed_files.append({
                                "file": os.path.relpath(bf, out_root),
                                "stderr": (r1.stderr or r1.stdout).strip()[:800],
                            })

        report.update({
            "compiled": True,
            "passed_batches": passed_batches,
            "failed_file_count": len(failed_files),
            "passed_file_count": n_programs - len(failed_files),
            "total_seconds": round(time.time() - t_all, 2),
            "batch_times": batch_times,
            "failed_files": failed_files,
        })

    summary_path = os.path.join(BASE_DIR, "artifacts", "results", "scalac_3000_summary.json")
    os.makedirs(os.path.dirname(summary_path), exist_ok=True)
    with open(summary_path, "w", encoding="utf-8") as sf:
        json.dump(report, sf, indent=2)

    print(json.dumps({k: v for k, v in report.items() if k not in ("batch_times", "failed_files")}, indent=2))
    if report.get("failed_files"):
        print("Sample failures (up to 5):")
        for ff in report["failed_files"][:5]:
            print(" ", ff["file"], "->", ff["stderr"].splitlines()[0:3])


if __name__ == "__main__":
    sb = sys.argv[1] if len(sys.argv) > 1 else None
    generate_and_compile(scalac_bin=sb)
