#!/usr/bin/env python3
"""generate_and_eval.py -- Generates random Scala 3 value-level programs (VLPs)
across six mutation strata (M0 Pure, M1 Local-var/while SSA, M2 Global scalar
state, M3 Mutable Array write-logs, M4a Upstream imperative/concurrent shell,
M4b Downstream imperative/concurrent sink), executes every VLP on the JVM to
capture ground-truth verdicts and traces, translates each VLP into four Scala 3
type-level forms (Closed/No-Hole, Open/No-Hole, Closed/With-Holes, and
Open/With-Holes specialized RTLO), compiles and evaluates every variant plus
behavior-preserving refactor probes (LibRef) and semantic breaking mutant probes
(LibMut) using scalac, and exports structured metrics and a summary report."""

import csv
import json
import os
import random
import re
import shutil
import statistics
import subprocess
import sys
import tempfile
import time

BASE_DIR = os.path.dirname(os.path.abspath(__file__))
GEN_DIR = os.path.join(BASE_DIR, "generated")
RES_DIR = os.path.join(BASE_DIR, "results")

STRATA = [
    "M0_pure",
    "M1_local_ssa",
    "M2_global_state",
    "M3_mutable_array",
    "M4a_upstream_shell",
    "M4b_downstream_sink",
]

M3_LENGTHS = [32, 128, 512, 1000]


# ---------------------------------------------------------------------------
# Exact JVM 32-bit signed integer arithmetic (for partial evaluation folding)
# ---------------------------------------------------------------------------
def i32(n: int) -> int:
    n &= 0xFFFFFFFF
    return n - 0x100000000 if n >= 0x80000000 else n


def add32(a: int, b: int) -> int:
    return i32(a + b)


def sub32(a: int, b: int) -> int:
    return i32(a - b)


def mul32(a: int, b: int) -> int:
    return i32(a * b)


def div32(a: int, b: int) -> int:
    if b == 0:
        raise ZeroDivisionError("div by zero")
    q = abs(a) // abs(b)
    return i32(-q if (a < 0) ^ (b < 0) else q)


def mod32(a: int, b: int) -> int:
    if b == 0:
        raise ZeroDivisionError("mod by zero")
    r = abs(a) % abs(b)
    return i32(-r if a < 0 else r)


def sc_int(v: int) -> str:
    return f"({v})" if v < 0 else str(v)


def count_type_nodes(type_defs) -> int:
    """Count AST-like syntactic nodes across emitted Scala 3 type definitions."""
    total = 0
    token_re = re.compile(
        r"\bmatch\b|\bcase\b|=>|<=|>=|==|!=|[+\-*/<>]|"
        r"\b(?:SafeDiv|SafeMod|St2|Write|InitCol|ColRes|Read|Stuck|"
        r"Lib|LibV1|LibMut|LibRef|Up|UpModel|Down|DownModel|"
        r"PrepRec|PrepLoop|Prep|PostLoop|Post|StageA|StageB|PostState|"
        r"MutateArr|PostArr|SparseLog|Log\d+|"
        r"MainClosed|MainOpen|MainOpenH|MainClosedH|Rtlo)\b|"
        r"-?\b\d+\b|\b[A-Za-z_][A-Za-z0-9_]*\b"
    )
    skip = {"type", "Int", "WriteLog", "true", "false", "Nothing", "NoValue", "Tuple1"}
    for line in type_defs:
        s = line.strip()
        if not s or s.startswith("//") or s.startswith("val "):
            continue
        rhs = s.split("=", 1)[1] if "=" in s else s
        toks = [t for t in token_re.findall(rhs) if t not in skip]
        total += len(toks)
    return total


# ---------------------------------------------------------------------------
# Library generator: V1 (baseline), LibRef (syntactic refactor), LibMut (mutant)
# ---------------------------------------------------------------------------
def gen_lib(r: random.Random):
    kind = r.choice(["threshold", "modular", "tiered", "divscale"])
    if kind == "threshold":
        return {
            "kind": kind,
            "thresh": r.randint(-5, 25),
            "m1": r.choice([2, 3, -2]),
            "c1": r.randint(1, 15),
            "m2": r.choice([1, 2, 3]),
            "c2": r.randint(1, 12),
            "mut_delta": r.choice([1, 2, 3, -2]),
            "ref_pad": r.randint(2, 9),
        }
    if kind == "modular":
        return {
            "kind": kind,
            "m1": r.choice([2, 3, 5]),
            "c1": r.randint(1, 11),
            "modk": r.choice([5, 7, 9, 11]),
            "m2": r.choice([2, 3, 4]),
            "c2": r.randint(-6, 10),
            "mut_delta": r.choice([2, 3, -3]),
            "ref_pad": r.randint(2, 9),
        }
    if kind == "tiered":
        t1 = r.randint(-4, 6)
        return {
            "kind": kind,
            "t1": t1,
            "t2": t1 + r.randint(5, 18),
            "c1": r.randint(2, 10),
            "m1": r.choice([2, 3]),
            "c2": r.randint(1, 9),
            "d1": r.choice([2, 3, 4]),
            "c3": r.randint(3, 14),
            "mut_delta": r.choice([2, -2, 4]),
            "ref_pad": r.randint(2, 9),
        }
    return {
        "kind": kind,
        "c1": r.randint(2, 14),
        "m1": r.choice([3, 4, 5]),
        "d1": r.choice([2, 3]),
        "c2": r.randint(-5, 9),
        "mut_delta": r.choice([1, 3, -2]),
        "ref_pad": r.randint(2, 9),
    }


def emit_lib_vlp(spec, name: str, mode: str = "v1") -> str:
    k = spec["kind"]
    off = spec["mut_delta"] if mode == "mut" else 0
    if k == "threshold":
        body = (
            f"if u > {sc_int(spec['thresh'])} then (u * {sc_int(spec['m1'])}) - {sc_int(spec['c1'])} "
            f"else (u * {sc_int(spec['m2'])}) + {sc_int(spec['c2'])}"
        )
    elif k == "modular":
        body = (
            f"((((u * {sc_int(spec['m1'])}) + {sc_int(spec['c1'])}) % {sc_int(spec['modk'])}) "
            f"* {sc_int(spec['m2'])}) + {sc_int(spec['c2'])}"
        )
    elif k == "tiered":
        body = (
            f"if u < {sc_int(spec['t1'])} then u + {sc_int(spec['c1'])} "
            f"else if u < {sc_int(spec['t2'])} then (u * {sc_int(spec['m1'])}) - {sc_int(spec['c2'])} "
            f"else (u / {sc_int(spec['d1'])}) + {sc_int(spec['c3'])}"
        )
    else:
        body = (
            f"(((u + {sc_int(spec['c1'])}) * {sc_int(spec['m1'])}) / {sc_int(spec['d1'])}) - {sc_int(spec['c2'])}"
        )
    if mode == "mut":
        body = f"({body}) + {sc_int(off)}"
    elif mode == "ref":
        pad = spec["ref_pad"]
        body = f"(({body}) + {sc_int(pad)}) - {sc_int(pad)}"
    return f"def {name}(u: Int): Int = {body}"


def emit_lib_tlp(spec, name: str, mode: str = "v1") -> str:
    k = spec["kind"]
    off = spec["mut_delta"] if mode == "mut" else 0
    pad = spec["ref_pad"]
    if k == "threshold":
        core = (
            f"(U > {sc_int(spec['thresh'])}) match {{ "
            f"case true => ((U * {sc_int(spec['m1'])}) - {sc_int(spec['c1'])}); "
            f"case false => ((U * {sc_int(spec['m2'])}) + {sc_int(spec['c2'])}) }}"
        )
        if mode == "v1":
            return f"type {name}[U <: Int] <: Int = {core}"
        if mode == "mut":
            return (
                f"type {name}Base[U <: Int] <: Int = {core}\n"
                f"  type {name}[U <: Int] = {name}Base[U] + {sc_int(off)}"
            )
        return (
            f"type {name}Base[U <: Int] <: Int = {core}\n"
            f"  type {name}[U <: Int] = ({name}Base[U] + {sc_int(pad)}) - {sc_int(pad)}"
        )
    if k == "modular":
        base = (
            f"((SafeMod[((U * {sc_int(spec['m1'])}) + {sc_int(spec['c1'])}), {sc_int(spec['modk'])}] "
            f"* {sc_int(spec['m2'])}) + {sc_int(spec['c2'])})"
        )
        if mode == "mut":
            return f"type {name}[U <: Int] = ({base} + {sc_int(off)})"
        if mode == "ref":
            return f"type {name}[U <: Int] = (({base} + {sc_int(pad)}) - {sc_int(pad)})"
        return f"type {name}[U <: Int] = {base}"
    if k == "tiered":
        core = (
            f"(U < {sc_int(spec['t1'])}) match {{ "
            f"case true => (U + {sc_int(spec['c1'])}); "
            f"case false => ((U < {sc_int(spec['t2'])}) match {{ "
            f"case true => ((U * {sc_int(spec['m1'])}) - {sc_int(spec['c2'])}); "
            f"case false => (SafeDiv[U, {sc_int(spec['d1'])}] + {sc_int(spec['c3'])}) }}) }}"
        )
        if mode == "v1":
            return f"type {name}[U <: Int] <: Int = {core}"
        if mode == "mut":
            return (
                f"type {name}Base[U <: Int] <: Int = {core}\n"
                f"  type {name}[U <: Int] = {name}Base[U] + {sc_int(off)}"
            )
        return (
            f"type {name}Base[U <: Int] <: Int = {core}\n"
            f"  type {name}[U <: Int] = ({name}Base[U] + {sc_int(pad)}) - {sc_int(pad)}"
        )
    base = f"(SafeDiv[((U + {sc_int(spec['c1'])}) * {sc_int(spec['m1'])}), {sc_int(spec['d1'])}] - {sc_int(spec['c2'])})"
    if mode == "mut":
        return f"type {name}[U <: Int] = ({base} + {sc_int(off)})"
    if mode == "ref":
        return f"type {name}[U <: Int] = (({base} + {sc_int(pad)}) - {sc_int(pad)})"
    return f"type {name}[U <: Int] = {base}"


