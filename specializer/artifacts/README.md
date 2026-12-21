# Synthesized Programs and Intermediate Verification Artifacts (3,000 Programs)

This directory contains all 3,000 randomly synthesized first-order programs with holes (`seed = 20261213`), all 144,000 intermediate specialization and continuation-form records, all 576,000 differential check outcomes, and verbatim output logs from running the reference specializer test suite.

## Contents

- `synthesized_programs_3000.jsonl`: All 3,000 synthesized programs (`program_id` 0 through 2999), each storing its core calculus source (`f0` through `f3`), total AST node count, reachable definitions and holes, and emitted Scala 3 open TLP source.
- `intermediate_results_3000.jsonl.gz`: Gzip-compressed JSONL containing all 144,000 intermediate specialization records across the three hole-binding variants (`open`, `linked`, `half`), four parameter divisions, and four static assignments. Each record stores the `bta` binding-time result, raw `mix` AST node count, compressed residual AST node count, `cform` AST node count, continuation-form syntactic grammar checks (`in_T` before and after folding), all four dynamic differential outcomes (`576,000` checks total), and verbatim compressed and continuation-form source code for every program's primary open division (`x = 2`) and all 32 `cform` budget-exceeded cases.
- `program_summary_3000.csv`: Per-program summary table (3,000 rows) aggregating AST sizes, reachable holes, checks passed, `val` and `undef` outcome counts, `bta-static` predictions, and continuation-form growth ratios.
- `summary_metrics.json`: Aggregate verification statistics and complete metadata for all 32 continuation-form budget-exceeded cases.
- `results/`: Verbatim stdout outputs from `example.py`, `selection.py`, `selftest.py 3000`, `cformcheck.py 3000`, and `export_artifacts.py 3000`.

## Reproducing All Artifacts

From the `specializer/` directory (Python 3 standard library only):

```bash
mkdir -p artifacts/results
python3 example.py > artifacts/results/example_output.txt
python3 selection.py > artifacts/results/selection_output.txt
python3 selftest.py 3000 > artifacts/results/selftest_3000.txt
python3 cformcheck.py 3000 > artifacts/results/cformcheck_3000.txt
python3 export_artifacts.py 3000 > artifacts/results/export_summary.txt
```
