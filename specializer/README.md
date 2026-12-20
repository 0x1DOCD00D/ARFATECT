# Code and logs for "Residual Obligations"

This directory accompanies the manuscript (`main.tex`). It contains the reference
implementation of every algorithm in the manuscript, the Scala 3 sources that were
generated from it, and the log of every measurement that the manuscript marks as
`[measured]`.

The measurements are preliminary. They stem from one example family, one generator of
random programs, one machine and one compiler version (Scala 3.7.4, sbt 1.10.7).

## Requirements

| For | You need |
|---|---|
| reference implementation, property test | Python 3 (standard library only) |
| compiler checks | a Java runtime and the jars of the Scala 3.7.4 compiler |
| incremental-compilation experiment | the sbt 1.10.7 launcher (`sbt-launch.jar`) |

## Files

| File | Content | Manuscript |
|---|---|---|
| `refspec.py` | evaluator with trace recording, linking, binding-time analysis, specializer (mix), compression, continuation form, The Trick, emitter of Scala 3 types (lazy and forcing mode) | Sections 3 to 7 |
| `example.py` | the running example, end to end | all sections |
| `selftest.py` | property test on 3,000 random programs (seed 20261213) | Section 5.4 |
| `cformcheck.py` | shape and size of the continuation form on the residual programs of the property test | Section 7.2 |
| `selection.py` | hole irrelevance, staged residuals, cutoff, validation algorithm | Section 6 |
| `emit.py`, `emit_rd3.py` | generators of the sources in `scala/` | Sections 3, 4, 6, 7 |
| `scale.py`, `scale2.py` | obligations for carts of growing length (timing) | Section 6.7 |
| `scala/Promoted.scala` | promoted program, recorded model, closed obligation, code-fact obligations | Section 4 |
| `scala/Residual.scala` | residual obligations of the divisions D2 to D5 with their checks, and the compiler-checked certificate of The Trick (`AllAgree`) | Sections 6, 7 |
| `scala/Mutant.scala`, `scala/Strictness.scala` | the mutant of Section 4.5 and the laziness gap of Section 3.6 | Sections 3, 4 |
| `scala/Rd3Extra.scala` | forcing-mode client obligation, partial candidate, client with an unrecorded question | Section 7.3 |
| `scala/neg/*.scala` | one expectation per file; every file must be rejected | Sections 3 to 7 |
| `scala/probe/*.scala` | the compiler as an online partial evaluator; `GenericEq.scala` must compile, the other two must be rejected | Section 5.7 |
| `scala/vlp/Shop.scala` | the value-level program with a recorder for environment facts | Section 2.1 |
| `sbt/` | project of 35 compilation units for the incremental-compilation experiment | Sections 4.7, 6.4 |
| `run_scala.sh`, `run_incremental.sh` | drivers for the compiler checks and for the sbt experiment | |
| `logs/` | output of all runs | |

## Running

```
cd specializer
mkdir -p logs
python3 example.py            > logs/example.log
python3 selftest.py 3000      > logs/selftest.log        # several minutes
python3 cformcheck.py 3000    > logs/cformcheck.log      # several minutes
python3 selection.py          > logs/selection.log
python3 emit.py scala                                    # regenerates scala/*.scala and scala/neg/
python3 emit_rd3.py scala     > logs/rd3-extra.log
SCALA_CP=$(ls /path/to/scala3/jars/*.jar | tr '\n' ':') ./run_scala.sh > logs/scalac.log
SBT="java -jar /path/to/sbt-launch.jar" ./run_incremental.sh > logs/sbt-incremental.log
python3 scale2.py /tmp/out 400 100                       # sources for one row of the timing table
```

The compiler needs the following jars on `SCALA_CP`: `scala3-compiler_3`, `scala3-interfaces`,
`scala3-library_3`, `tasty-core_3` (all 3.7.4), `scala-library` (2.13.16), `scala-asm` and
`compiler-interface`.

## What to expect

* `logs/selftest.log`: 576,000 comparisons of the source program with its residual, its
  compressed residual and its continuation form; 490,641 with a value on both sides, 85,359
  with no value on both sides, no disagreement; the binding-time prediction held for 79,068
  specializations; in 32 cases the continuation form exceeded the budget and the direct
  form was kept.
* `logs/cformcheck.log`: all 144,000 outputs of the function Cf are in the grammar of
  continuation forms; after folding, 134 programs with recursive residual functions are not.
* `logs/scalac.log`: no message for the positive files and for `probe/GenericEq.scala`;
  one or more errors for each of the eleven files under `neg/` and for the other two probes.
* `logs/sbt-incremental.log`: the recompiled units after each edit (Table "Units compiled
  again by sbt/Zinc" in Section 4.7).
* `logs/timing.log`: wall-clock times for closed and residual obligations on carts of
  growing length. These numbers depend on the machine and are not reproduced exactly.

Absolute paths in `logs/sbt-incremental.log` were shortened to paths relative to this
directory; nothing else in the logs was edited.

No defect of the compiler was found in these runs, and none is claimed.