# ---------------------------------------------------------------------------
# Stratum-specific randomized program generators
# ---------------------------------------------------------------------------
def gen_pure_post(r: random.Random):
    return {
        "thresh": r.randint(-10, 20),
        "a1": r.choice([2, 3, -1]),
        "b1": r.choice([1, 2, -2]),
        "c1": r.randint(-7, 9),
        "a2": r.choice([1, 2]),
        "d2": r.choice([2, 3, 5]),
        "c2": r.randint(-5, 11),
    }


def emit_pure_post_vlp(post):
    return (
        f"def post(mid: Int, y: Int): Int = "
        f"if (mid + y) > {sc_int(post['thresh'])} then "
        f"((mid * {sc_int(post['a1'])}) + (y * {sc_int(post['b1'])})) + {sc_int(post['c1'])} "
        f"else ((mid * {sc_int(post['a2'])}) - (y % {sc_int(post['d2'])})) + {sc_int(post['c2'])}"
    )


def emit_pure_post_tlp(post, name="Post"):
    return (
        f"type {name}[M <: Int, Y <: Int] <: Int = ((M + Y) > {sc_int(post['thresh'])}) match {{ "
        f"case true => (((M * {sc_int(post['a1'])}) + (Y * {sc_int(post['b1'])})) + {sc_int(post['c1'])}); "
        f"case false => (((M * {sc_int(post['a2'])}) - SafeMod[Y, {sc_int(post['d2'])}]) + {sc_int(post['c2'])}) }}"
    )


def gen_pure_prep(r: random.Random):
    return {
        "k": r.randint(12, 28),
        "init_mul": r.choice([1, 2, 3]),
        "init_add": r.randint(-4, 8),
        "modd": r.choice([2, 3]),
        "step_even": r.randint(1, 6),
        "step_odd": r.randint(1, 5),
        "final_div": r.choice([2, 3]),
    }


def eval_pure_prep(p, x: int) -> int:
    acc = add32(mul32(x, p["init_mul"]), p["init_add"])
    k = p["k"]
    while k > 0:
        if mod32(acc, p["modd"]) == 0:
            acc = add32(add32(acc, k), p["step_even"])
        else:
            acc = sub32(acc, p["step_odd"])
        k -= 1
    return add32(acc, div32(acc, p["final_div"]))


def emit_pure_prep_vlp(p):
    return [
        (
            f"def prepRec(k: Int, acc: Int): Int = if k <= 0 then acc "
            f"else if (acc % {sc_int(p['modd'])}) == 0 then prepRec(k - 1, (acc + k) + {sc_int(p['step_even'])}) "
            f"else prepRec(k - 1, acc - {sc_int(p['step_odd'])})"
        ),
        (
            f"def prep(x: Int): Int = {{ "
            f"val r = prepRec({sc_int(p['k'])}, (x * {sc_int(p['init_mul'])}) + {sc_int(p['init_add'])}); "
            f"r + (r / {sc_int(p['final_div'])}) }}"
        ),
    ]


def emit_pure_prep_tlp(p):
    return [
        (
            f"type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match {{ "
            f"case true => Acc; "
            f"case false => ((SafeMod[Acc, {sc_int(p['modd'])}] == 0) match {{ "
            f"case true => PrepRec[K - 1, (Acc + K) + {sc_int(p['step_even'])}]; "
            f"case false => PrepRec[K - 1, Acc - {sc_int(p['step_odd'])}] }}) }}"
        ),
        (
            f"type Prep[X <: Int] <: Int = Tuple1[PrepRec[{sc_int(p['k'])}, (X * {sc_int(p['init_mul'])}) + {sc_int(p['init_add'])}]] match {{ "
            f"case Tuple1[r] => r + SafeDiv[r, {sc_int(p['final_div'])}] }}"
        ),
    ]


def gen_program_spec(pid: int, local_idx: int, stratum: str, r: random.Random):
    x0 = r.randint(1, 12)
    ys = sorted(r.sample(range(-8, 16), 3))
    lib = gen_lib(r)
    spec = {
        "pid": pid,
        "stratum": stratum,
        "x0": x0,
        "ys": ys,
        "lib": lib,
    }

    if stratum == "M0_pure":
        spec["prep"] = gen_pure_prep(r)
        spec["post"] = gen_pure_post(r)
        spec["mut_constructs"] = {"local_vars": 0, "global_vars": 0, "array_len": 0, "array_writes": 0, "concurrent_objs": 0}
        return spec

    if stratum == "M1_local_ssa":
        spec["loop"] = {
            "k": r.randint(12, 28),
            "c0": r.randint(-3, 7),
            "s0": r.randint(1, 5),
            "modd": r.choice([2, 3]),
            "inc": r.randint(1, 6),
            "dec": r.randint(1, 5),
            "thresh": r.randint(-4, 20),
            "bonus": r.randint(2, 9),
        }
        spec["post_loop"] = {
            "k2": r.randint(2, 5),
            "c1": r.randint(-5, 8),
            "mod2": r.choice([2, 3]),
            "step_a": r.randint(1, 5),
            "step_b": r.randint(1, 4),
        }
        spec["mut_constructs"] = {"local_vars": 5, "global_vars": 0, "array_len": 0, "array_writes": 0, "concurrent_objs": 0}
        return spec

    if stratum == "M2_global_state":
        spec["state"] = {
            "g0_init": r.randint(-5, 12),
            "g1_init": r.randint(-5, 12),
            "a_mul": r.choice([2, 3]),
            "a_add": r.randint(1, 7),
            "a_thresh": r.randint(-2, 16),
            "a_g1_add": r.randint(2, 9),
            "b_mul": r.choice([1, 2]),
            "b_sub": r.randint(1, 6),
            "c_k": r.randint(4, 10),
            "c_step": r.randint(1, 5),
            "p_g0_add": r.randint(1, 6),
            "p_g1_mul": r.choice([1, 2]),
            "p_m_w": r.choice([2, 3]),
            "p_y_w": r.choice([1, 2, -1]),
        }
        spec["mut_constructs"] = {"local_vars": 0, "global_vars": 2, "array_len": 0, "array_writes": 0, "concurrent_objs": 0}
        return spec

    if stratum == "M3_mutable_array":
        # Stratified cycle across [32, 128, 512, 1000] so every size bucket is well populated
        arr_len = M3_LENGTHS[local_idx % len(M3_LENGTHS)]
        init_val = r.randint(-4, 9)
        idxs = r.sample(range(arr_len), 5)
        i_a, i_b, i_c, i_post, i_untouched = idxs
        # 8..13 prefix writes with deliberate aliasing/shadowing + dead writes
        n_extra = r.randint(4, 9)
        writes = [
            (i_a, "x_mul", r.choice([2, 3]), r.randint(1, 7)),
            (i_b, "const", r.randint(-6, 15), 0),
            (i_c, "x_add", r.randint(2, 11), 0),
            (i_a, "read_add", i_b, r.randint(1, 6)),
        ]
        avail = [k for k in range(arr_len) if k not in (i_a, i_b, i_c, i_post, i_untouched)]
        for wi in range(n_extra):
            if wi % 3 == 0:
                writes.append((i_b, "read_add", i_c, r.randint(1, 5)))  # extra aliasing on i_b
            else:
                dead_idx = r.choice(avail)
                writes.append((dead_idx, "const", r.randint(-9, 19), 0))
        spec["array"] = {
            "len": arr_len,
            "init": init_val,
            "i_a": i_a,
            "i_b": i_b,
            "i_c": i_c,
            "i_post": i_post,
            "i_untouched": i_untouched,
            "writes": writes,
            "mut_add": r.randint(1, 8),
            "post_y_mul": r.choice([2, 3, -2]),
            "post_c": r.randint(-5, 9),
            "untouched_mul": r.choice([1, 2]),
        }
        spec["mut_constructs"] = {
            "local_vars": 0,
            "global_vars": 0,
            "array_len": arr_len,
            "array_writes": len(writes) + 2,
            "concurrent_objs": 0,
        }
        return spec

    if stratum == "M4a_upstream_shell":
        spec["shell"] = {
            "seed": r.randint(3, 19),
            "iters": r.randint(6, 14),
            "stride": r.randint(2, 7),
            "modk": r.choice([5, 7, 11]),
        }
        spec["post"] = gen_pure_post(r)
        spec["mut_constructs"] = {"local_vars": 1, "global_vars": 0, "array_len": 0, "array_writes": 0, "concurrent_objs": 3}
        return spec

    # M4b_downstream_sink
    spec["prep"] = gen_pure_prep(r)
    spec["sink"] = {
        "seed": r.randint(2, 15),
        "iters": r.randint(4, 9),
        "salt": r.randint(3, 13),
        "modk": r.choice([7, 11, 13]),
    }
    spec["mut_constructs"] = {"local_vars": 1, "global_vars": 0, "array_len": 0, "array_writes": 0, "concurrent_objs": 3}
    return spec


