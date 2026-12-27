# Mutation-Level and Open/Closed TLP Evaluation (Scala 3.10.1)

This directory contains a self-contained Scala 3 benchmark generator and empirical evaluator (`generate_and_eval.py`) that synthesizes 300 random value-level Scala 3 programs (VLPs) across six mutation strata (`seed = 20261220`, 50 programs per stratum), executes every VLP on the JVM to capture ground-truth outputs and traces, translates each VLP into four Scala 3 type-level program (TLP) forms (Closed/No-Hole, Open/No-Hole, Closed/With-Holes, and Open/With-Holes specialized RTLO), and verifies all obligations plus behavior-preserving refactor (`LibRef`) and semantic breaking mutant (`LibMut`) probes with `scalac`.

## Mutation Strata

- `M0_pure`: Pure functional prefix recursion and pure post-processing (0% mutation).
- `M1_local_ssa`: Local mutable `var`s and `while` loops in both prefix and suffix, lifted via Tier 1 SSA and loop-to-tail-recursion conversion.
- `M2_global_state`: Object-level mutable scalar fields (`g0`, `g1`) mutated across sequential stages, lifted via Tier 1 immutable state-tuple threading (`St2[V, G0, G1]`).
- `M3_mutable_array`: Mutable `Array[Int]` collections (`N` stratified across `32`, `128`, `512`, `1,000`) with aliased overwrites, cross-function mutations, and untouched default reads, lifted via Tier 2 McCarthy sparse write-logs (`InitCol`, `Write`, `Read`, `ColRes`) and canonicalized to live indices during specialization.
- `M4a_upstream_shell`: Unmodelable imperative/concurrent shell (`AtomicInteger`, `mutable.HashMap`, `mutable.ArrayBuffer`) upstream of the library hole, carved via Tier 3 upstream hole carving and folded to a recorded singleton constant in the RTLO.
- `M4b_downstream_sink`: Unmodelable imperative/concurrent sink (`AtomicInteger`, `mutable.HashMap`, `mutable.ArrayBuffer`) downstream of the library hole, carved via Tier 3 argument-keyed no-default trace models (`DownModel`) that prove `Sat` on traced inputs/refactors and return conservative `Unknown` (stuck match type) when a library mutant alters the intermediate value.

## Reproducing the Evaluation

Requires Python 3 (standard library only) and a Scala 3.7+ toolchain (`scalac` and `scala`):

```bash
python3 generate_and_eval.py 50 20261220 scalac scala
```

## Outputs

- `generated/`: Shared common types (`common/Common.scala`), all 300 VLPs (`vlp/`), all four TLP translation suites (`tlp_closed_nohole/`, `tlp_open_nohole/`, `tlp_closed_holes/`, `tlp_open_holes_rtlo/`), and all refactor and mutant probes (`refactor_checks/`, `mutant_checks/`).
- `results/evaluation_summary.json`: Complete aggregate metrics, per-stratum compile timings, and `M3` array-size scaling measurements.
- `results/per_program_metrics.csv`: Per-program table across all 300 generated programs.
- `results/report.txt`: Human-readable summary tables.
