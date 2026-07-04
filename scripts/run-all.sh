#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
cd "$ROOT"

echo "== build =="
./gradlew build

echo "== virtual-threads smoke =="
./gradlew bootRun --args='--spring.profiles.active=virtual-threads' &
VT_PID=$!
trap 'kill ${VT_PID} 2>/dev/null || true' EXIT

for _ in $(seq 1 30); do
  if curl -sf http://127.0.0.1:18080/api/mode >/dev/null; then
    break
  fi
  sleep 1
done

curl -sS http://127.0.0.1:18080/api/mode
echo
curl -sS "http://127.0.0.1:18080/api/work?tasks=20&delayMs=10"
echo

kill "${VT_PID}"
wait "${VT_PID}" 2>/dev/null || true
trap - EXIT

echo "== coroutines smoke =="
./gradlew bootRun --args='--spring.profiles.active=coroutines' &
CR_PID=$!
trap 'kill ${CR_PID} 2>/dev/null || true' EXIT

for _ in $(seq 1 30); do
  if curl -sf http://127.0.0.1:18080/api/mode >/dev/null; then
    break
  fi
  sleep 1
done

curl -sS http://127.0.0.1:18080/api/mode
echo
curl -sS "http://127.0.0.1:18080/api/work?tasks=20&delayMs=10"
echo

kill "${CR_PID}"
wait "${CR_PID}" 2>/dev/null || true

echo "OK"