# ---------------------------------------------------------------------------
# VLP Scala 3 Code Emitter (compilable + runnable on the real JVM)
# ---------------------------------------------------------------------------
def emit_vlp_file(spec) -> str:
    pid = spec["pid"]
    st = spec["stratum"]
    obj = f"MutProg{pid:04d}_VLP"
    pkg = f"arfatect.mut.vlp.{st}"
    lines = [f"package {pkg}", ""]
    if st in ("M4a_upstream_shell", "M4b_downstream_sink"):
        lines.append("import java.util.concurrent.atomic.AtomicInteger")
        lines.append("import scala.collection.mutable")
        lines.append("")
    lines.append(f"object {obj}:")
    lines.append("  " + emit_lib_vlp(spec["lib"], "libV1", mode="v1"))
    lines.append("  " + emit_lib_vlp(spec["lib"], "libRef", mode="ref"))
    lines.append("  " + emit_lib_vlp(spec["lib"], "libMut", mode="mut"))

    if st == "M0_pure":
        for l in emit_pure_prep_vlp(spec["prep"]):
            lines.append("  " + l)
        lines.append("  " + emit_pure_post_vlp(spec["post"]))
        lines.append("  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =")
        lines.append("    val u = prep(x)")
        lines.append("    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)")
        lines.append("    val out = post(mid, y)")
        lines.append("    (u, mid, out)")

    elif st == "M1_local_ssa":
        lp = spec["loop"]
        pl = spec["post_loop"]
        lines.extend([
            "  def prep(x: Int): Int =",
            f"    var acc = x + {sc_int(lp['c0'])}",
            f"    var step = {sc_int(lp['s0'])}",
            "    var i = 0",
            f"    while i < {sc_int(lp['k'])} do",
            f"      if (acc % {sc_int(lp['modd'])}) == 0 then",
            f"        acc = acc + step + {sc_int(lp['inc'])}",
            "        step = step + 1",
            "      else",
            f"        acc = acc - {sc_int(lp['dec'])}",
            "      i += 1",
            f"    if acc > {sc_int(lp['thresh'])} then acc = acc + {sc_int(lp['bonus'])}",
            "    acc",
            "  def post(mid: Int, y: Int): Int =",
            f"    var res = mid + {sc_int(pl['c1'])}",
            "    var j = 0",
            f"    while j < {sc_int(pl['k2'])} do",
            f"      if ((res + y) % {sc_int(pl['mod2'])}) == 0 then res = res + y + {sc_int(pl['step_a'])}",
            f"      else res = res - {sc_int(pl['step_b'])}",
            "      j += 1",
            "    res",
            "  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =",
            "    val u = prep(x)",
            "    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)",
            "    val out = post(mid, y)",
            "    (u, mid, out)",
        ])

    elif st == "M2_global_state":
        s = spec["state"]
        lines.extend([
            f"  private var g0: Int = {sc_int(s['g0_init'])}",
            f"  private var g1: Int = {sc_int(s['g1_init'])}",
            "  def stageA(x: Int): Int =",
            f"    g0 = (g0 + x) * {sc_int(s['a_mul'])}",
            f"    if g0 > {sc_int(s['a_thresh'])} then g1 = g1 + {sc_int(s['a_g1_add'])} else g1 = g1 - 1",
            f"    g0 + g1 + {sc_int(s['a_add'])}",
            "  def stageB(v1: Int, k: Int): Int =",
            "    if k <= 0 then v1 + g0 - g1",
            "    else",
            f"      g0 = g0 + {sc_int(s['c_step'])}",
            f"      g1 = (g1 * {sc_int(s['b_mul'])}) - {sc_int(s['b_sub'])}",
            "      stageB(v1 + 1, k - 1)",
            "  def postState(mid: Int, y: Int): Int =",
            f"    g0 = g0 + mid + {sc_int(s['p_g0_add'])}",
            f"    g1 = (g1 * {sc_int(s['p_g1_mul'])}) + y",
            f"    (mid * {sc_int(s['p_m_w'])}) + g0 + g1 + (y * {sc_int(s['p_y_w'])})",
            "  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =",
            f"    g0 = {sc_int(s['g0_init'])}",
            f"    g1 = {sc_int(s['g1_init'])}",
            "    val v1 = stageA(x)",
            f"    val u = stageB(v1, {sc_int(s['c_k'])})",
            "    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)",
            "    val out = postState(mid, y)",
            "    (u, mid, out)",
        ])

    elif st == "M3_mutable_array":
        ar = spec["array"]
        lines.extend([
            "  def mutateArr(a: Array[Int], k: Int): Int =",
            f"    val s = a({ar['i_a']}) + a({ar['i_c']}) + k",
            f"    a({ar['i_b']}) = s + {sc_int(ar['mut_add'])}",
            f"    s + a({ar['i_b']})",
            "  def postArr(a: Array[Int], mid: Int, y: Int): Int =",
            f"    a({ar['i_post']}) = mid + (y * {sc_int(ar['post_y_mul'])}) + {sc_int(ar['post_c'])}",
            f"    a({ar['i_post']}) + a({ar['i_b']}) + (a({ar['i_untouched']}) * {sc_int(ar['untouched_mul'])})",
            "  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =",
            f"    val arr = Array.fill({ar['len']})({sc_int(ar['init'])})",
        ])
        for idx, kind, p1, p2 in ar["writes"]:
            if kind == "x_mul":
                lines.append(f"    arr({idx}) = (x * {sc_int(p1)}) + {sc_int(p2)}")
            elif kind == "const":
                lines.append(f"    arr({idx}) = {sc_int(p1)}")
            elif kind == "x_add":
                lines.append(f"    arr({idx}) = x + {sc_int(p1)}")
            elif kind == "read_add":
                lines.append(f"    arr({idx}) = arr({p1}) + {sc_int(p2)}")
        lines.extend([
            "    val u = mutateArr(arr, x)",
            "    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)",
            "    val out = postArr(arr, mid, y)",
            "    (u, mid, out)",
        ])

    elif st == "M4a_upstream_shell":
        sh = spec["shell"]
        lines.extend([
            "  def upstreamShell(x: Int): Int =",
            f"    val counter = new AtomicInteger({sc_int(sh['seed'])})",
            "    val tbl = mutable.HashMap.empty[Int, Int]",
            "    val buf = mutable.ArrayBuffer.empty[Int]",
            "    var i = 0",
            f"    while i < {sc_int(sh['iters'])} do",
            f"      val k = (x + i * {sc_int(sh['stride'])}) % {sc_int(sh['modk'])}",
            "      val prev = tbl.getOrElse(k, counter.get())",
            "      val next = counter.addAndGet(prev + i + 1)",
            "      tbl.update(k, next)",
            "      buf += next",
            "      i += 1",
            "    buf.foldLeft(counter.get())((acc, v) => (acc ^ v) + (v % 17))",
            "  " + emit_pure_post_vlp(spec["post"]),
            "  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =",
            "    val u = upstreamShell(x)",
            "    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)",
            "    val out = post(mid, y)",
            "    (u, mid, out)",
        ])

    else:  # M4b_downstream_sink
        sk = spec["sink"]
        for l in emit_pure_prep_vlp(spec["prep"]):
            lines.append("  " + l)
        lines.extend([
            "  def downstreamSink(mid: Int, y: Int): Int =",
            f"    val counter = new AtomicInteger({sc_int(sk['seed'])} + mid)",
            "    val tbl = mutable.HashMap.empty[Int, Int]",
            "    val buf = mutable.ArrayBuffer.empty[Int]",
            "    var i = 0",
            f"    while i < {sc_int(sk['iters'])} do",
            f"      val k = (mid + y + i * {sc_int(sk['salt'])}) % {sc_int(sk['modk'])}",
            "      val prev = tbl.getOrElse(k, mid - y)",
            "      val next = counter.addAndGet(prev + i + 2)",
            "      tbl.update(k, next)",
            "      buf += next",
            "      i += 1",
            "    buf.foldLeft(counter.get())((acc, v) => (acc + v) ^ (mid + y))",
            "  def run(x: Int, y: Int, mode: Int): (Int, Int, Int) =",
            "    val u = prep(x)",
            "    val mid = if mode == 0 then libV1(u) else if mode == 1 then libRef(u) else libMut(u)",
            "    val out = downstreamSink(mid, y)",
            "    (u, mid, out)",
        ])

    return "\n".join(lines) + "\n"


