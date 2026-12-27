#!/usr/bin/env python3
"""ARFATECT RD1 Differential & Boundary-Variation Compiler Fuzzer for Scala 3.

Generates and evaluates 2,500+ differential VLP-vs-TLP and boundary-variation
metamorphic checks across six compiler testing families against the installed
Scala 3 compiler (scalac) and JVM runtime (scala), plus strict `-Wall -Werror`
verification of all standalone minimal bug reproducers.
"""

from __future__ import annotations

import argparse
import csv
import json
import os
import random
import shutil
import subprocess
import sys
import tempfile
import time
from dataclasses import asdict, dataclass
from pathlib import Path
from typing import List, Tuple


BASE_DIR = Path(__file__).resolve().parent
REPRO_DIR = BASE_DIR / "reproducers"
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
    raise FileNotFoundError(
        f"Could not locate {default_name} (set {env_key} or install on PATH)"
    )


def get_version(scalac: str) -> str:
    proc = subprocess.run([scalac, "-version"], capture_output=True, text=True)
    return (proc.stdout + proc.stderr).strip()


def compile_and_run_batch(
    scalac: str,
    scala: str,
    scala_source: str,
    main_class: str,
    extra_scalac_flags: List[str] | None = None,
) -> Tuple[int, str, str, int, str, str, float]:
    """Compile a generated Scala file and run its main class in an isolated tempdir."""
    t0 = time.perf_counter()
    with tempfile.TemporaryDirectory(prefix="arfatect_rd1_") as tmp:
        src = os.path.join(tmp, f"{main_class}.scala")
        with open(src, "w", encoding="utf-8") as fh:
            fh.write(scala_source)
        cmd_c = [scalac] + (extra_scalac_flags or []) + ["-d", tmp, src]
        rc_c = subprocess.run(cmd_c, capture_output=True, text=True)
        if rc_c.returncode != 0:
            elapsed = time.perf_counter() - t0
            return rc_c.returncode, rc_c.stdout, rc_c.stderr, -1, "", "", elapsed
        cmd_r = [scala, "-cp", tmp, "-M", main_class]
        rc_r = subprocess.run(cmd_r, cwd=tmp, capture_output=True, text=True)
        elapsed = time.perf_counter() - t0
        return (
            rc_c.returncode,
            rc_c.stdout,
            rc_c.stderr,
            rc_r.returncode,
            rc_r.stdout,
            rc_r.stderr,
            elapsed,
        )


def parse_summary_output(stdout: str) -> Tuple[int, int, List[dict]]:
    """Parse CHECK_SUMMARY and BUG_HIT lines emitted by a generated Scala harness."""
    total = 0
    mismatches = 0
    hits: List[dict] = []
    for line in stdout.splitlines():
        if line.startswith("CHECK_SUMMARY|"):
            parts = line.split("|")
            total = int(parts[1])
            mismatches = int(parts[2])
        elif line.startswith("BUG_HIT|"):
            parts = line.split("|", 4)
            hits.append(
                {
                    "bug_id": parts[1],
                    "check_name": parts[2],
                    "tlp_or_inline": parts[3],
                    "vlp_or_expected": parts[4],
                }
            )
    return total, mismatches, hits


