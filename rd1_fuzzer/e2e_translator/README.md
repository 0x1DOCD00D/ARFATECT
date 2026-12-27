# ARFATECT End-to-End Automated VLP-to-TLP Compiler Fuzzer

This directory implements a **source-level, air-gapped VLP-to-TLP translation pipeline** that generates ordinary standalone Scala 3 value-level programs (VLPs), parses them back from `.scala` source files on disk, mechanically translates them into Scala 3 type-level programs across boundaries `K1`, `K2`, `K4`, and `K5` (with zero bug-specific rules and zero `asInstanceOf` casts), and compares `scalac 3.10.1` against live JVM execution of the untouched VLPs.

## Pipeline Architecture

1. **`vlp_generator.py`**: Generates 200 standalone Scala 3 VLP files (`generated/vlp/VLP_0001.scala`–`VLP_0200.scala`) across five categories (`arith_cmp`, `match_float`, `match_cross_numeric`, `match_int_str_bool`, `nested_expr_stress`). Generated VLPs contain no `scala.compiletime`, match types, `inline`, or singleton types.
2. **`vlp_ast.py`**: Provides the typed VLP AST, Scala 3 VLP printer, and a recursive-descent Scala 3 VLP source parser (`parse_vlp_scala`) enforcing a strict file-level air-gap between generation and translation.
3. **`tlp_translator.py`**: General AST-to-Scala-3 translator lowering every parsed VLP into:
   - `K1`: Closed match types + `scala.compiletime.ops.{int,long,float,double,string,boolean,any}` evaluated via `constValue`;
   - `K2`: Higher-kinded type lambda (`[P_x <: T] =>> ComputeK1[P_x]`) applied through `ApplyK2`;
   - `K4`: `transparent inline def` with `inline val`, `inline if`, and `inline match`;
   - `K5`: Dependent match-type witness (`type MatchK5[X <: T] <: BranchRes`) with branch-provenance carriers (`Br0`..`BrK`) for parameter-matching VLPs.
4. **`run_e2e_fuzzer.py`**: Orchestrates generation, parsing, translation, live JVM execution of untouched VLPs (`800` oracle evaluations), `scalac 3.10.1` + JVM evaluation of translated TLPs (`2,920` checks), and `-Wall -Werror` verification of representative translated witness files.

## Summary Results (`Scala 3.10.1`, `--count 200 --seed 42`)

- **200/200** standalone VLPs parsed and translated (`2,920` TLP checks vs. `800` JVM oracle runs in `30.28 s`).
- **Control suite (`match_int_str_bool`, 40 VLPs, 640 checks):** `0` discrepancies.
- **Discrepancies discovered purely end-to-end:** `731` across `10` witness classes covering **`Bug01`, `Bug03`, `Bug04`, `Bug05`, and `Bug07`** (`3` compiler root causes: `RC1`, `RC2`, `RC4`), including **`158` zero-warning `ClassCastException` crashes in `K5`** and **`51` internal `K1 != K4` metamorphic splits**.
- **All 10/10** representative auto-translated TLP witness files compile with **`scalac -Wall -Werror` exit code 0**.

## Reproducing

```bash
python3 run_e2e_fuzzer.py --count 200 --seed 42
```

Results are written to `results/e2e_report.json` and `results/e2e_discrepancies.csv`. See `../EXPERIMENTS_AND_BUGS.md` (§8) for full analysis and sample auto-translated VLP/TLP pairs.