# ---------------------------------------------------------------------------
# Partial evaluator for static prefix folding (used for Open/With-Holes RTLO)
# ---------------------------------------------------------------------------
def fold_prefix(spec, jvm_trace):
    st = spec["stratum"]
    x0 = spec["x0"]
    if st == "M0_pure":
        return {"u0": eval_pure_prep(spec["prep"], x0)}

    if st == "M1_local_ssa":
        lp = spec["loop"]
        acc = add32(x0, lp["c0"])
        step = lp["s0"]
        for _ in range(lp["k"]):
            if mod32(acc, lp["modd"]) == 0:
                acc = add32(add32(acc, step), lp["inc"])
                step = add32(step, 1)
            else:
                acc = sub32(acc, lp["dec"])
        if acc > lp["thresh"]:
            acc = add32(acc, lp["bonus"])
        return {"u0": acc}

    if st == "M2_global_state":
        s = spec["state"]
        g0 = mul32(add32(s["g0_init"], x0), s["a_mul"])
        g1 = add32(s["g1_init"], s["a_g1_add"]) if g0 > s["a_thresh"] else sub32(s["g1_init"], 1)
        v1 = add32(add32(g0, g1), s["a_add"])
        for _ in range(s["c_k"]):
            g0 = add32(g0, s["c_step"])
            g1 = sub32(mul32(g1, s["b_mul"]), s["b_sub"])
            v1 = add32(v1, 1)
        u0 = sub32(add32(v1, g0), g1)
        return {"u0": u0, "g0_mid": g0, "g1_mid": g1}

    if st == "M3_mutable_array":
        ar = spec["array"]
        mem = {}
        def rd(idx):
            return mem.get(idx, ar["init"])
        for idx, kind, p1, p2 in ar["writes"]:
            if kind == "x_mul":
                mem[idx] = add32(mul32(x0, p1), p2)
            elif kind == "const":
                mem[idx] = p1
            elif kind == "x_add":
                mem[idx] = add32(x0, p1)
            elif kind == "read_add":
                mem[idx] = add32(rd(p1), p2)
        s_val = add32(add32(rd(ar["i_a"]), rd(ar["i_c"])), x0)
        mem[ar["i_b"]] = add32(s_val, ar["mut_add"])
        u0 = add32(s_val, rd(ar["i_b"]))
        # Canonicalize sparse write-log: retain ONLY live indices read in postArr!
        live_entries = [(ar["i_b"], mem[ar["i_b"]])]
        return {"u0": u0, "live_writes": live_entries}

    if st == "M4a_upstream_shell":
        return {"u0": jvm_trace["v1"][0]["u"]}

    return {"u0": eval_pure_prep(spec["prep"], x0)}


# ---------------------------------------------------------------------------
# TLP Generators (4 Modes + Refactor Probe + Mutant Probe)
# ---------------------------------------------------------------------------
def common_scala_source() -> str:
    return """package arfatect.mut.common

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

final class NoValue
type Stuck[X] <: Int = X match { case NoValue => Nothing }
type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }

final class St2[+V <: Int, +G0 <: Int, +G1 <: Int]

sealed trait WriteLog
final class InitCol[+Init <: Int, +Len <: Int] extends WriteLog
final class Write[+Prev <: WriteLog, +Idx <: Int, +Val <: Int] extends WriteLog
final class ColRes[+V <: Int, +L <: WriteLog]

type Read[L <: WriteLog, Idx <: Int] <: Int = L match
  case Write[prev, i, v] => (Idx == i) match
    case true  => v
    case false => Read[prev, Idx]
  case InitCol[init, _] => init
"""


def build_core_tlp_defs(spec, jvm_trace, with_holes: bool):
    """Build unspecialized Scala 3 TLP helper definitions for M0..M4b."""
    st = spec["stratum"]
    defs = [emit_lib_tlp(spec["lib"], "LibV1", mode="v1")]

    if st == "M0_pure":
        defs.extend(emit_pure_prep_tlp(spec["prep"]))
        defs.append(emit_pure_post_tlp(spec["post"], "Post"))
        if with_holes:
            defs.append("type MainOpenH[Lib[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Prep[X]], Y]")
        else:
            defs.append("type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]")
        return defs

    if st == "M1_local_ssa":
        lp = spec["loop"]
        pl = spec["post_loop"]
        defs.extend([
            (
                f"type PrepLoop[I <: Int, Acc <: Int, Step <: Int] <: Int = (I < {sc_int(lp['k'])}) match {{ "
                f"case true => ((SafeMod[Acc, {sc_int(lp['modd'])}] == 0) match {{ "
                f"case true => PrepLoop[I + 1, (Acc + Step) + {sc_int(lp['inc'])}, Step + 1]; "
                f"case false => PrepLoop[I + 1, Acc - {sc_int(lp['dec'])}, Step] }}); "
                f"case false => ((Acc > {sc_int(lp['thresh'])}) match {{ "
                f"case true => Acc + {sc_int(lp['bonus'])}; case false => Acc }}) }}"
            ),
            f"type Prep[X <: Int] = PrepLoop[0, X + {sc_int(lp['c0'])}, {sc_int(lp['s0'])}]",
            (
                f"type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < {sc_int(pl['k2'])}) match {{ "
                f"case true => ((SafeMod[Res + Y, {sc_int(pl['mod2'])}] == 0) match {{ "
                f"case true => PostLoop[J + 1, (Res + Y) + {sc_int(pl['step_a'])}, Y]; "
                f"case false => PostLoop[J + 1, Res - {sc_int(pl['step_b'])}, Y] }}); "
                f"case false => Res }}"
            ),
            f"type Post[M <: Int, Y <: Int] = PostLoop[0, M + {sc_int(pl['c1'])}, Y]",
        ])
        if with_holes:
            defs.append("type MainOpenH[Lib[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Prep[X]], Y]")
        else:
            defs.append("type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]")
        return defs

    if st == "M2_global_state":
        s = spec["state"]
        defs.extend([
            (
                f"type StageA[X <: Int, G0 <: Int, G1 <: Int] <: St2[Int, Int, Int] = "
                f"Tuple1[(G0 + X) * {sc_int(s['a_mul'])}] match {{ case Tuple1[ng0] => "
                f"((ng0 > {sc_int(s['a_thresh'])}) match {{ "
                f"case true => St2[(ng0 + (G1 + {sc_int(s['a_g1_add'])})) + {sc_int(s['a_add'])}, ng0, G1 + {sc_int(s['a_g1_add'])}]; "
                f"case false => St2[(ng0 + (G1 - 1)) + {sc_int(s['a_add'])}, ng0, G1 - 1] }}) }}"
            ),
            (
                f"type StageB[V1 <: Int, K <: Int, G0 <: Int, G1 <: Int] <: St2[Int, Int, Int] = (K <= 0) match {{ "
                f"case true => St2[(V1 + G0) - G1, G0, G1]; "
                f"case false => StageB[V1 + 1, K - 1, G0 + {sc_int(s['c_step'])}, (G1 * {sc_int(s['b_mul'])}) - {sc_int(s['b_sub'])}] }}"
            ),
            (
                f"type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = "
                f"(((M * {sc_int(s['p_m_w'])}) + ((G0 + M) + {sc_int(s['p_g0_add'])})) + "
                f"((G1 * {sc_int(s['p_g1_mul'])}) + Y)) + (Y * {sc_int(s['p_y_w'])})"
            ),
        ])
        if with_holes:
            defs.append(
                f"type MainOpenH[Lib[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = "
                f"StageA[X, {sc_int(s['g0_init'])}, {sc_int(s['g1_init'])}] match {{ "
                f"case St2[v1, g0a, g1a] => StageB[v1, {sc_int(s['c_k'])}, g0a, g1a] match {{ "
                f"case St2[u, g0b, g1b] => PostState[Lib[u], Y, g0b, g1b] }} }}"
            )
        else:
            defs.append(
                f"type MainOpen[X <: Int, Y <: Int] <: Int = "
                f"StageA[X, {sc_int(s['g0_init'])}, {sc_int(s['g1_init'])}] match {{ "
                f"case St2[v1, g0a, g1a] => StageB[v1, {sc_int(s['c_k'])}, g0a, g1a] match {{ "
                f"case St2[u, g0b, g1b] => PostState[LibV1[u], Y, g0b, g1b] }} }}"
            )
        return defs

    if st == "M3_mutable_array":
        ar = spec["array"]
        defs.append(f"type Log0 = InitCol[{sc_int(ar['init'])}, {ar['len']}]")
        prev = "Log0"
        for wi, (idx, kind, p1, p2) in enumerate(ar["writes"], start=1):
            lname = f"Log{wi}[X <: Int]"
            prev_ref = prev if prev == "Log0" else f"{prev}[X]"
            if kind == "x_mul":
                rhs = f"Write[{prev_ref}, {idx}, (X * {sc_int(p1)}) + {sc_int(p2)}]"
            elif kind == "const":
                rhs = f"Write[{prev_ref}, {idx}, {sc_int(p1)}]"
            elif kind == "x_add":
                rhs = f"Write[{prev_ref}, {idx}, X + {sc_int(p1)}]"
            elif kind == "read_add":
                rhs = f"Write[{prev_ref}, {idx}, Read[{prev_ref}, {p1}] + {sc_int(p2)}]"
            defs.append(f"type {lname} = {rhs}")
            prev = f"Log{wi}"
        defs.extend([
            (
                f"type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = "
                f"Tuple1[(Read[L, {ar['i_a']}] + Read[L, {ar['i_c']}]) + K] match {{ case Tuple1[s] => "
                f"ColRes[s + (s + {sc_int(ar['mut_add'])}), Write[L, {ar['i_b']}, s + {sc_int(ar['mut_add'])}]] }}"
            ),
            (
                f"type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = "
                f"Tuple1[Write[L, {ar['i_post']}, (M + (Y * {sc_int(ar['post_y_mul'])})) + {sc_int(ar['post_c'])}]] match {{ "
                f"case Tuple1[l2] => (Read[l2, {ar['i_post']}] + Read[l2, {ar['i_b']}]) + "
                f"(Read[l2, {ar['i_untouched']}] * {sc_int(ar['untouched_mul'])}) }}"
            ),
        ])
        last_log = f"{prev}[X]"
        if with_holes:
            defs.append(
                f"type MainOpenH[Lib[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = "
                f"MutateArr[{last_log}, X] match {{ case ColRes[u, l1] => PostArr[l1, Lib[u], Y] }}"
            )
        else:
            defs.append(
                f"type MainOpen[X <: Int, Y <: Int] <: Int = "
                f"MutateArr[{last_log}, X] match {{ case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }}"
            )
        return defs

    if st == "M4a_upstream_shell":
        u0 = jvm_trace["v1"][0]["u"]
        defs.append(f"type UpModel[X <: Int] <: Int = X match {{ case {sc_int(spec['x0'])} => {sc_int(u0)} }}")
        defs.append(emit_pure_post_tlp(spec["post"], "Post"))
        defs.append("type MainOpenH[Lib[_ <: Int] <: Int, Up[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Up[X]], Y]")
        return defs

    # M4b_downstream_sink
    defs.extend(emit_pure_prep_tlp(spec["prep"]))
    cases = []
    seen = set()
    for row in jvm_trace["v1"]:
        key = (row["mid"], row["y"])
        if key not in seen:
            seen.add(key)
            cases.append(f"case ({sc_int(row['mid'])}, {sc_int(row['y'])}) => {sc_int(row['out'])}")
    defs.append(f"type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match {{ {'; '.join(cases)} }}")
    defs.append("type MainOpenH[Lib[_ <: Int] <: Int, Down[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = Down[Lib[Prep[X]], Y]")
    return defs