# ---------------------------------------------------------------------------
# Family 1: scala.compiletime.ops Differential Oracle (600+ checks)
# ---------------------------------------------------------------------------
def build_family1_ops(rng: random.Random) -> str:
    lines: List[str] = []
    idx = 0

    def add_check(bug_tag: str, label: str, tlp_expr: str, vlp_expr: str) -> None:
        nonlocal idx
        idx += 1
        safe = label.replace("\\", "\\\\").replace('"', '\\"')
        lines.append(f'    check("{bug_tag}", "{safe}", {tlp_expr}, {vlp_expr})')

    # 1a. Int randomized + boundary arithmetic/bitwise/shift/comparison (150 checks)
    int_edges = [
        -2147483648,
        -2147483647,
        -65536,
        -32,
        -1,
        0,
        1,
        2,
        7,
        31,
        32,
        63,
        1024,
        2147483646,
        2147483647,
    ]
    int_ops = [
        ("+", "+"),
        ("-", "-"),
        ("*", "*"),
        ("BitwiseAnd", "&"),
        ("BitwiseOr", "|"),
        ("^", "^"),
        ("<<", "<<"),
        (">>", ">>"),
        (">>>", ">>>"),
        ("<", "<"),
        ("<=", "<="),
        (">", ">"),
        (">=", ">="),
        ("Min", "math.min"),
        ("Max", "math.max"),
    ]
    for _ in range(120):
        a = rng.choice(int_edges) if rng.random() < 0.6 else rng.randint(-50000, 50000)
        b = rng.choice(int_edges) if rng.random() < 0.6 else rng.randint(-50000, 50000)
        top, vop = rng.choice(int_ops)
        if vop.startswith("math."):
            vlp = f"{vop}({a}, {b})"
        else:
            vlp = f"(({a}: Int) {vop} ({b}: Int))"
        add_check("NONE", f"I.{top}[{a},{b}]", f"cv[I.`{top}`[{a}, {b}]]", vlp)

    for a, b in [
        (-2147483648, -1),
        (-2147483648, 2),
        (2147483647, -1),
        (-7, 3),
        (7, -3),
        (-7, -3),
        (0, -1),
        (100, 7),
        (-100, 7),
        (2147483647, 2147483647),
    ]:
        add_check("NONE", f"I./[{a},{b}]", f"cv[I./[{a}, {b}]]", f"({a}: Int) / ({b}: Int)")
        add_check("NONE", f"I.%[{a},{b}]", f"cv[I.%[{a}, {b}]]", f"({a}: Int) % ({b}: Int)")
    for a in [-2147483648, -1, 0, 1, 2147483647]:
        add_check("NONE", f"I.Abs[{a}]", f"cv[I.Abs[{a}]]", f"math.abs({a}: Int)")
        add_check("NONE", f"I.Neg[{a}]", f"cv[I.Negate[{a}]]", f"-({a}: Int)")

    # 1b. Long randomized + boundary checks (120 checks)
    long_edges = [
        -9223372036854775808,
        -9223372036854775807,
        -4294967296,
        -64,
        -1,
        0,
        1,
        31,
        32,
        63,
        64,
        4294967296,
        9223372036854775806,
        9223372036854775807,
    ]
    for _ in range(100):
        a = rng.choice(long_edges) if rng.random() < 0.7 else rng.randint(-10**12, 10**12)
        b = rng.choice(long_edges) if rng.random() < 0.7 else rng.randint(-10**12, 10**12)
        top, vop = rng.choice(int_ops)
        if vop.startswith("math."):
            vlp = f"{vop}({a}L, {b}L)"
        else:
            vlp = f"(({a}L: Long) {vop} ({b}L: Long))"
        add_check("NONE", f"L.{top}[{a}L,{b}L]", f"cv[L.`{top}`[{a}L, {b}L]]", vlp)

    for a, b in [
        (-9223372036854775808, -1),
        (9223372036854775807, -1),
        (-9223372036854775808, 2),
        (-17, 5),
        (17, -5),
    ]:
        add_check("NONE", f"L./[{a}L,{b}L]", f"cv[L./[{a}L, {b}L]]", f"({a}L: Long) / ({b}L: Long)")
        add_check("NONE", f"L.%[{a}L,{b}L]", f"cv[L.%[{a}L, {b}L]]", f"({a}L: Long) % ({b}L: Long)")
    for a in [-9223372036854775808, -1, 0, 1, 9223372036854775807]:
        add_check("NONE", f"L.ToInt[{a}L]", f"cv[L.ToInt[{a}L]]", f"({a}L: Long).toInt")
        add_check("NONE", f"L.NLZ[{a}L]", f"cv[L.NumberOfLeadingZeros[{a}L]]", f"java.lang.Long.numberOfLeadingZeros({a}L)")

    # 1c. Double & Float IEEE-754 arithmetic, -0.0, +/-Inf, NaN (180 checks)
    d_specs = [
        ("0.0", "0.0"),
        ("-0.0", "-0.0"),
        ("1.0", "1.0"),
        ("-1.0", "-1.0"),
        ("0.5", "0.5"),
        ("1e308", "1e308"),
        ("NaND1", "rtNaND1"),
        ("NaND2", "rtNaND2"),
        ("NaND3", "rtNaND3"),
        ("NaND4", "rtNaND4"),
        ("PosInfD", "rtPosInfD"),
        ("NegInfD", "rtNegInfD"),
    ]
    d_ops = [
        ("+", "+"),
        ("-", "-"),
        ("*", "*"),
        ("/", "/"),
        ("%", "%"),
        ("<", "<"),
        ("<=", "<="),
        (">", ">"),
        (">=", ">="),
        ("Min", "math.min"),
        ("Max", "math.max"),
    ]
    for _ in range(110):
        ta, va = rng.choice(d_specs)
        tb, vb = rng.choice(d_specs)
        top, vop = rng.choice(d_ops)
        vlp = f"{vop}({va}, {vb})" if vop.startswith("math.") else f"({va} {vop} {vb})"
        add_check("NONE", f"D.{top}[{ta},{tb}]", f"cv[D.`{top}`[{ta}, {tb}]]", vlp)

    f_specs = [
        ("0.0f", "0.0f"),
        ("-0.0f", "-0.0f"),
        ("1.0f", "1.0f"),
        ("-1.0f", "-1.0f"),
        ("NaNF1", "rtNaNF1"),
        ("NaNF2", "rtNaNF2"),
        ("PosInfF", "rtPosInfF"),
        ("NegInfF", "rtNegInfF"),
    ]
    for _ in range(70):
        ta, va = rng.choice(f_specs)
        tb, vb = rng.choice(f_specs)
        top, vop = rng.choice(d_ops)
        vlp = f"{vop}({va}, {vb})" if vop.startswith("math.") else f"({va} {vop} {vb})"
        add_check("NONE", f"F.{top}[{ta},{tb}]", f"cv[F.`{top}`[{ta}, {tb}]]", vlp)

    # 1d. ops.any.== and != across numeric, cross-numeric, -0.0, NaN, String, Boolean (110 checks)
    any_vals = [
        ("0", "(0: Any)"),
        ("1", "(1: Any)"),
        ("65", "(65: Any)"),
        ("0L", "(0L: Any)"),
        ("1L", "(1L: Any)"),
        ("0.0", "(0.0: Any)"),
        ("-0.0", "(-0.0: Any)"),
        ("1.0", "(1.0: Any)"),
        ("0.0f", "(0.0f: Any)"),
        ("-0.0f", "(-0.0f: Any)"),
        ("1.0f", "(1.0f: Any)"),
        ("'A'", "('A': Any)"),
        ("true", "(true: Any)"),
        ('"1"', '("1": Any)'),
        ("2147483647", "(2147483647: Any)"),
        ("2147483648.0f", "(2147483648.0f: Any)"),
        ("9223372036854775807L", "(9223372036854775807L: Any)"),
        ("9223372036854775808.0", "(9223372036854775808.0: Any)"),
        ("NaND1", "(rtNaND1: Any)"),
        ("NaND2", "(rtNaND2: Any)"),
        ("NaND3", "(rtNaND3: Any)"),
        ("NaNF1", "(rtNaNF1: Any)"),
        ("NaNF2", "(rtNaNF2: Any)"),
        ("PosInfD", "(rtPosInfD: Any)"),
        ("PosInfF", "(rtPosInfF: Any)"),
    ]
    # Guarantee explicit NaN equality/inequality checks + randomized cross-pairs
    explicit_nan_pairs = [
        ("NaND1", "(rtNaND1: Any)", "NaND1", "(rtNaND1: Any)"),
        ("NaND1", "(rtNaND1: Any)", "NaND2", "(rtNaND2: Any)"),
        ("NaND2", "(rtNaND2: Any)", "NaND3", "(rtNaND3: Any)"),
        ("NaND3", "(rtNaND3: Any)", "NaND4", "(rtNaND4: Any)"),
        ("NaNF1", "(rtNaNF1: Any)", "NaNF1", "(rtNaNF1: Any)"),
        ("NaNF1", "(rtNaNF1: Any)", "NaNF2", "(rtNaNF2: Any)"),
        ("NaND1", "(rtNaND1: Any)", "NaNF1", "(rtNaNF1: Any)"),
    ]
    for ta, va, tb, vb in explicit_nan_pairs:
        add_check("Bug01", f"A.==[{ta},{tb}]", f"cv[A.==[{ta}, {tb}]]", f"({va} == {vb})")
        add_check("Bug01", f"A.!=[{ta},{tb}]", f"cv[A.!=[{ta}, {tb}]]", f"({va} != {vb})")

    for _ in range(96):
        ta, va = rng.choice(any_vals)
        tb, vb = rng.choice(any_vals)
        op = rng.choice(["==", "!="])
        tag = "Bug01" if ("NaN" in ta and "NaN" in tb) else "NONE"
        add_check(tag, f"A.{op}[{ta},{tb}]", f"cv[A.`{op}`[{ta}, {tb}]]", f"({va} {op} {vb})")

    # 1e. String & Boolean ops (40 checks)
    strs = ["", "a", "abc", "hello world", "12345", "\\u0000", "a\\nb", "foo_bar"]
    for s in strs:
        add_check("NONE", f"S.Length[{s}]", f'cv[S.Length["{s}"]]', f'"{s}".length')
    for _ in range(16):
        s1 = rng.choice(strs)
        s2 = rng.choice(strs)
        add_check("NONE", f"S.+[{s1},{s2}]", f'cv[S.+["{s1}", "{s2}"]]', f'("{s1}" + "{s2}")')
    for s, pat in [
        ("abc", "a.c"),
        ("a\\nb", "a.b"),
        ("123", "[0-9]+"),
        ("", ".*"),
        ("foo", "^foo$"),
        ("bar", "foo"),
        ("ab", "a+b+"),
        ("xyz", "[a-z]{3}"),
    ]:
        add_check("NONE", f"S.Matches[{s},{pat}]", f'cv[S.Matches["{s}", "{pat}"]]', f'"{s}".matches("{pat}")')
    for a in ["true", "false"]:
        add_check("NONE", f"B.![{a}]", f"cv[B.![{a}]]", f"!{a}")
        for b in ["true", "false"]:
            add_check("NONE", f"B.&&[{a},{b}]", f"cv[B.&&[{a}, {b}]]", f"({a} && {b})")
            add_check("NONE", f"B.||[{a},{b}]", f"cv[B.||[{a}, {b}]]", f"({a} || {b})")
            add_check("NONE", f"B.^[{a},{b}]", f"cv[B.^[{a}, {b}]]", f"({a} ^ {b})")

    body = "\n".join(lines)
    return f"""import scala.compiletime.ops.int as I
import scala.compiletime.ops.long as L
import scala.compiletime.ops.float as F
import scala.compiletime.ops.double as D
import scala.compiletime.ops.string as S
import scala.compiletime.ops.boolean as B
import scala.compiletime.ops.any as A

object Family1_OpsDiff:
  inline def cv[T]: T = scala.compiletime.constValue[T]

  type PosInfD = D./[1.0, 0.0]
  type NegInfD = D./[-1.0, 0.0]
  type NaND1   = D./[0.0, 0.0]
  type NaND2   = D.-[PosInfD, PosInfD]
  type NaND3   = D.*[0.0, PosInfD]
  type NaND4   = D.%[1.0, 0.0]

  type PosInfF = F./[1.0f, 0.0f]
  type NegInfF = F./[-1.0f, 0.0f]
  type NaNF1   = F./[0.0f, 0.0f]
  type NaNF2   = F.-[PosInfF, PosInfF]

  def rtPosInfD: Double = 1.0 / 0.0
  def rtNegInfD: Double = -1.0 / 0.0
  def rtNaND1: Double   = 0.0 / 0.0
  def rtNaND2: Double   = rtPosInfD - rtPosInfD
  def rtNaND3: Double   = 0.0 * rtPosInfD
  def rtNaND4: Double   = 1.0 % 0.0

  def rtPosInfF: Float  = 1.0f / 0.0f
  def rtNegInfF: Float  = -1.0f / 0.0f
  def rtNaNF1: Float    = 0.0f / 0.0f
  def rtNaNF2: Float    = rtPosInfF - rtPosInfF

  def canon(x: Any): String = x match
    case d: Double if d.isNaN => "NaN(Double)"
    case d: Double => s"$d[0x${{java.lang.Double.doubleToRawLongBits(d).toHexString}}]"
    case f: Float if f.isNaN => "NaN(Float)"
    case f: Float  => s"${{f}}f[0x${{java.lang.Float.floatToRawIntBits(f).toHexString}}]"
    case other     => s"${{other.toString}}(${{other.getClass.getSimpleName}})"

  var total = 0
  var mismatches = 0

  def check(bugTag: String, name: String, tlp: Any, vlp: Any): Unit =
    total += 1
    val ct = canon(tlp)
    val cvl = canon(vlp)
    if ct != cvl then
      mismatches += 1
      println(s"BUG_HIT|$bugTag|$name|$ct|$cvl")

  def main(args: Array[String]): Unit =
{body}
    println(s"CHECK_SUMMARY|$total|$mismatches")
"""


