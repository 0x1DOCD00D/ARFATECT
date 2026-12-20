#!/usr/bin/env bash
# Compiles the generated Scala sources.  Usage: SCALA_CP=<jars of the Scala 3.7.4 compiler> ./run_scala.sh
# Positive files must compile; every file under neg/ and probe/ (except GenericEq.scala) must be rejected.
set -u
cd "$(dirname "$0")/scala"
OUT=$(mktemp -d)
sc() { java -Xss64m -cp "$SCALA_CP" dotty.tools.dotc.Main -usejavacp -classpath "$SCALA_CP:$OUT" -d "$OUT" "$@" 2>&1 | grep -v 'Picked up' | sed 's/\x1b\[[0-9;]*m//g'; }
echo "== positive files"; sc Promoted.scala Residual.scala Mutant.scala Strictness.scala Rd3Extra.scala; echo "(no output above means: all obligations proved)"
echo "== generic certification of the residual (must compile)"; sc probe/GenericEq.scala; echo "(no output above means: proved for all hole bindings)"
for f in neg/*.scala probe/ScalacAsMix.scala probe/GenericEqK.scala; do
  echo "== $f (must be rejected)"; N=$(mktemp -d)
  java -Xss64m -cp "$SCALA_CP" dotty.tools.dotc.Main -usejavacp -classpath "$SCALA_CP:$OUT" -d "$N" "$f" 2>&1 | grep -v 'Picked up' | sed 's/\x1b\[[0-9;]*m//g'
done
