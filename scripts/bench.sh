#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
cd "$ROOT"

TASKS="${1:-50}"
DELAY_MS="${2:-20}"
ROUNDS="${3:-5}"
PORT="${PORT:-18080}"
URL="http://127.0.0.1:${PORT}/api/work?tasks=${TASKS}&delayMs=${DELAY_MS}"

echo "bench: ${URL} rounds=${ROUNDS}"

for ((i = 1; i <= ROUNDS; i++)); do
  curl -sS "${URL}" | tee "/tmp/concurrency-bench-${i}.json"
  echo
done
