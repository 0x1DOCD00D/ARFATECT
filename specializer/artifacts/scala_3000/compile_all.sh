#!/usr/bin/env bash
set -euo pipefail
SCALAC="${SCALAC:-scalac}"
OUT="${1:-$(mktemp -d)}"
DIR="$(cd "$(dirname "$0")" && pwd)"
echo "Using: $($SCALAC -version 2>&1)"
for b in "$DIR"/batch_*; do
  echo "Compiling $(basename "$b")..."
  "$SCALAC" -d "$OUT" "$b"/*.scala
done
echo "All 30 batches (3,000 files) compiled successfully."
