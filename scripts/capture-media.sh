#!/usr/bin/env bash
# 記事用: curl 出力を PNG にする（任意）
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
OUT="${ZENN_IMAGES_DIR:-${ROOT}/../m-zenn-dev/images}"
mkdir -p "$OUT"

render() {
  local title=$1
  local body_file=$2
  local out_name=$3
  python3 - <<PY
import pathlib
from PIL import Image, ImageDraw, ImageFont

text = pathlib.Path("${body_file}").read_text()
lines = ["${title}", ""] + text.strip().splitlines()
font = ImageFont.load_default()
line_h = 14
w = max(min(900, max(len(l) for l in lines) * 7 + 40), 400)
h = line_h * len(lines) + 30
img = Image.new("RGB", (w, h), (18, 18, 18))
draw = ImageDraw.Draw(img)
y = 12
for line in lines:
    draw.text((16, y), line, fill=(220, 220, 220), font=font)
    y += line_h
img.save("${OUT}/${out_name}")
print("wrote ${OUT}/${out_name}")
PY
}

TMP=$(mktemp)
{
  echo '$ curl "http://127.0.0.1:18080/api/work?tasks=50&delayMs=20"  # virtual-threads'
  curl -sS "http://127.0.0.1:18080/api/work?tasks=50&delayMs=20" || true
} > "$TMP"
render "virtual-threads" "$TMP" "spring-concurrency-demo-vt-work.png"
rm -f "$TMP"
