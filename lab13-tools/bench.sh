#!/usr/bin/env bash
set -euo pipefail
NAME="${1:?Usage: bash lab13-tools/bench.sh name URL}"
URL="${2:?Usage: bash lab13-tools/bench.sh name URL}"
command -v ab >/dev/null || { echo "ApacheBench (ab) not available. Run: command -v ab"; exit 2; }
mkdir -p docs/lab13-results
printf '\n=== Warm-up (discard) ===\n'
ab -n 500 -c 50 "$URL" >/dev/null
printf '\n=== Measurement: 2000 requests / 150 concurrent ===\n'
ab -n 2000 -c 150 "$URL" | tee "docs/lab13-results/${NAME}.txt"
echo "Saved: docs/lab13-results/${NAME}.txt"
