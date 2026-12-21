# Standalone Compilable Scala 3 Suite (3,000 Programs)

This directory contains 3,000 standalone, compilable Scala 3 source files (`GenProg0000.scala` through `GenProg2999.scala`) produced from the randomized typed grammar generator (`gen_prog`, `seed = 20261213`) by `specializer/emit_3000_scala.py`.

## Layout

Files are partitioned into 30 directories of 100 files each (`batch_00/` through `batch_29/`, packages `arfatect.gen.batch00` through `arfatect.gen.batch29`).

Each `.scala` file defines a single `object GenProgNNNN` containing four aligned parts:

1. Executable Scala 3 value-level program (`h1model`, `h2impl`, and `f0` through `f3`).
2. Open Scala 3 type-level match-type mirror (`F0` through `F3`, `H1model`, `H2impl`) using Rule T6 guarded division and modulo (`SafeDiv`, `SafeMod`), `Stuck`, `Tuple1`-wrapped variable pattern binders, and strictness forcing.
3. Specialized residual type-level obligation (`Resf3_0` and any specialized helper definitions) obtained by partial evaluation (`mix` with static input `x = 2`) followed by compression (`compress`).
4. Compile-time `summon[... =:= ...]` proof obligations verifying agreement between runtime evaluation (`run`) and compile-time type reduction for both closed TLPs (`closedCheck*`) and specialized RTLOs (`rtloCheck*`).

## Verification Summary

All 3,000 files were compiled and type-checked with `Scala compiler version 3.10.1`:

- Files compiled cleanly: `3,000 / 3,000` (`30 / 30` batches, `0` failures)
- Compile-time `summon` obligations verified: `18,015` (`7,740` closed TLP checks + `10,275` specialized RTLO checks)
- Total compilation wall-clock time across 30 batches: `105.91` seconds

Full per-batch timings and summary metadata are recorded in `../results/scalac_3000_summary.json` and `../results/scalac_3000_output.txt`.

## Compiling and Regenerating

To compile all 3,000 `.scala` files with any Scala 3.7+ compiler (`scalac` on `PATH` or overridden via `SCALAC`):

```bash
./compile_all.sh
# or with an explicit compiler path:
SCALAC=/path/to/scalac ./compile_all.sh
```

To regenerate all 3,000 `.scala` files and re-run batch compilation from `specializer/`:

```bash
python3 emit_3000_scala.py scalac
```