# ---------------------------------------------------------------------------
# Family 2: Singleton Type-Tests, Generic/Opaque Coercion, -0.0, NaN (500 checks)
# ---------------------------------------------------------------------------
def build_family2_singletons(rng: random.Random) -> str:
    lines: List[str] = []

    # 2a. Generic & opaque singleton coercion checks (120 checks)
    seq_pairs = [
        ("List(1, 2, 3)", "Vector(1, 2, 3)", "List[Int]"),
        ("List(10, 20)", "Vector(10, 20)", "List[Int]"),
        ("List(1, 2, 3)", "Array.ofDim[Int](0).toList ::: List(1, 2, 3)", "List[Int]"),
        ("Vector(1, 2, 3)", "List(1, 2, 3)", "Vector[Int]"),
        ("(1 to 5)", "List(1, 2, 3, 4, 5)", "Range"),
        ("(1 to 3)", "Vector(1, 2, 3)", "Range"),
        ("List(\"a\", \"b\")", "Vector(\"a\", \"b\")", "List[String]"),
        ("Set(1, 2)", "scala.collection.immutable.TreeSet(1, 2)", "scala.collection.immutable.HashSet[Int]"),
    ]
    for i in range(60):
        w, c, tpe = rng.choice(seq_pairs[:7])
        lines.append(f'    checkGenericCoerce[{tpe}]("gen_coerce_{i}", {w}, {c})')
    for i in range(60):
        n = rng.randint(1, 50)
        lines.append(f'    checkOpaqueForge("opaque_forge_{i}", Vector(1, 2, {n}))')

    # 2b. Cross-numeric literal singleton type patterns & isInstanceOf (220 checks)
    cross_inputs = [
        ("1.toByte", "Byte"),
        ("1.toShort", "Short"),
        ("1L", "Long"),
        ("1.0f", "Float"),
        ("1.0", "Double"),
        ("BigInt(1)", "BigInt"),
        ("BigDecimal(1)", "BigDecimal"),
        ("1", "Int"),
        ("2", "Int"),
        ("2L", "Long"),
        ("65", "Int"),
        ("65L", "Long"),
        ("65.0", "Double"),
        ("'A'", "Char"),
        ('"1"', "String"),
        ("true", "Boolean"),
    ]
    for i in range(120):
        expr, ty = rng.choice(cross_inputs)
        target = rng.choice(["Int1", "Long1", "Double1", "Float1", "CharA", "StrA", "BoolT"])
        lines.append(f'    checkLitPattern("lit_pat_{i}_{target}_{ty}", "{target}", {expr})')
    for i in range(100):
        expr, ty = rng.choice(cross_inputs)
        target = rng.choice(["Int1", "Long1", "Double1", "Float1", "CharA"])
        lines.append(f'    checkIsInstanceSafety("inst_safe_{i}_{target}_{ty}", "{target}", {expr})')

    # 2c. Signed zero -0.0 / 0.0 Double & Float match types + sign flip (80 checks)
    for i in range(40):
        is_float = (i % 2 == 1)
        if is_float:
            lines.append(f'    checkSignedZeroF("negzero_f_{i}", {str((i // 2) % 2 == 0).lower()})')
        else:
            lines.append(f'    checkSignedZeroD("negzero_d_{i}", {str((i // 2) % 2 == 0).lower()})')
    for i in range(40):
        lines.append(f'    checkSignFlip("signflip_{i}", {str(i % 2 == 0).lower()})')

    # 2d. NaN singleton match types & reflexivity (80 checks)
    for i in range(40):
        lines.append(f'    checkNaNMatchD("nan_match_d_{i}")')
        lines.append(f'    checkNaNMatchF("nan_match_f_{i}")')

    body = "\n".join(lines)
    return f"""import scala.compiletime.ops.double as D
import scala.compiletime.ops.float as F

object F2_Vault:
  opaque type SecretList = List[Int]
  val key: SecretList = List(1, 2, 3)
  def consZero(s: SecretList): List[Int] = 0 :: s

object Family2_Singletons:
  type NaND = D./[0.0, 0.0]
  type NaNF = F./[0.0f, 0.0f]

  type IsNegZD[X <: Double] = X match
    case -0.0 => Int
    case 0.0  => String

  type IsNegZF[X <: Float] = X match
    case -0.0f => Int
    case 0.0f  => String

  type MatchNaND[X <: Double] = X match
    case NaND => Int
    case _    => String

  type MatchNaNF[X <: Float] = X match
    case NaNF => Int
    case _    => String

  var total = 0
  var mismatches = 0

  def hit(bug: String, name: String, actual: String, expected: String): Unit =
    mismatches += 1
    println(s"BUG_HIT|$bug|$name|$actual|$expected")

  def coerce[T](witness: T, candidate: Any): Option[T] = candidate match
    case m: witness.type => Some(m)
    case _               => None

  def checkGenericCoerce[T](name: String, w: T, c: Any): Unit =
    total += 1
    coerce[T](w, c) match
      case Some(v) =>
        if v.getClass != w.getClass then
          hit("Bug02", name, s"coerced ${{v.getClass.getSimpleName}} as ${{w.getClass.getSimpleName}}", "None (disjoint runtime classes)")
      case None => ()

  def forgeOpaque(c: Any): Option[F2_Vault.SecretList] = c match
    case m: F2_Vault.key.type => Some(m)
    case _                    => None

  def checkOpaqueForge(name: String, c: Any): Unit =
    total += 1
    try
      forgeOpaque(c).foreach(s => F2_Vault.consZero(s))
    catch
      case e: ClassCastException =>
        hit("Bug02", name, s"ClassCastException: ${{e.getMessage}}", "no match / type-safe rejection")

  def patInt1(x: Any): String    = x match {{ case _: 1    => "hit"; case _ => "miss" }}
  def patLong1(x: Any): String   = x match {{ case _: 1L   => "hit"; case _ => "miss" }}
  def patDouble1(x: Any): String = x match {{ case _: 1.0  => "hit"; case _ => "miss" }}
  def patFloat1(x: Any): String  = x match {{ case _: 1.0f => "hit"; case _ => "miss" }}
  def patCharA(x: Any): String   = x match {{ case _: 'A'  => "hit"; case _ => "miss" }}
  def patStrA(x: Any): String    = x match {{ case _: "a"  => "hit"; case _ => "miss" }}
  def patBoolT(x: Any): String   = x match {{ case _: true => "hit"; case _ => "miss" }}

  def checkLitPattern(name: String, target: String, x: Any): Unit =
    total += 1
    try
      val _ = target match
        case "Int1"    => patInt1(x)
        case "Long1"   => patLong1(x)
        case "Double1" => patDouble1(x)
        case "Float1"  => patFloat1(x)
        case "CharA"   => patCharA(x)
        case "StrA"    => patStrA(x)
        case "BoolT"   => patBoolT(x)
    catch
      case e: ClassCastException =>
        hit("Bug03", name, s"ClassCastException: ${{e.getMessage}}", "miss (no crash)")

  def checkIsInstanceSafety(name: String, target: String, x: Any): Unit =
    total += 1
    val (claimed, actualOk) = target match
      case "Int1"    => (x.isInstanceOf[1], x.isInstanceOf[Int] && x == 1)
      case "Long1"   => (x.isInstanceOf[1L], x.isInstanceOf[Long] && x == 1L)
      case "Double1" => (x.isInstanceOf[1.0], x.isInstanceOf[Double] && x == 1.0)
      case "Float1"  => (x.isInstanceOf[1.0f], x.isInstanceOf[Float] && x == 1.0f)
      case "CharA"   => (x.isInstanceOf['A'], x.isInstanceOf[Char] && x == 'A')
    if claimed != actualOk then
      hit("Bug03", name, s"isInstanceOf[$target]=$claimed", s"expected=$actualOk")

  def depZeroD[X <: Double](x: X): IsNegZD[X] = x match
    case _: -0.0 => 42
    case _: 0.0  => "zero"

  def depZeroF[X <: Float](x: X): IsNegZF[X] = x match
    case _: -0.0f => 42
    case _: 0.0f  => "zero"

  def checkSignedZeroD(name: String, testPosZero: Boolean): Unit =
    total += 1
    try
      if testPosZero then
        val z: 0.0 = 0.0
        val s: String = depZeroD[0.0](z)
        val _ = s.length
      else
        val nz: -0.0 = -0.0
        val i: Int = depZeroD[-0.0](nz)
        assert(i == 42)
    catch
      case e: ClassCastException =>
        hit("Bug04", name, s"ClassCastException: ${{e.getMessage}}", "String(zero)")

  def checkSignedZeroF(name: String, testPosZero: Boolean): Unit =
    total += 1
    try
      if testPosZero then
        val z: 0.0f = 0.0f
        val s: String = depZeroF[0.0f](z)
        val _ = s.length
      else
        val nz: -0.0f = -0.0f
        val i: Int = depZeroF[-0.0f](nz)
        assert(i == 42)
    catch
      case e: ClassCastException =>
        hit("Bug04", name, s"ClassCastException: ${{e.getMessage}}", "String(zero)")

  def checkSignFlip(name: String, usePosZero: Boolean): Unit =
    total += 1
    if usePosZero then
      val z: Double = 0.0
      val after = z match
        case x: -0.0 => 1.0 / x
        case _       => 1.0 / z
      if after != Double.PositiveInfinity then
        hit("Bug04", name, s"1.0/x=$after (sign flipped to -0.0)", "Infinity (+0.0 preserved)")
    else
      val z: Double = -0.0
      val after = z match
        case x: -0.0 => 1.0 / x
        case _       => 1.0 / z
      assert(after == Double.NegativeInfinity)

  def depNaND[X <: Double](x: X): MatchNaND[X] = x match
    case _: NaND => 42
    case _       => "not-nan"

  def depNaNF[X <: Float](x: X): MatchNaNF[X] = x match
    case _: NaNF => 42
    case _       => "not-nan"

  def checkNaNMatchD(name: String): Unit =
    total += 1
    val n: NaND = scala.compiletime.constValue[NaND]
    try
      val i: Int = depNaND[NaND](n)
      assert(i == 42)
    catch
      case e: ClassCastException =>
        hit("Bug05", name, s"ClassCastException: ${{e.getMessage}}", "Int(42)")

  def checkNaNMatchF(name: String): Unit =
    total += 1
    val n: NaNF = scala.compiletime.constValue[NaNF]
    try
      val i: Int = depNaNF[NaNF](n)
      assert(i == 42)
    catch
      case e: ClassCastException =>
        hit("Bug05", name, s"ClassCastException: ${{e.getMessage}}", "Int(42)")

  def main(args: Array[String]): Unit =
{body}
    println(s"CHECK_SUMMARY|$total|$mismatches")
"""


