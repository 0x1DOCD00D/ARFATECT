# ARFATECT

Automatically Rewriting Functional Applications with Type Entailment for Compile-time Testing (ARFATECT) lifts eligible Scala 3 value-level programs into type-level obligations and specializes them via partial evaluation with holes.

## Repository Layout

- `specializer/`: Reference Python implementation (`refspec.py`), randomized differential property tests (`selftest.py`, `cformcheck.py`), artifact exporter (`export_artifacts.py`), Scala 3 type-level emitters (`emit.py`, `emit_rd3.py`, `emit_3000_scala.py`), generated Scala 3 test suites (`scala/`), scaling benchmarks (`scale.py`, `scale2.py`), a 35-unit `sbt` incremental compilation project (`sbt/`), and all 3,000 synthesized programs as both structured artifacts and 3,000 standalone compilable Scala 3 `.scala` files (`artifacts/scala_3000/`), alongside 144,000 intermediate specialization records and verification outputs (`artifacts/`).
- `census/`: Empirical Scala mutation and pure-core census across 169 public GitHub Scala repositories (`analyze_census.py`, `run_100plus_census.py`, `build_excel_report.py`), raw JSON/CSV results, and the multi-sheet analytical workbook (`ARFATECT_GitHub_Scala_Census_169_Repos.xlsx`).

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

## License

See `LICENSE` for license terms.