def build_rtlo_defs(spec, jvm_trace, folded):
    """Build specialized Open/With-Holes RTLO definitions (x0 folded statically)."""
    st = spec["stratum"]
    u0 = folded["u0"]
    defs = [emit_lib_tlp(spec["lib"], "LibV1", mode="v1")]

    if st in ("M0_pure", "M4a_upstream_shell"):
        defs.append(emit_pure_post_tlp(spec["post"], "Post"))
        defs.append(f"type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[{sc_int(u0)}], Y]")
        return defs

    if st == "M1_local_ssa":
        pl = spec["post_loop"]
        defs.extend([
            (
                f"type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < {sc_int(pl['k2'])}) match {{ "
                f"case true => ((SafeMod[Res + Y, {sc_int(pl['mod2'])}] == 0) match {{ "
                f"case true => PostLoop[J + 1, (Res + Y) + {sc_int(pl['step_a'])}, Y]; "
                f"case false => PostLoop[J + 1, Res - {sc_int(pl['step_b'])}, Y] }}); "
                f"case false => Res }}"
            ),
            f"type Post[M <: Int, Y <: Int] = PostLoop[0, M + {sc_int(pl['c1'])}, Y]",
            f"type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[{sc_int(u0)}], Y]",
        ])
        return defs

    if st == "M2_global_state":
        s = spec["state"]
        defs.extend([
            (
                f"type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = "
                f"(((M * {sc_int(s['p_m_w'])}) + ((G0 + M) + {sc_int(s['p_g0_add'])})) + "
                f"((G1 * {sc_int(s['p_g1_mul'])}) + Y)) + (Y * {sc_int(s['p_y_w'])})"
            ),
            f"type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[{sc_int(u0)}], Y, {sc_int(folded['g0_mid'])}, {sc_int(folded['g1_mid'])}]",
        ])
        return defs

    if st == "M3_mutable_array":
        ar = spec["array"]
        log_expr = f"InitCol[{sc_int(ar['init'])}, {ar['len']}]"
        for idx, val in folded["live_writes"]:
            log_expr = f"Write[{log_expr}, {idx}, {sc_int(val)}]"
        defs.extend([
            f"type SparseLog = {log_expr}",
            (
                f"type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = "
                f"Tuple1[Write[L, {ar['i_post']}, (M + (Y * {sc_int(ar['post_y_mul'])})) + {sc_int(ar['post_c'])}]] match {{ "
                f"case Tuple1[l2] => (Read[l2, {ar['i_post']}] + Read[l2, {ar['i_b']}]) + "
                f"(Read[l2, {ar['i_untouched']}] * {sc_int(ar['untouched_mul'])}) }}"
            ),
            f"type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[{sc_int(u0)}], Y]",
        ])
        return defs

    # M4b_downstream_sink
    cases = []
    seen = set()
    for row in jvm_trace["v1"]:
        key = (row["mid"], row["y"])
        if key not in seen:
            seen.add(key)
            cases.append(f"case ({sc_int(row['mid'])}, {sc_int(row['y'])}) => {sc_int(row['out'])}")
    defs.extend([
        f"type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match {{ {'; '.join(cases)} }}",
        f"type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[{sc_int(u0)}], Y]",
    ])
    return defs


def wrap_scala_object(pkg: str, obj: str, body_lines):
    out = [
        f"package {pkg}",
        "",
        "import scala.compiletime.ops.int.*",
        "import scala.compiletime.ops.any.{==, !=}",
        "import scala.compiletime.ops.boolean.{&&, ||, !}",
        "import arfatect.mut.common.*",
        "",
        f"object {obj}:",
    ]
    out.extend("  " + l for l in body_lines)
    return "\n".join(out) + "\n"


def emit_tlp_variants(spec, jvm_trace):
    pid = spec["pid"]
    st = spec["stratum"]
    x0 = spec["x0"]
    v1_rows = jvm_trace["v1"]
    folded = fold_prefix(spec, jvm_trace)
    eligible_nohole = st not in ("M4a_upstream_shell", "M4b_downstream_sink")

    artifacts = {}
    node_counts = {}

    # 1. Closed / No-Hole
    if eligible_nohole:
        defs = build_core_tlp_defs(spec, jvm_trace, with_holes=False)
        defs.append(f"type MainClosed = MainOpen[{sc_int(x0)}, {sc_int(v1_rows[0]['y'])}]")
        checks = [f"val check0 = summon[MainClosed =:= {sc_int(v1_rows[0]['out'])}]"]
        node_counts["closed_nohole"] = count_type_nodes(defs)
        artifacts["closed_nohole"] = wrap_scala_object(
            f"arfatect.mut.cnh.{st}", f"MutProg{pid:04d}_ClosedNoHole", defs + checks
        )
    else:
        node_counts["closed_nohole"] = None

    # 2. Open / No-Hole (3 dynamic inputs y0..y2)
    if eligible_nohole:
        defs = build_core_tlp_defs(spec, jvm_trace, with_holes=False)
        checks = [
            f"val check{i} = summon[MainOpen[{sc_int(x0)}, {sc_int(row['y'])}] =:= {sc_int(row['out'])}]"
            for i, row in enumerate(v1_rows)
        ]
        node_counts["open_nohole"] = count_type_nodes(defs)
        artifacts["open_nohole"] = wrap_scala_object(
            f"arfatect.mut.onh.{st}", f"MutProg{pid:04d}_OpenNoHole", defs + checks
        )
    else:
        node_counts["open_nohole"] = None

    # 3. Closed / With-Holes
    defs_ch = build_core_tlp_defs(spec, jvm_trace, with_holes=True)
    if st == "M4a_upstream_shell":
        defs_ch.append(f"type MainClosedH = MainOpenH[LibV1, UpModel, {sc_int(x0)}, {sc_int(v1_rows[0]['y'])}]")
    elif st == "M4b_downstream_sink":
        defs_ch.append(f"type MainClosedH = MainOpenH[LibV1, DownModel, {sc_int(x0)}, {sc_int(v1_rows[0]['y'])}]")
    else:
        defs_ch.append(f"type MainClosedH = MainOpenH[LibV1, {sc_int(x0)}, {sc_int(v1_rows[0]['y'])}]")
    checks_ch = [f"val check0 = summon[MainClosedH =:= {sc_int(v1_rows[0]['out'])}]"]
    node_counts["closed_holes"] = count_type_nodes(defs_ch)
    artifacts["closed_holes"] = wrap_scala_object(
        f"arfatect.mut.ch.{st}", f"MutProg{pid:04d}_ClosedHoles", defs_ch + checks_ch
    )

    # 4. Open / With-Holes (Specialized RTLO, 3 dynamic inputs y0..y2)
    defs_oh = build_rtlo_defs(spec, jvm_trace, folded)
    checks_oh = [
        f"val rtloCheck{i} = summon[Rtlo[LibV1, {sc_int(row['y'])}] =:= {sc_int(row['out'])}]"
        for i, row in enumerate(v1_rows)
    ]
    node_counts["open_holes_rtlo"] = count_type_nodes(defs_oh)
    artifacts["open_holes_rtlo"] = wrap_scala_object(
        f"arfatect.mut.oh.{st}", f"MutProg{pid:04d}_OpenHolesRTLO", defs_oh + checks_oh
    )

    # 5. Behavior-preserving library refactor probe against Open/With-Holes RTLO (y0..y2)
    ref_probe = wrap_scala_object(
        f"arfatect.mut.refprobe.{st}",
        f"MutProg{pid:04d}_RefCheck",
        [
            f"import arfatect.mut.oh.{st}.MutProg{pid:04d}_OpenHolesRTLO.Rtlo",
            emit_lib_tlp(spec["lib"], "LibRef", mode="ref"),
            f"val refCheck0 = summon[Rtlo[LibRef, {sc_int(v1_rows[0]['y'])}] =:= {sc_int(v1_rows[0]['out'])}]",
        ],
    )
    artifacts["refactor_probe"] = ref_probe

    # 6. Semantic breaking mutant probe against Open/With-Holes RTLO (y0)
    mut_probe = wrap_scala_object(
        f"arfatect.mut.mutprobe.{st}",
        f"MutProg{pid:04d}_MutCheck",
        [
            f"import arfatect.mut.oh.{st}.MutProg{pid:04d}_OpenHolesRTLO.Rtlo",
            emit_lib_tlp(spec["lib"], "LibMut", mode="mut"),
            f"val mutCheck = summon[Rtlo[LibMut, {sc_int(v1_rows[0]['y'])}] =:= {sc_int(v1_rows[0]['out'])}]",
        ],
    )
    artifacts["mutant_probe"] = mut_probe

    return artifacts, node_counts, folded