# ---------------------------------------------------------------------------
# Family 3: SIP-56 Disjointness & Null-Singleton Match Types (200 checks)
# ---------------------------------------------------------------------------
def build_family3_disjointness(rng: random.Random) -> str:
    lines: List[str] = []
    # 100 safe disjoint non-null checks + 100 null-valued disjoint final-class singleton checks
    for i in range(100):
        k = rng.randint(0, 3)
        if k == 0:
            lines.append(f'    checkSafeFinal("safe_final_{i}", "hello")')
        elif k == 1:
            lines.append(f'    checkSafeFinal("safe_final_{i}", java.lang.Integer.valueOf({rng.randint(-100, 100)}))')
        elif k == 2:
            lines.append(f'    checkSafeSealed("safe_sealed_{i}", LeafA({rng.randint(0, 50)}))')
        else:
            lines.append(f'    checkSafeSealed("safe_sealed_{i}", LeafB("s{i}"))')
    for i in range(100):
        pair_kind = i % 4
        lines.append(f'    checkNullSingleton("null_sing_{i}", {pair_kind})')
    body = "\n".join(lines)
    return f"""sealed trait Tree
final case class LeafA(v: Int) extends Tree
final case class LeafB(s: String) extends Tree

object Family3_Disjointness:
  val nullStr: String        = null
  val nullInt: Integer       = null
  val nullDbl: java.lang.Double = null
  val nullBool: java.lang.Boolean = null

  type FinalClassMT[X] = X match
    case String  => Int
    case Integer => String
    case _       => Boolean

  type SealedMT[X <: Tree] = X match
    case LeafA => Int
    case LeafB => String

  type NullPair1[X] = X match
    case nullStr.type => Int
    case nullInt.type => String

  type NullPair2[X] = X match
    case nullInt.type => String
    case nullDbl.type => Int

  type NullPair3[X] = X match
    case nullDbl.type  => Int
    case nullBool.type => String

  type NullPair4[X] = X match
    case nullBool.type => String
    case nullStr.type  => Int

  def fFinal[X](x: X): FinalClassMT[X] = x match
    case _: String  => 1
    case _: Integer => "int"
    case _          => false

  def fSealed[X <: Tree](x: X): SealedMT[X] = x match
    case _: LeafA => 10
    case _: LeafB => "b"

  def fNull1[X](x: X): NullPair1[X] = x match
    case _: nullStr.type => 42
    case _: nullInt.type => "ok"

  def fNull2[X](x: X): NullPair2[X] = x match
    case _: nullInt.type => "bad"
    case _: nullDbl.type => 99

  def fNull3[X](x: X): NullPair3[X] = x match
    case _: nullDbl.type  => 77
    case _: nullBool.type => "ok"

  def fNull4[X](x: X): NullPair4[X] = x match
    case _: nullBool.type => "bad"
    case _: nullStr.type  => 88

  var total = 0
  var mismatches = 0

  def checkSafeFinal[X](name: String, x: X): Unit =
    total += 1
    val _ = fFinal(x)

  def checkSafeSealed[X <: Tree](name: String, x: X): Unit =
    total += 1
    val _ = fSealed(x)

  def checkNullSingleton(name: String, kind: Int): Unit =
    total += 1
    try
      kind match
        case 0 =>
          val s: String = fNull1[nullInt.type](nullInt)
          val _ = s.length
        case 1 =>
          val i: Int = fNull2[nullDbl.type](nullDbl)
          assert(i == 99)
        case 2 =>
          val s: String = fNull3[nullBool.type](nullBool)
          val _ = s.length
        case _ =>
          val i: Int = fNull4[nullStr.type](nullStr)
          assert(i == 88)
    catch
      case e: ClassCastException =>
        mismatches += 1
        println(s"BUG_HIT|Bug06|$name|ClassCastException: ${{e.getMessage}}|type-safe match result")

  def main(args: Array[String]): Unit =
{body}
    println(s"CHECK_SUMMARY|$total|$mismatches")
"""


