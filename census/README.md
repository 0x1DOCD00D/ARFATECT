# GitHub Scala Applicability Census (169 Repositories)

Scripts and empirical datasets measuring the distribution of pure functional code, method-local `var` declarations, mutable collections, exceptions, concurrency, and global mutable state across 169 public GitHub Scala repositories (82,719 main files, 6.56M production LOC, 590,977 concrete `def` definitions, 5,513 multi-file packages, and 62,348 test files).

## Files

- `analyze_census.py`: Comment- and string-stripping Scala lexical and brace-scope analyzer classifying files into purity zones (`Z0` through `Z3`) and tracking local, instance, and global `object` `var` declarations.
- `run_100plus_census.py`: Parallel repository shallow-cloning and analysis runner reading `candidates.json` and producing `census_100plus.json` and `census_100plus.csv`.
- `build_excel_report.py`: Generates the multi-sheet workbook `ARFATECT_GitHub_Scala_Census_169_Repos.xlsx` from `census_100plus.json` (requires `openpyxl`).
- `candidates.json`: Candidate list of top non-fork, non-archived GitHub Scala repositories by stars.
- `census_100plus.json`, `census_100plus.csv`: Complete raw per-repository metrics and commit SHAs for all 169 analyzed repositories.
- `ARFATECT_GitHub_Scala_Census_169_Repos.xlsx`: Multi-sheet Excel report summarizing purity distributions, domain breakdowns, Scala 3 versus Scala 2 comparisons, and ARFATECT suitability tiers.

## Usage

To regenerate the Excel report from the recorded JSON dataset:

```bash
python3 build_excel_report.py
```

To re-run shallow cloning and static analysis from scratch (optional; clones repositories into `./repos` or `$ARFATECT_CENSUS_WORKDIR`):

```bash
python3 run_100plus_census.py
```