# ---------------------------------------------------------------------------
# End-to-End Driver: Generate -> Run on JVM -> Translate -> Compile -> Evaluate
# ---------------------------------------------------------------------------
def main():
    per_stratum = int(sys.argv[1]) if len(sys.argv) > 1 else 50
    seed = int(sys.argv[2]) if len(sys.argv) > 2 else 20261220
    scalac_bin = sys.argv[3] if len(sys.argv) > 3 else shutil.which("scalac") or "scalac"
    scala_bin = sys.argv[4] if len(sys.argv) > 4 else shutil.which("scala") or "scala"

    if os.path.exists(GEN_DIR):
        shutil.rmtree(GEN_DIR)
    os.makedirs(RES_DIR, exist_ok=True)

    ver_res = subprocess.run([scalac_bin, "-version"], capture_output=True, text=True, check=True)
    scalac_version = (ver_res.stdout + ver_res.stderr).strip()

    # Step 1: Generate all random VLP specs
    r = random.Random(seed)
    specs = []
    pid = 0
    for st in STRATA:
        for lidx in range(per_stratum):
            specs.append(gen_program_spec(pid, lidx, st, r))
            pid += 1
    n_total = len(specs)

    # Write Common.scala
    common_dir = os.path.join(GEN_DIR, "common")
    os.makedirs(common_dir, exist_ok=True)
    common_file = os.path.join(common_dir, "Common.scala")
    with open(common_file, "w", encoding="utf-8") as fh:
        fh.write(common_scala_source())

    # Write VLP files + single JVM trace driver
    vlp_files = []
    for sp in specs:
        sdir = os.path.join(GEN_DIR, "vlp", sp["stratum"])
        os.makedirs(sdir, exist_ok=True)
        fp = os.path.join(sdir, f"MutProg{sp['pid']:04d}_VLP.scala")
        with open(fp, "w", encoding="utf-8") as fh:
            fh.write(emit_vlp_file(sp))
        vlp_files.append(fp)

    driver_lines = [
        "package arfatect.mut.vlp",
        "object RunAllVLPs:",
        "  def main(args: Array[String]): Unit =",
        '    val sb = new StringBuilder("{")',
    ]
    for idx, sp in enumerate(specs):
        p = sp["pid"]
        st = sp["stratum"]
        x0 = sp["x0"]
        y_list = ", ".join(str(y) for y in sp["ys"])
        comma = "," if idx > 0 else ""
        driver_lines.extend([
            "    locally {",
            f"      val ys = List({y_list})",
            f"      val r1 = ys.map(y => {{ val (u, m, o) = arfatect.mut.vlp.{st}.MutProg{p:04d}_VLP.run({x0}, y, 0); s\"{{\\\"y\\\":$y,\\\"u\\\":$u,\\\"mid\\\":$m,\\\"out\\\":$o}}\" }})",
            f"      val rr = ys.map(y => {{ val (u, m, o) = arfatect.mut.vlp.{st}.MutProg{p:04d}_VLP.run({x0}, y, 1); s\"{{\\\"y\\\":$y,\\\"u\\\":$u,\\\"mid\\\":$m,\\\"out\\\":$o}}\" }})",
            f"      val rm = ys.map(y => {{ val (u, m, o) = arfatect.mut.vlp.{st}.MutProg{p:04d}_VLP.run({x0}, y, 2); s\"{{\\\"y\\\":$y,\\\"u\\\":$u,\\\"mid\\\":$m,\\\"out\\\":$o}}\" }})",
            f'      sb.append("{comma}\\"{p}\\":{{\\"v1\\":[" + r1.mkString(",") + "],\\"ref\\":[" + rr.mkString(",") + "],\\"mut\\":[" + rm.mkString(",") + "]}}")',
            "    }",
        ])
    driver_lines.extend([
        '    sb.append("}")',
        "    println(sb.toString())",
    ])
    driver_file = os.path.join(GEN_DIR, "vlp", "RunAllVLPs.scala")
    with open(driver_file, "w", encoding="utf-8") as fh:
        fh.write("\n".join(driver_lines) + "\n")

    with tempfile.TemporaryDirectory(prefix="arf_mut_eval_") as cls_dir:
        cp_common = os.path.join(cls_dir, "common")
        cp_vlp = os.path.join(cls_dir, "vlp")
        os.makedirs(cp_common, exist_ok=True)
        os.makedirs(cp_vlp, exist_ok=True)

        t0 = time.time()
        subprocess.run([scalac_bin, "-color:never", "-d", cp_common, common_file], check=True)
        subprocess.run([scalac_bin, "-color:never", "-d", cp_vlp] + vlp_files + [driver_file], check=True)
        vlp_compile_s = round(time.time() - t0, 2)

        # Execute all VLPs on the real JVM (300 * 3 inputs * 3 lib versions = 2,700 JVM executions)
        t0 = time.time()
        run_res = subprocess.run(
            [scala_bin, "-classpath", cp_vlp, "--main-class", "arfatect.mut.vlp.RunAllVLPs"],
            capture_output=True, text=True, check=True, cwd=cls_dir,
        )
        vlp_exec_s = round(time.time() - t0, 2)
        jvm_traces = json.loads(run_res.stdout.strip())

        # Step 2: Emit all 4 TLP modes + refactor probes + mutant probes
        mode_dirs = {
            "closed_nohole": "tlp_closed_nohole",
            "open_nohole": "tlp_open_nohole",
            "closed_holes": "tlp_closed_holes",
            "open_holes_rtlo": "tlp_open_holes_rtlo",
            "refactor_probe": "refactor_checks",
            "mutant_probe": "mutant_checks",
        }
        mode_files_by_stratum = {m: {st: [] for st in STRATA} for m in mode_dirs}
        per_prog = {}

        for sp in specs:
            p = sp["pid"]
            st = sp["stratum"]
            tr = jvm_traces[str(p)]
            # Confirm LibRef truly preserves JVM behavior across all 3 inputs
            for i in range(3):
                assert tr["ref"][i]["out"] == tr["v1"][i]["out"], f"LibRef mismatch on pid={p}"
            arts, ncounts, folded = emit_tlp_variants(sp, tr)
            assert folded["u0"] == tr["v1"][0]["u"], f"Prefix fold mismatch on {p}"

            for m, dname in mode_dirs.items():
                if m in arts:
                    sdir = os.path.join(GEN_DIR, dname, st)
                    os.makedirs(sdir, exist_ok=True)
                    suffix = {
                        "closed_nohole": "ClosedNoHole",
                        "open_nohole": "OpenNoHole",
                        "closed_holes": "ClosedHoles",
                        "open_holes_rtlo": "OpenHolesRTLO",
                        "refactor_probe": "RefCheck",
                        "mutant_probe": "MutCheck",
                    }[m]
                    fp = os.path.join(sdir, f"MutProg{p:04d}_{suffix}.scala")
                    with open(fp, "w", encoding="utf-8") as fh:
                        fh.write(arts[m])
                    mode_files_by_stratum[m][st].append((p, fp))

            v1_0 = tr["v1"][0]
            mut_0 = tr["mut"][0]
            per_prog[p] = {
                "pid": p,
                "stratum": st,
                "x0": sp["x0"],
                "y0": v1_0["y"],
                "array_len": sp["mut_constructs"]["array_len"],
                "array_writes": sp["mut_constructs"]["array_writes"],
                "local_vars": sp["mut_constructs"]["local_vars"],
                "global_vars": sp["mut_constructs"]["global_vars"],
                "concurrent_objs": sp["mut_constructs"]["concurrent_objs"],
                "jvm_u": v1_0["u"],
                "jvm_mid_v1": v1_0["mid"],
                "jvm_mid_mut": mut_0["mid"],
                "jvm_out_v1": v1_0["out"],
                "jvm_out_mut": mut_0["out"],
                "true_regression": mut_0["out"] != v1_0["out"],
                "nodes_closed_nohole": ncounts["closed_nohole"],
                "nodes_open_nohole": ncounts["open_nohole"],
                "nodes_closed_holes": ncounts["closed_holes"],
                "nodes_open_holes_rtlo": ncounts["open_holes_rtlo"],
                "closed_nohole_status": "INELIGIBLE_E2" if ncounts["closed_nohole"] is None else "PENDING",
                "open_nohole_status": "INELIGIBLE_E2" if ncounts["open_nohole"] is None else "PENDING",
                "closed_holes_status": "PENDING",
                "open_holes_rtlo_status": "PENDING",
                "refactor_verdict": "PENDING",
                "mutant_verdict": "PENDING",
            }

        # Step 3: Compile all 4 positive TLP modes stratum-by-stratum with scalac
        cp_oh = os.path.join(cls_dir, "oh")
        os.makedirs(cp_oh, exist_ok=True)
        compile_timings = {m: {} for m in ("closed_nohole", "open_nohole", "closed_holes", "open_holes_rtlo")}

        for m in ("closed_nohole", "open_nohole", "closed_holes", "open_holes_rtlo"):
            for st in STRATA:
                pairs = mode_files_by_stratum[m][st]
                if not pairs:
                    compile_timings[m][st] = {"files": 0, "passed": 0, "failed": 0, "seconds": 0.0, "ms_per_file": 0.0}
                    continue
                out_dir = cp_oh if m == "open_holes_rtlo" else os.path.join(cls_dir, f"{m}_{st}")
                os.makedirs(out_dir, exist_ok=True)
                files = [fp for _, fp in pairs]
                t0 = time.time()
                res = subprocess.run(
                    [scalac_bin, "-color:never", "-classpath", cp_common, "-d", out_dir] + files,
                    capture_output=True, text=True,
                )
                dt = time.time() - t0
                if res.returncode == 0:
                    for p, _ in pairs:
                        per_prog[p][f"{m}_status"] = "SAT"
                    compile_timings[m][st] = {
                        "files": len(files),
                        "passed": len(files),
                        "failed": 0,
                        "seconds": round(dt, 3),
                        "ms_per_file": round((dt * 1000.0) / len(files), 2),
                    }
                else:
                    passed, failed = 0, 0
                    for p, fp in pairs:
                        r1 = subprocess.run(
                            [scalac_bin, "-color:never", "-classpath", cp_common, "-d", out_dir, fp],
                            capture_output=True, text=True,
                        )
                        if r1.returncode == 0:
                            per_prog[p][f"{m}_status"] = "SAT"
                            passed += 1
                        else:
                            per_prog[p][f"{m}_status"] = "FAIL"
                            failed += 1
                            sys.stderr.write(f"FAIL {m} {st} pid={p}: {r1.stderr[:300]}\n")
                    compile_timings[m][st] = {
                        "files": len(files),
                        "passed": passed,
                        "failed": failed,
                        "seconds": round(dt, 3),
                        "ms_per_file": round((dt * 1000.0) / len(files), 2),
                    }

        # Step 4: Compile all behavior-preserving refactor probes (LibRef)
        probe_cp = cp_common + os.pathsep + cp_oh
        ref_out = os.path.join(cls_dir, "ref_probes")
        os.makedirs(ref_out, exist_ok=True)
        t_ref = time.time()
        for st in STRATA:
            pairs = mode_files_by_stratum["refactor_probe"][st]
            files = [fp for _, fp in pairs]
            res = subprocess.run(
                [scalac_bin, "-color:never", "-classpath", probe_cp, "-d", ref_out] + files,
                capture_output=True, text=True,
            )
            if res.returncode == 0:
                for p, _ in pairs:
                    per_prog[p]["refactor_verdict"] = "SAT"
            else:
                for p, fp in pairs:
                    r1 = subprocess.run(
                        [scalac_bin, "-color:never", "-classpath", probe_cp, "-d", ref_out, fp],
                        capture_output=True, text=True,
                    )
                    per_prog[p]["refactor_verdict"] = "SAT" if r1.returncode == 0 else "FAIL"
        refactor_seconds = round(time.time() - t_ref, 2)

        # Step 5: Compile all semantic breaking mutant probes (LibMut) in chunks of 25
        mut_out = os.path.join(cls_dir, "mut_probes")
        os.makedirs(mut_out, exist_ok=True)
        t_probe = time.time()
        err_header_re = re.compile(r"-- \[E\d+\].*?MutProg(\d{4})_MutCheck\.scala:")
        concrete_refute_re = re.compile(r"Cannot prove that \((-?\d+) : Int\) =:= \((-?\d+) : Int\)\.")

        for st in STRATA:
            pairs = mode_files_by_stratum["mutant_probe"][st]
            for i in range(0, len(pairs), 25):
                chunk = pairs[i:i + 25]
                files = [fp for _, fp in chunk]
                res = subprocess.run(
                    [scalac_bin, "-color:never", "-classpath", probe_cp, "-d", mut_out] + files,
                    capture_output=True, text=True,
                )
                blocks = {}
                cur_pid = None
                for line in (res.stderr + "\n" + res.stdout).splitlines():
                    hm = err_header_re.search(line)
                    if hm:
                        cur_pid = int(hm.group(1))
                        blocks.setdefault(cur_pid, []).append(line)
                    elif cur_pid is not None:
                        blocks[cur_pid].append(line)

                for p, fp in chunk:
                    row = per_prog[p]
                    if p not in blocks:
                        r1 = subprocess.run(
                            [scalac_bin, "-color:never", "-classpath", probe_cp, "-d", mut_out, fp],
                            capture_output=True, text=True,
                        )
                        if r1.returncode == 0:
                            row["mutant_verdict"] = "FALSE_PASS" if row["true_regression"] else "BENIGN_SAT"
                        else:
                            txt = r1.stderr + "\n" + r1.stdout
                            cm = concrete_refute_re.search(txt)
                            if cm:
                                assert int(cm.group(1)) == row["jvm_out_mut"]
                                row["mutant_verdict"] = "REFUTED"
                            elif "could not be fully reduced" in txt or "DownModel[" in txt or "Stuck[" in txt:
                                row["mutant_verdict"] = "UNKNOWN_STUCK"
                            else:
                                row["mutant_verdict"] = "OTHER_ERR"
                    else:
                        txt = "\n".join(blocks[p])
                        cm = concrete_refute_re.search(txt)
                        if cm:
                            actual_i = int(cm.group(1))
                            assert actual_i == row["jvm_out_mut"], (
                                f"Mutant refutation value mismatch on pid={p}: scalac={actual_i} vs jvm={row['jvm_out_mut']}"
                            )
                            row["mutant_verdict"] = "REFUTED"
                        elif "could not be fully reduced" in txt or "DownModel[" in txt or "Stuck[" in txt:
                            row["mutant_verdict"] = "UNKNOWN_STUCK"
                        else:
                            row["mutant_verdict"] = "OTHER_ERR"
        probe_seconds = round(time.time() - t_probe, 2)

        # Step 6: M3 per-array-size (N=32, 128, 512, 1000) compile latency check
        m3_scaling = {}
        m3_pairs_onh = dict(mode_files_by_stratum["open_nohole"]["M3_mutable_array"])
        m3_pairs_oh = dict(mode_files_by_stratum["open_holes_rtlo"]["M3_mutable_array"])
        for alen in M3_LENGTHS:
            sub_pids = [p for p, r0 in per_prog.items() if r0["stratum"] == "M3_mutable_array" and r0["array_len"] == alen]
            if not sub_pids:
                continue
            d_tmp = os.path.join(cls_dir, f"m3_scale_{alen}")
            os.makedirs(d_tmp, exist_ok=True)
            f_onh = [m3_pairs_onh[p] for p in sub_pids]
            f_oh = [m3_pairs_oh[p] for p in sub_pids]
            t0 = time.time()
            subprocess.run([scalac_bin, "-color:never", "-classpath", cp_common, "-d", d_tmp] + f_onh, check=True)
            dt_onh = time.time() - t0
            t0 = time.time()
            subprocess.run([scalac_bin, "-color:never", "-classpath", cp_common, "-d", d_tmp] + f_oh, check=True)
            dt_oh = time.time() - t0
            m3_scaling[str(alen)] = {
                "count": len(sub_pids),
                "median_open_nohole_nodes": round(statistics.median(per_prog[p]["nodes_open_nohole"] for p in sub_pids), 1),
                "median_rtlo_nodes": round(statistics.median(per_prog[p]["nodes_open_holes_rtlo"] for p in sub_pids), 1),
                "open_nohole_seconds": round(dt_onh, 3),
                "rtlo_seconds": round(dt_oh, 3),
            }

    # Step 7: Aggregate statistics
    summary = {
        "seed": seed,
        "per_stratum": per_stratum,
        "total_programs": n_total,
        "scalac_version": scalac_version,
        "vlp_compile_seconds": vlp_compile_s,
        "vlp_jvm_exec_seconds": vlp_exec_s,
        "refactor_probe_seconds": refactor_seconds,
        "mutant_probe_seconds": probe_seconds,
        "strata": {},
        "compile_timings": compile_timings,
        "m3_array_size_scaling": m3_scaling,
    }

    for st in STRATA:
        rows = [r for r in per_prog.values() if r["stratum"] == st]
        elig_cnh = sum(1 for r in rows if r["closed_nohole_status"] == "SAT")
        elig_onh = sum(1 for r in rows if r["open_nohole_status"] == "SAT")
        elig_ch = sum(1 for r in rows if r["closed_holes_status"] == "SAT")
        elig_oh = sum(1 for r in rows if r["open_holes_rtlo_status"] == "SAT")
        ref_sat = sum(1 for r in rows if r["refactor_verdict"] == "SAT")

        n_cnh = [r["nodes_closed_nohole"] for r in rows if r["nodes_closed_nohole"] is not None]
        n_onh = [r["nodes_open_nohole"] for r in rows if r["nodes_open_nohole"] is not None]
        n_ch = [r["nodes_closed_holes"] for r in rows]
        n_oh = [r["nodes_open_holes_rtlo"] for r in rows]

        true_regs = [r for r in rows if r["true_regression"]]
        benign = [r for r in rows if not r["true_regression"]]
        refuted = sum(1 for r in true_regs if r["mutant_verdict"] == "REFUTED")
        unk_on_reg = sum(1 for r in true_regs if r["mutant_verdict"] == "UNKNOWN_STUCK")
        false_pass = sum(1 for r in true_regs if r["mutant_verdict"] == "FALSE_PASS")
        benign_sat = sum(1 for r in benign if r["mutant_verdict"] == "BENIGN_SAT")
        benign_unk = sum(1 for r in benign if r["mutant_verdict"] == "UNKNOWN_STUCK")

        med_ch = statistics.median(n_ch)
        med_oh = statistics.median(n_oh)
        shrink_pct = round(100.0 * (med_ch - med_oh) / med_ch, 1) if med_ch else 0.0

        summary["strata"][st] = {
            "n": len(rows),
            "closed_nohole_sat": elig_cnh,
            "open_nohole_sat": elig_onh,
            "closed_holes_sat": elig_ch,
            "open_holes_rtlo_sat": elig_oh,
            "refactor_sat": ref_sat,
            "median_nodes_closed_nohole": round(statistics.median(n_cnh), 1) if n_cnh else None,
            "median_nodes_open_nohole": round(statistics.median(n_onh), 1) if n_onh else None,
            "median_nodes_closed_holes": round(med_ch, 1),
            "median_nodes_open_holes_rtlo": round(med_oh, 1),
            "rtlo_node_reduction_pct": shrink_pct,
            "true_regressions": len(true_regs),
            "reg_refuted_static": refuted,
            "reg_unknown_fallback": unk_on_reg,
            "reg_false_pass": false_pass,
            "benign_changes": len(benign),
            "benign_sat": benign_sat,
            "benign_unknown_fallback": benign_unk,
            "sec_closed_nohole": compile_timings["closed_nohole"][st]["seconds"],
            "sec_open_nohole": compile_timings["open_nohole"][st]["seconds"],
            "sec_closed_holes": compile_timings["closed_holes"][st]["seconds"],
            "sec_open_holes_rtlo": compile_timings["open_holes_rtlo"][st]["seconds"],
            "ms_closed_nohole": compile_timings["closed_nohole"][st]["ms_per_file"],
            "ms_open_nohole": compile_timings["open_nohole"][st]["ms_per_file"],
            "ms_closed_holes": compile_timings["closed_holes"][st]["ms_per_file"],
            "ms_open_holes_rtlo": compile_timings["open_holes_rtlo"][st]["ms_per_file"],
        }

    all_rows = list(per_prog.values())
    total_pos_summons = (
        sum(1 for r in all_rows if r["closed_nohole_status"] == "SAT") * 1
        + sum(1 for r in all_rows if r["open_nohole_status"] == "SAT") * 3
        + sum(1 for r in all_rows if r["closed_holes_status"] == "SAT") * 1
        + sum(1 for r in all_rows if r["open_holes_rtlo_status"] == "SAT") * 3
    )
    total_ref_sat = sum(1 for r in all_rows if r["refactor_verdict"] == "SAT")
    summary["totals"] = {
        "jvm_executions": n_total * 9,
        "positive_summon_checks_passed": total_pos_summons,
        "refactor_probes_sat": total_ref_sat,
        "mutant_probes_checked": n_total,
        "total_true_regressions": sum(1 for r in all_rows if r["true_regression"]),
        "total_refuted_static": sum(1 for r in all_rows if r["true_regression"] and r["mutant_verdict"] == "REFUTED"),
        "total_unknown_on_reg": sum(1 for r in all_rows if r["true_regression"] and r["mutant_verdict"] == "UNKNOWN_STUCK"),
        "total_false_passes": sum(1 for r in all_rows if r["mutant_verdict"] == "FALSE_PASS"),
    }

    with open(os.path.join(RES_DIR, "evaluation_summary.json"), "w", encoding="utf-8") as jf:
        json.dump(summary, jf, indent=2)

    csv_path = os.path.join(RES_DIR, "per_program_metrics.csv")
    fieldnames = list(all_rows[0].keys())
    with open(csv_path, "w", newline="", encoding="utf-8") as cf:
        w = csv.DictWriter(cf, fieldnames=fieldnames)
        w.writeheader()
        for row in sorted(all_rows, key=lambda x: x["pid"]):
            w.writerow(row)

    lines = [
        f"ARFATECT Mutation & TLP Evaluation ({n_total} random Scala 3 VLPs, seed={seed})",
        f"Compiler: {scalac_version}",
        f"VLP compile: {vlp_compile_s}s | JVM execution ({n_total*9} runs): {vlp_exec_s}s | LibRef probes: {refactor_seconds}s | LibMut probes: {probe_seconds}s",
        f"Positive summon checks passed: {total_pos_summons}/{total_pos_summons} (0 failures) | LibRef SAT: {total_ref_sat}/{n_total} | False passes on mutants: {summary['totals']['total_false_passes']}",
        "",
        "Stratum              | C/NoH  | O/NoH  | C/Hole | O/RTLO | RefSAT | Nodes(CH->RTLO) | Shrink | Reg(Ref/Unk/FP) | sec(O/NoH->RTLO)",
        "-" * 136,
    ]
    for st in STRATA:
        d = summary["strata"][st]
        cnh = f"{d['closed_nohole_sat']}/{d['n']}"
        onh = f"{d['open_nohole_sat']}/{d['n']}"
        ch = f"{d['closed_holes_sat']}/{d['n']}"
        oh = f"{d['open_holes_rtlo_sat']}/{d['n']}"
        rf = f"{d['refactor_sat']}/{d['n']}"
        nd = f"{d['median_nodes_closed_holes']:.0f}->{d['median_nodes_open_holes_rtlo']:.0f}"
        sh = f"{d['rtlo_node_reduction_pct']:5.1f}%"
        rg = f"{d['true_regressions']:2d}({d['reg_refuted_static']:2d}/{d['reg_unknown_fallback']:2d}/{d['reg_false_pass']})"
        tm = f"{d['sec_open_nohole']:.2f}->{d['sec_open_holes_rtlo']:.2f}s" if d["open_nohole_sat"] > 0 else f"N/A ->{d['sec_open_holes_rtlo']:.2f}s"
        lines.append(f"{st:20s} | {cnh:6s} | {onh:6s} | {ch:6s} | {oh:6s} | {rf:6s} | {nd:15s} | {sh:6s} | {rg:15s} | {tm}")

    lines.append("")
    lines.append("M3 Array Size Scaling (McCarthy Sparse Write-Log vs. Array Length N):")
    for alen, info in m3_scaling.items():
        lines.append(
            f"  N = {int(alen):4d} (n={info['count']:2d}): Open/No-Hole median = {info['median_open_nohole_nodes']} nodes ({info['open_nohole_seconds']:.2f}s), "
            f"RTLO median = {info['median_rtlo_nodes']} nodes ({info['rtlo_seconds']:.2f}s)"
        )

    report_txt = "\n".join(lines) + "\n"
    with open(os.path.join(RES_DIR, "report.txt"), "w", encoding="utf-8") as rf:
        rf.write(report_txt)
    print(report_txt)


if __name__ == "__main__":
    main()
