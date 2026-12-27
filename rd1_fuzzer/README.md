# ARFATECT RD1 Differential & Boundary-Variation Compiler Fuzzer

This directory contains an expanded **ARFATECT RD1** compiler type-system testing suite for **Scala 3** (`scalac 3.10.1`), extending the earlier 18,015 monomorphic `Int` `summon` checks (which exercised only small `Int` literals and found 0 defects) with **2,506 randomized and boundary-targeted differential & metamorphic checks** across six bug-hunting families.

For the full experimental methodology, compiler-phase forensics (`-Vprint:patternMatcher,erasure`, `tpd.isInstance`), minimal code snippets, verified outputs, and excluded non-bugs, see [`EXPERIMENTS_AND_BUGS.md`](EXPERIMENTS_AND_BUGS.md).

> **Provenance Note:** The 2,506 checks in `run_rd1_fuzzer.py` are generated from parameterized paired VLP/TLP templates (`F1`, `F4`) and direct Scala 3 type-system harnesses (`F2`, `F3`, `F5`, `F6`) rather than translated by `specializer/refspec.py`. For a **genuine, air-gapped end-to-end automated VLP-source-to-TLP translator** (`200` standalone VLP `.scala` files → `2,920` auto-translated `K1`/`K2`/`K4`/`K5` checks reproducing **`Bug01`, `Bug03`, `Bug04`, `Bug05`, `Bug07`** with `0/640` control-suite discrepancies), see [`e2e_translator/`](e2e_translator/README.md) and [`EXPERIMENTS_AND_BUGS.md`](EXPERIMENTS_AND_BUGS.md) §8.

## Summary of Results (`Scala 3.10.1`, Seed `42`)

| Family | Checks | Discrepancies | Bugs Triggered | Runtime |
|---|---:|---:|---|---:|
| `F1_OpsDifferential` (`scala.compiletime.ops` vs. JVM & `final val`) | 606 | 15 | `Bug01` | 1.74 s |
| `F2_SingletonTypeTest` (generic/opaque/literal/`-0.0`/`NaN` singletons) | 500 | 241 | `Bug02`, `Bug03`, `Bug04`, `Bug05` | 1.67 s |
| `F3_NullAndDisjointness` (SIP-56 match-type disjointness & `Null`) | 200 | 100 | `Bug06` | 1.32 s |
| `F4_BoundaryMetamorphic_K1_K4` (`K1` closed vs. `K2` HKT vs. `K3` `given` vs. `K4` `inline`) | 600 | 66 | `Bug07` | 1.78 s |
| `F5_TupleAndNamedTuple` (`Tuple`, `TupleXXL`, `NamedTuple` ops & patterns) | 450 | 100 | `Bug08` | 2.22 s |
| `F6_GadtAndPolyStress` (GADTs, `PolyFunction`, `MatchType` extractors) | 150 | 0 | — | 1.51 s |
| **Total** | **2,506** | **522** | **8 bugs (5 root causes)** | **10.25 s** |

All **8 standalone reproducers** (`reproducers/Bug01_*.scala`–`Bug08_*.scala`) compile cleanly with **zero errors and zero warnings** under `scalac -Wall -Werror` on Scala `3.10.1`.

## Confirmed Bugs Grouped by Compiler Root Cause

1. **`RC1_OpsAnyNaN` — `Bug01` (`reproducers/Bug01_OpsAnyNaN.scala`):**
   `scala.compiletime.ops.any.==` and `!=` reduce `NaN == NaN` to `true` and `NaN != NaN` to `false` (for both `Double` and `Float`), contradicting IEEE-754, live JVM execution, and `scalac`'s own `final val` and `inline if` constant folders (all three produce `false` / `true`).