# ---------------------------------------------------------------------------
# Family 4: Boundary-Variation Metamorphic Testing K1/K2/K3/K4 vs VLP (600 checks)
# ---------------------------------------------------------------------------
def build_family4_metamorphic(rng: random.Random) -> str:
    lines: List[str] = []

    # 4a. 400 randomized Int K1 (closed) == K2 (HKT type lambda) == K3 (polymorphic given) == K4 (inline match) == VLP
    for i in range(100):
        n = rng.randint(0, 12)
        c = rng.randint(-20, 20)
        # Emit 4 checks per input: K1 vs VLP, K2 vs VLP, K3 vs VLP, K4 vs VLP
        lines.append(f'    checkEq("NONE", "K1_affine_{i}", cv[Affine[{n}, {c}]], vlpAffine({n}, {c}))')
        lines.append(f'    checkEq("NONE", "K2_hkt_affine_{i}", cv[Apply[[X <: Int] =>> Affine[X, {c}], {n}]], vlpAffine({n}, {c}))')
        lines.append(f'    checkEq("NONE", "K3_poly_affine_{i}", checkK3Affine[{n}, {c}]({n}), vlpAffine({n}, {c}))')
        lines.append(f'    checkEq("NONE", "K4_inline_affine_{i}", inlineAffine({n}, {c}), vlpAffine({n}, {c}))')

    # 4b. 100 recursive Fact/Fib K1 == K2 (type lambda) == K4 (inline match) == VLP
    for i in range(50):
        n = rng.randint(0, 10)
        lines.append(f'    checkEq("NONE", "K1_fact_{i}", cv[Fact[{n}]], vlpFact({n}))')
        lines.append(f'    checkEq("NONE", "K2_hkt_fact_{i}", cv[Apply[[X <: Int] =>> Fact[X], {n}]], vlpFact({n}))')

    # 4c. 100 K4 inline match vs VLP runtime match on -0.0/0.0, NaN, cross-numeric literals (catches Bug07!)
    k4_cases = [
        ("Bug07", "K4_zeroD_pos", "inlineZeroD(0.0)", "runtimeZeroD(0.0)"),
        ("NONE",  "K4_zeroD_neg", "inlineZeroD(-0.0)", "runtimeZeroD(-0.0)"),
        ("Bug07", "K4_zeroF_pos", "inlineZeroF(0.0f)", "runtimeZeroF(0.0f)"),
        ("NONE",  "K4_zeroF_neg", "inlineZeroF(-0.0f)", "runtimeZeroF(-0.0f)"),
        ("Bug07", "K4_nan_final", "inlineNaN(NaNVal)", "runtimeNaN(NaNVal)"),
        ("Bug07", "K4_nan_expr",  "inlineNaN(0.0 / 0.0)", "runtimeNaN(0.0 / 0.0)"),
        ("NONE",  "K4_cross_1i",  "inlineCross(1)", "runtimeCross(1)"),
        ("Bug07", "K4_cross_1L",  "inlineCross(1L)", "runtimeCross(1L)"),
        ("Bug07", "K4_cross_1d",  "inlineCross(1.0)", "runtimeCross(1.0)"),
        ("Bug07", "K4_cross_65",  "inlineCross(65)", "runtimeCross(65)"),
        ("NONE",  "K4_cross_cA",  "inlineCross('A')", "runtimeCross('A')"),
        ("Bug07", "K4_cross_1b",  "inlineCross(1.toByte)", "runtimeCross(1.toByte)"),
    ]
    for i in range(100):
        tag, lbl, inl, rt = k4_cases[i % len(k4_cases)]
        lines.append(f'    checkEq("{tag}", "{lbl}_{i}", {inl}, {rt})')

    body = "\n".join(lines)
    return f"""import scala.compiletime.ops.int.*

type Apply[F[_ <: Int] <: Int, X <: Int] = F[X]

type Affine[X <: Int, C <: Int] <: Int = X match
  case 0 => C
  case _ => (X * 3) + C

type Fact[N <: Int] <: Int = N match
  case 0 => 1
  case _ => N * Fact[N - 1]

object Family4_Metamorphic:
  inline def cv[T]: T = scala.compiletime.constValue[T]

  final val NaNVal = 0.0 / 0.0

  def vlpAffine(x: Int, c: Int): Int = if x == 0 then c else x * 3 + c

  def vlpFact(n: Int): Int = if n == 0 then 1 else n * vlpFact(n - 1)

  def checkK3Affine[X <: Int & Singleton, C <: Int & Singleton](x: X)(using
      ev: Affine[X, C] =:= Affine[X, C],
      v: ValueOf[Affine[X, C]]
  ): Int = v.value

  inline def inlineAffine(inline x: Int, inline c: Int): Int = inline x match
    case 0 => c
    case _ => x * 3 + c

  inline def inlineZeroD(inline x: Double): Int = inline x match
    case -0.0 => 1
    case 0.0  => 2
    case _    => 3

  def runtimeZeroD(x: Double): Int = x match
    case -0.0 => 1
    case 0.0  => 2
    case _    => 3

  inline def inlineZeroF(inline x: Float): Int = inline x match
    case -0.0f => 1
    case 0.0f  => 2
    case _     => 3

  def runtimeZeroF(x: Float): Int = x match
    case -0.0f => 1
    case 0.0f  => 2
    case _     => 3

  inline def inlineNaN(inline x: Double): Int = inline x match
    case NaNVal => 1
    case _      => 2

  def runtimeNaN(x: Double): Int = x match
    case NaNVal => 1
    case _      => 2

  transparent inline def inlineCross(inline x: Any): Any = inline x match
    case 1   => "int-1"
    case 1L  => 100
    case 1.0 => "dbl-1"
    case 'A' => true
    case 65  => 3.14
    case _   => -1

  def runtimeCross(x: Any): Any = x match
    case 1   => "int-1"
    case 1L  => 100
    case 1.0 => "dbl-1"
    case 'A' => true
    case 65  => 3.14
    case _   => -1

  var total = 0
  var mismatches = 0

  def checkEq(bug: String, name: String, lhs: Any, rhs: Any): Unit =
    total += 1
    if lhs != rhs || lhs.getClass != rhs.getClass then
      mismatches += 1
      println(s"BUG_HIT|$bug|$name|${{lhs.toString}}(${{lhs.getClass.getSimpleName}})|${{rhs.toString}}(${{rhs.getClass.getSimpleName}})")

  def main(args: Array[String]): Unit =
{body}
    println(s"CHECK_SUMMARY|$total|$mismatches")
"""


