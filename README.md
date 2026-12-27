# ARFATECT

Automatically Rewriting Functional Applications with Type Entailment for Compile-time Testing (ARFATECT) lifts eligible Scala 3 value-level programs into type-level obligations and specializes them via partial evaluation with holes.

## Repository Layout

- `specializer/`: Reference Python implementation (`refspec.py`), randomized differential property tests (`selftest.py`, `cformcheck.py`), artifact exporter (`export_artifacts.py`), Scala 3 type-level emitters (`emit.py`, `emit_rd3.py`, `emit_3000_scala.py`), generated Scala 3 test suites (`scala/`), scaling benchmarks (`scale.py`, `scale2.py`), a 35-unit `sbt` incremental compilation project (`sbt/`), and all 3,000 synthesized programs as both structured artifacts and 3,000 standalone compilable Scala 3 `.scala` files (`artifacts/scala_3000/`), alongside 144,000 intermediate specialization records and verification outputs (`artifacts/`).
- `census/`: Empirical Scala mutation and pure-core census across 169 public GitHub Scala repositories (`analyze_census.py`, `run_100plus_census.py`, `build_excel_report.py`), raw JSON/CSV results, and the multi-sheet analytical workbook (`ARFATECT_GitHub_Scala_Census_169_Repos.xlsx`).
- `mutation_eval/`: Randomized Scala 3 mutation benchmark generator and evaluator (`generate_and_eval.py`) spanning 300 VLPs across six mutation strata (`M0` pure through `M4b` downstream imperative/concurrent sinks), 1,902 generated Scala 3 source files covering Closed/Open × No-Hole/With-Holes TLPs, behavior-preserving refactor and breaking-mutant probes, and verified `scalac` 3.10.1 / JVM results (`results/`).
- `rd1_fuzzer/`: Expanded ARFATECT RD1 differential and boundary-variation compiler testing suite on Scala 3.10.1, comprising (a) the 6-family template/harness fuzzer (`run_rd1_fuzzer.py`, 2,506 checks), 8 minimal standalone `-Wall -Werror` reproducers (`reproducers/Bug01_*.scala`–`Bug08_*.scala`) spanning 5 distinct compiler root causes, and results (`results/`); (b) an air-gapped end-to-end automated VLP-source-to-TLP translator (`e2e_translator/`, 200 standalone generated VLPs and 200 auto-translated `K1`/`K2`/`K4`/`K5` TLPs executing 2,920 checks and reproducing `Bug01`, `Bug03`, `Bug04`, `Bug05`, and `Bug07` end-to-end); and (c) the full technical report (`EXPERIMENTS_AND_BUGS.md`).

## Quick Start

### Reference Specializer and Property Tests (Python 3 standard library only)

```bash
cd specializer
python3 example.py
python3 selection.py
python3 selftest.py 100     # quick 100-program check (use 3000 for the full 576,000-comparison suite)
python3 cformcheck.py 100   # continuation-form checks (use 3000 for the full run)
```

See `specializer/README.md` for Scala 3 compiler checks (`run_scala.sh`) and `sbt` incremental build measurements (`run_incremental.sh`), and `specializer/artifacts/scala_3000/README.md` for compiling all 3,000 standalone generated Scala 3 files (`compile_all.sh`).

### GitHub Scala Applicability Census

```bash
cd census
python3 build_excel_report.py   # rebuilds the Excel workbook from census_100plus.json (requires openpyxl)
```

See `census/README.md` for re-running repository cloning and lexical analysis across `candidates.json`.

### Mutation-Level & Open/Closed TLP Evaluation (Scala 3.10.1)

```bash
cd mutation_eval
python3 generate_and_eval.py 50 20261220 scalac scala
```

See `mutation_eval/README.md` for strata definitions and `mutation_eval/results/report.txt` for measured results.

### RD1 Differential & Boundary-Variation Compiler Fuzzer (Scala 3.10.1)

```bash
cd rd1_fuzzer
python3 run_rd1_fuzzer.py --seed 42
cd e2e_translator && python3 run_e2e_fuzzer.py --count 200 --seed 42
```

See `rd1_fuzzer/EXPERIMENTS_AND_BUGS.md` for the full experimental methodology, root-cause taxonomy across 5 compiler mechanisms, all 8 verified Scala 3.10.1 bugs, and the 200-VLP end-to-end automated translation study (§8).

## License

See `LICENSE` for license terms.
