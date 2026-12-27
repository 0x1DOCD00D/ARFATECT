#!/usr/bin/env bash
# Incremental-compilation experiment (sbt 1.10.7, Zinc, Scala 3.7.4).
# Usage: SBT="java -jar sbt-launch.jar" ./run_incremental.sh     (run from the code/ directory)
# After each edit it prints the compile cycles and the list of recompiled compilation units.
set -u
cd "$(dirname "$0")/sbt"
LIB=src/main/scala/lib/Pricing.scala; CLI=src/main/scala/client/Client.scala
step() {
  touch .marker; sleep 1.1
  $SBT compile 2>&1 | grep -v 'Picked up' | grep -E "compiling|errors? found|success|Cannot prove|Type Error" | sed 's/\x1b\[[0-9;]*m//g' | sed "s/^/[$1] /"
  echo "[$1] recompiled ($(find target -name '*.tasty' -newer .marker | wc -l)): $(find target -name '*.tasty' -newer .marker | sed 's|.*/classes/||; s|\.tasty||' | sort | tr '\n' ' ')"
}
sed_inplace() {
  local expr="$1" file="$2"
  if sed --version >/dev/null 2>&1; then
    sed -i "$expr" "$file"
  else
    sed -i '' "$expr" "$file"
  fi
}
setd() { sed_inplace "s|type Discount\[P <: Int, D <: Int\] = .*|type Discount[P <: Int, D <: Int] = $1|" "$LIB"; }
setv() { sed_inplace "s|type Voucher\[P <: Int, V <: Int\] = .*|type Voucher[P <: Int, V <: Int] = $1|" "$LIB"; }
rm -rf target project/target
step clean-build
step no-op
setd "((P * (100 - D)) / 100)";      step library-discount-refactored
setd "(P - ((P * D) / 1000))";       step library-discount-faulty
setd "(P - ((P * D) / 100))";        step library-discount-restored
setv "((P - V) - 1)";                step library-voucher-edited
setv "(P - V)";                      step library-voucher-restored
sed_inplace 's|case false => (Price\[sku\] \* q) + Subtotal\[Price, t\]|case false => (q * Price[sku]) + Subtotal[Price, t]|' "$CLI"; step client-subtotal-edited
sed_inplace 's|case false => (q \* Price\[sku\]) + Subtotal\[Price, t\]|case false => (Price[sku] * q) + Subtotal[Price, t]|' "$CLI"; step client-subtotal-restored
echo "// comment" >> "$LIB";         step library-comment-only
sed_inplace '/^\/\/ comment$/d' "$LIB"; step library-comment-removed
rm -f .marker