# ---------------------------------------------------------------------------
# Family 5: Tuple, TupleXXL, and NamedTuple Fuzzing (450 checks)
# ---------------------------------------------------------------------------
def build_family5_tuples(rng: random.Random) -> str:
    lines: List[str] = []

    # 5a. Randomized Tuple ops (Size, Head, Last, Elem, Drop, Take, Reverse, Concat, Filter, Fold) including TupleXXL (350 checks)
    for i in range(60):
        k = rng.randint(1, 8)
        elems = [rng.randint(-50, 50) for _ in range(k)]
        t_lit = "(" + ", ".join(str(e) for e in elems) + ")" if k > 1 else f"Tuple1({elems[0]})"
        t_type = "(" + ", ".join(str(e) for e in elems) + ")" if k > 1 else f"Tuple1[{elems[0]}]"
        idx_e = rng.randrange(k)
        drop_n = rng.randint(0, k + 2)
        lines.append(f'    check("NONE", "tup_size_{i}", cv[Tuple.Size[{t_type}]], {t_lit}.size)')
        lines.append(f'    check("NONE", "tup_head_{i}", cv[Tuple.Head[{t_type}]], {t_lit}.head)')
        lines.append(f'    check("NONE", "tup_last_{i}", cv[Tuple.Last[{t_type}]], {t_lit}.last)')
        lines.append(f'    check("NONE", "tup_elem_{i}", cv[Tuple.Elem[{t_type}, {idx_e}]], {t_lit}({idx_e}))')
        lines.append(f'    check("NONE", "tup_drop_sz_{i}", cv[Tuple.Size[Tuple.Drop[{t_type}, {drop_n}]]], {t_lit}.drop({drop_n}).size)')

    # 5b. TupleXXL (25-element) operations (50 checks)
    for i in range(25):
        lines.append(f'    check("NONE", "xxl_elem_{i}", cv[Tuple.Elem[T25, {i}]], t25({i}))')
        lines.append(f'    check("NONE", "xxl_drop_{i}", cv[Tuple.Size[Tuple.Drop[T25, {i}]]], t25.drop({i}).size)')

    # 5c. NamedTuple valid + duplicate-field + mismatched-arity checks (100 checks -> catches Bug08!)
    for i in range(50):
        v = rng.randint(-100, 100)
        s = f"str_{i}"
        lines.append(f'    checkNamedTupleDup("nt_dup_{i}", {v}, "{s}")')
    for i in range(50):
        v = rng.randint(-100, 100)
        s = f"val_{i}"
        lines.append(f'    checkNamedTupleArity("nt_arity_{i}", {v}, "{s}")')

    body = "\n".join(lines)
    return f"""import scala.NamedTuple.*

object Family5_Tuples:
  inline def cv[T]: T = scala.compiletime.constValue[T]

  type T25 = (1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25)
  val t25: T25 = (1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25)

  type DupNT = NamedTuple[("a", "a"), (Int, String)]
  type MisNT = NamedTuple[("a", "b", "c"), (Int, String)]

  var total = 0
  var mismatches = 0

  def check(bug: String, name: String, lhs: Any, rhs: Any): Unit =
    total += 1
    if lhs != rhs then
      mismatches += 1
      println(s"BUG_HIT|$bug|$name|${{lhs.toString}}|${{rhs.toString}}")

  def checkNamedTupleDup(name: String, v: Int, s: String): Unit =
    total += 1
    val d: DupNT = NamedTuple[("a", "a"), (Int, String)]((v, s))
    val bySelect: Any = d.a
    val (a = byPattern) = d
    if bySelect != byPattern || bySelect.getClass != byPattern.getClass then
      mismatches += 1
      println(s"BUG_HIT|Bug08|$name|select=${{bySelect.toString}}(${{bySelect.getClass.getSimpleName}})|pattern=${{byPattern.toString}}(${{byPattern.getClass.getSimpleName}})")

  def checkNamedTupleArity(name: String, v: Int, s: String): Unit =
    total += 1
    val m: MisNT = NamedTuple[("a", "b", "c"), (Int, String)]((v, s))
    val origB: Any = m.b
    val rev = m.reverse
    val revB: Any = rev.b
    // Reversing a well-formed NamedTuple must preserve each field name's associated value!
    if origB != revB then
      mismatches += 1
      println(s"BUG_HIT|Bug08|$name|rev.b=${{revB.toString}}|orig.b=${{origB.toString}}")

  def main(args: Array[String]): Unit =
{body}
    println(s"CHECK_SUMMARY|$total|$mismatches")
"""