2. **`RC2_TpdIsInstanceSingleton` — `Bug02`, `Bug03`, `Bug04`, `Bug05`:**
   `dotty.tools.dotc.ast.tpd.isInstance` lowers primitive and non-`Object`-bounded `SingletonType` tests to `singleton(tp).equal(tree)` without a runtime class guard or bitwise float check (related to long-standing `scala/scala3#9359`, still live in `3.10.1`):
   - **`Bug02` (`reproducers/Bug02_GenericOpaqueSingletonSoundness.scala`):** Unbounded generic type parameter `T` and unbounded `opaque type` singletons emit structural `==` without `[E092]` unchecked warnings, allowing zero-warning, zero-cast coercion of `Vector(1, 2, 3)` into `List[Int]` (and breaking `opaque type` encapsulation outside its defining object) -> runtime `ClassCastException`.
   - **`Bug03` (`reproducers/Bug03_CrossNumericSingletonCrash.scala`):** Literal singleton type patterns (`case _: 1`, `case _: 1L`, `case _: 1.0`, `case _: 1.0f`, `case _: 'A'`) omit a runtime type guard before cooperative numeric `==` and unboxing, crashing with `ClassCastException` on `Byte`, `Short`, `Long`, `Float`, `Double`, `BigInt`, `BigDecimal` (and in dependent match types), while `(1L: Any).isInstanceOf[1]` returns `true`.
   - **`Bug04` (`reproducers/Bug04_SignedZeroMatchTypeSoundness.scala`):** Match-type disjointness treats `-0.0` and `0.0` as disjoint while runtime `case _: -0.0` uses `-0.0 == x`, triggering `ClassCastException` (both `Double` and `Float`); even without match types, matching `+0.0` against `case x: -0.0` silently flips the sign bit (`1.0 / z = Infinity` becomes `1.0 / x = -Infinity`).
   - **`Bug05` (`reproducers/Bug05_NaNMatchTypeSoundness.scala`):** `type NaND = 0.0 / 0.0` matches `case NaND` in match-type reduction (`MatchNaN[NaND] =:= Int`), while runtime `case _: NaND` evaluates `Double.NaN == x == false`, falling through to `case _` and throwing `ClassCastException: String cannot be cast to Integer`; also `constValue[NaND].isInstanceOf[NaND]` returns `false`.
3. **`RC3_NullSingletonDisjointness` — `Bug06` (`reproducers/Bug06_NullSingletonMatchTypeSoundness.scala`):**
   Under default Scala 3 (without `-Yexplicit-nulls`), SIP-56 match-type disjointness treats `a.type` (`<: String`) and `b.type` (`<: Integer`) as disjoint despite `null` inhabiting both, while `case _: a.type` emits `x eq a` (`null eq null == true`), causing `ClassCastException: Integer cannot be cast to String` with zero warnings and zero casts. (Prevented when compiling with `-Yexplicit-nulls`.)
4. **`RC4_InlinerConstantMatch` — `Bug07` (`reproducers/Bug07_InlineMatchConstantDivergence.scala`):**
   `inline match` evaluates constant patterns via type-level `Constant.equals` rather than Scala runtime `==`, causing `inline match` (and `transparent inline`) to diverge in both value and runtime type from standard `match` on `-0.0`/`0.0`, `NaN` (`final val`), and cross-numeric literals (`1L`, `1.0`, `65`).
5. **`RC5_NamedTupleValidation` — `Bug08` (`reproducers/Bug08_NamedTupleDuplicateAndArity.scala`):**
   Constructing `NamedTuple[("a", "a"), (Int, String)]` bypasses duplicate-name validation with zero warnings, and on the same value `d`, field selection `d.a` returns `42: Int` (first occurrence) while named destructuring `val (a = x) = d` and `match` return `"hello": String` (second occurrence). Likewise, mismatched-arity `NamedTuple[("a", "b", "c"), (Int, String)]` compiles cleanly and scrambles field-to-value bindings under `.reverse`.

## Reproducing

```bash
python3 run_rd1_fuzzer.py --seed 42
```

Set `SCALAC` and `SCALA` environment variables if `scalac`/`scala` are not on `PATH`. Generated reports are written to `results/rd1_fuzzer_report.json` and `results/rd1_family_summary.csv`.