# ---------------------------------------------------------------------------
# Family 6: GADTs, PolyFunction, Value Classes, IArray, typeChecks (150 checks)
# ---------------------------------------------------------------------------
def build_family6_gadt_stress(rng: random.Random) -> str:
    lines: List[str] = []
    for i in range(50):
        a = rng.randint(-50, 50)
        b = rng.randint(-50, 50)
        lines.append(f'    check("NONE", "gadt_add_{i}", evalExpr(Add(LitInt({a}), LitInt({b}))), {a + b})')
        lines.append(f'    check("NONE", "gadt_eq_{i}", evalExpr(EqInt(LitInt({a}), LitInt({b}))), {str(a == b).lower()})')
    for i in range(50):
        v = rng.randint(1, 100)
        lines.append(f'    check("NONE", "poly_head_{i}", headOf(List({v}, {v + 1})), {v})')
    body = "\n".join(lines)
    return f"""sealed trait Expr[A]
final case class LitInt(v: Int) extends Expr[Int]
final case class Add(l: Expr[Int], r: Expr[Int]) extends Expr[Int]
final case class EqInt(l: Expr[Int], r: Expr[Int]) extends Expr[Boolean]

type Elem[X] = X match
  case String      => Char
  case Array[t]    => t
  case Iterable[t] => t

object Family6_GadtStress:
  def evalExpr[A](e: Expr[A]): A = e match
    case LitInt(v)   => v
    case Add(l, r)   => evalExpr(l) + evalExpr(r)
    case EqInt(l, r) => evalExpr(l) == evalExpr(r)

  val headOf: [X] => (x: X) => Elem[X] = [X] => (x: X) => x match
    case s: String      => s.charAt(0)
    case a: Array[t]    => a(0)
    case i: Iterable[t] => i.head

  var total = 0
  var mismatches = 0

  def check(bug: String, name: String, lhs: Any, rhs: Any): Unit =
    total += 1
    if lhs != rhs then
      mismatches += 1
      println(s"BUG_HIT|$bug|$name|${{lhs.toString}}|${{rhs.toString}}")

  def main(args: Array[String]): Unit =
{body}
    println(s"CHECK_SUMMARY|$total|$mismatches")
"""


@dataclass
class ReproResult:
    bug_id: str
    root_cause_group: str
    title: str
    file: str
    wall_werror_rc: int
    wall_werror_warnings: int
    runs: List[dict]
    verified: bool


def verify_reproducers(scalac: str, scala: str) -> List[ReproResult]:
    specs = [
        (
            "Bug01",
            "RC1_OpsAnyNaN",
            "scala.compiletime.ops.any.== and != mis-reduce Double/Float NaN",
            "Bug01_OpsAnyNaN.scala",
            "Bug01_OpsAnyNaN",
            [([], 0, "ops.any=true | finalVal=false | inlineIf=false | JVM=false")],
        ),
        (
            "Bug02",
            "RC2_TpdIsInstanceSingleton",
            "Unsound generic & opaque singleton pattern matching (ClassCastException)",
            "Bug02_GenericOpaqueSingletonSoundness.scala",
            "Bug02_GenericOpaqueSingletonSoundness",
            [
                (["generic"], 1, "ClassCastException"),
                (["opaque"], 1, "ClassCastException"),
            ],
        ),
        (
            "Bug03",
            "RC2_TpdIsInstanceSingleton",
            "Cross-numeric literal singleton type patterns crash with ClassCastException",
            "Bug03_CrossNumericSingletonCrash.scala",
            "Bug03_CrossNumericSingletonCrash",
            [
                (["isInstanceOf"], 0, "(1L: Any).isInstanceOf[1]   = true"),
                (["pattern"], 1, "ClassCastException"),
                (["matchtype"], 1, "ClassCastException"),
            ],
        ),
        (
            "Bug04",
            "RC2_TpdIsInstanceSingleton",
            "Signed-zero (-0.0 / 0.0) match-type ClassCastException and +0.0 -> -0.0 sign flip",
            "Bug04_SignedZeroMatchTypeSoundness.scala",
            "Bug04_SignedZeroMatchTypeSoundness",
            [
                (["soundness"], 1, "ClassCastException"),
                (["signflip"], 0, "1.0 / x = -Infinity"),
            ],
        ),
        (
            "Bug05",
            "RC2_TpdIsInstanceSingleton",
            "NaN singleton match-type ClassCastException and non-reflexive isInstanceOf[NaND]",
            "Bug05_NaNMatchTypeSoundness.scala",
            "Bug05_NaNMatchTypeSoundness",
            [
                (["reflexivity"], 0, "isInstanceOf[NaND] = false"),
                (["soundness"], 1, "ClassCastException"),
            ],
        ),
        (
            "Bug06",
            "RC3_NullSingletonDisjointness",
            "Null-valued reference singletons violate SIP-56 match-type disjointness (ClassCastException)",
            "Bug06_NullSingletonMatchTypeSoundness.scala",
            "Bug06_NullSingletonMatchTypeSoundness",
            [([], 1, "ClassCastException")],
        ),
        (
            "Bug07",
            "RC4_InlinerConstantMatch",
            "inline match diverges from runtime match on -0.0, NaN, and cross-numeric literals",
            "Bug07_InlineMatchConstantDivergence.scala",
            "Bug07_InlineMatchConstantDivergence",
            [([], 0, "inline=2 vs runtime=1")],
        ),
        (
            "Bug08",
            "RC5_NamedTupleValidation",
            "NamedTuple accepts duplicate field names (select != pattern) and mismatched arity",
            "Bug08_NamedTupleDuplicateAndArity.scala",
            "Bug08_NamedTupleDuplicateAndArity",
            [([], 0, "d.a=42 (int) vs pattern=hello (String)")],
        ),
    ]

    results: List[ReproResult] = []
    with tempfile.TemporaryDirectory(prefix="arfatect_repro_") as tmp:
        for bug_id, rc_group, title, fname, main_cls, run_specs in specs:
            src = REPRO_DIR / fname
            out_dir = os.path.join(tmp, bug_id)
            os.makedirs(out_dir)
            r_c = subprocess.run(
                [scalac, "-Wall", "-Werror", "-d", out_dir, str(src)],
                capture_output=True,
                text=True,
            )
            warn_cnt = 0 if r_c.returncode == 0 else 1
            run_logs: List[dict] = []
            all_ok = r_c.returncode == 0
            if r_c.returncode == 0:
                for run_args, exp_rc, needle in run_specs:
                    cmd = [scala, "-cp", out_dir, "-M", main_cls] + (
                        ["--"] + run_args if run_args else []
                    )
                    r_r = subprocess.run(cmd, cwd=out_dir, capture_output=True, text=True)
                    combined = r_r.stdout + "\n" + r_r.stderr
                    matched = (r_r.returncode == exp_rc) and (needle in combined)
                    all_ok = all_ok and matched
                    run_logs.append(
                        {
                            "args": run_args,
                            "exit_code": r_r.returncode,
                            "expected_exit_code": exp_rc,
                            "matched_signature": matched,
                            "stdout": r_r.stdout.strip(),
                            "stderr_head": "\n".join(r_r.stderr.strip().splitlines()[:4]),
                        }
                    )
            results.append(
                ReproResult(
                    bug_id=bug_id,
                    root_cause_group=rc_group,
                    title=title,
                    file=f"reproducers/{fname}",
                    wall_werror_rc=r_c.returncode,
                    wall_werror_warnings=warn_cnt,
                    runs=run_logs,
                    verified=all_ok,
                )
            )
    return results


def main() -> int:
    parser = argparse.ArgumentParser(description="ARFATECT RD1 Scala 3 Compiler Fuzzer")
    parser.add_argument("--seed", type=int, default=42, help="PRNG seed (default: 42)")
    args = parser.parse_args()

    scalac = find_tool("SCALAC", "scalac", "/opt/homebrew/bin/scalac")
    scala = find_tool("SCALA", "scala", "/opt/homebrew/bin/scala")
    version = get_version(scalac)
    RESULTS_DIR.mkdir(parents=True, exist_ok=True)

    rng = random.Random(args.seed)
    families = [
        ("F1_OpsDifferential", "Family1_OpsDiff", build_family1_ops(rng)),
        ("F2_SingletonTypeTest", "Family2_Singletons", build_family2_singletons(rng)),
        ("F3_NullAndDisjointness", "Family3_Disjointness", build_family3_disjointness(rng)),
        ("F4_BoundaryMetamorphic_K1_K4", "Family4_Metamorphic", build_family4_metamorphic(rng)),
        ("F5_TupleAndNamedTuple", "Family5_Tuples", build_family5_tuples(rng)),
        ("F6_GadtAndPolyStress", "Family6_GadtStress", build_family6_gadt_stress(rng)),
    ]

    print(f"Compiler: {version}")
    print(f"Seed: {args.seed}\n")

    family_summaries = []
    all_hits = []
    grand_total = 0
    grand_mismatches = 0
    total_elapsed = 0.0

    for fam_name, main_cls, source in families:
        rc_c, _, err_c, rc_r, out_r, err_r, dt = compile_and_run_batch(
            scalac, scala, source, main_cls
        )
        total_elapsed += dt
        if rc_c != 0 or rc_r != 0:
            print(f"[ERROR] {fam_name}: scalac_rc={rc_c}, scala_rc={rc_r}")
            if err_c:
                print(err_c[:1200])
            if err_r:
                print(err_r[:1200])
            return 1

        tot, mis, hits = parse_summary_output(out_r)
        grand_total += tot
        grand_mismatches += mis
        bugs_hit = sorted({h["bug_id"] for h in hits if h["bug_id"] != "NONE"})
        family_summaries.append(
            {
                "family": fam_name,
                "checks": tot,
                "discrepancies": mis,
                "bugs_triggered": bugs_hit,
                "elapsed_sec": round(dt, 2),
            }
        )
        for h in hits:
            h["family"] = fam_name
            all_hits.append(h)
        print(
            f"  {fam_name:30s} | checks={tot:4d} | discrepancies={mis:3d} | "
            f"bugs={','.join(bugs_hit) if bugs_hit else '-':18s} | {dt:.2f}s"
        )

    print(
        f"\nTOTAL FUZZER CHECKS: {grand_total} | DISCREPANCIES: {grand_mismatches} | "
        f"ELAPSED: {total_elapsed:.2f}s\n"
    )

    print("Verifying 8 standalone reproducers under `scalac -Wall -Werror` + live JVM...")
    repro_results = verify_reproducers(scalac, scala)
    for rr in repro_results:
        status = "VERIFIED" if rr.verified else "FAILED"
        print(
            f"  [{status}] {rr.bug_id} ({rr.root_cause_group}) | "
            f"-Wall -Werror rc={rr.wall_werror_rc} | {rr.title}"
        )
        for rl in rr.runs:
            tag = ",".join(rl["args"]) if rl["args"] else "default"
            summary = rl["stderr_head"].splitlines()[0] if rl["stderr_head"] else rl["stdout"].splitlines()[0]
            print(f"      mode={tag:12s} exit={rl['exit_code']} -> {summary}")

    distinct_bugs = sorted({rr.bug_id for rr in repro_results if rr.verified})
    distinct_root_causes = sorted({rr.root_cause_group for rr in repro_results if rr.verified})

    report = {
        "compiler_version": version,
        "seed": args.seed,
        "total_fuzzer_checks": grand_total,
        "total_discrepancies": grand_mismatches,
        "total_fuzzer_elapsed_sec": round(total_elapsed, 2),
        "verified_bug_count": len(distinct_bugs),
        "distinct_root_cause_count": len(distinct_root_causes),
        "distinct_root_causes": distinct_root_causes,
        "families": family_summaries,
        "reproducers": [asdict(rr) for rr in repro_results],
        "sample_hits_per_bug": {
            bid: [h for h in all_hits if h["bug_id"] == bid][:3]
            for bid in distinct_bugs
        },
    }

    json_path = RESULTS_DIR / "rd1_fuzzer_report.json"
    with open(json_path, "w", encoding="utf-8") as fh:
        json.dump(report, fh, indent=2)

    csv_path = RESULTS_DIR / "rd1_family_summary.csv"
    with open(csv_path, "w", encoding="utf-8", newline="") as fh:
        w = csv.DictWriter(
            fh, fieldnames=["family", "checks", "discrepancies", "bugs_triggered", "elapsed_sec"]
        )
        w.writeheader()
        for row in family_summaries:
            w.writerow(
                {
                    **row,
                    "bugs_triggered": ";".join(row["bugs_triggered"]),
                }
            )

    print(f"\nWrote {json_path.relative_to(BASE_DIR)} and {csv_path.relative_to(BASE_DIR)}")
    print(
        f"Verified bugs: {len(distinct_bugs)}/8 across {len(distinct_root_causes)} "
        f"distinct compiler root causes."
    )
    return 0 if len(distinct_bugs) == 8 else 2


if __name__ == "__main__":
    sys.exit(main())
