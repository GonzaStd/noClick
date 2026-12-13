#!/usr/bin/env bash
set -euo pipefail

REPO="GonzaStd/noClick"
ASSET_PATTERN="noClick"          # asset name prefix to look for (case-insensitive)
OUT_DIR="${OUT_DIR:-.}"          # where to save the .jar (default: cwd)
RUN_AFTER="${RUN_AFTER:-0}"      # RUN_AFTER=1 to run it after download
GITHUB_TOKEN="${GITHUB_TOKEN:-}" # optional, avoids rate limiting

api_url="https://api.github.com/repos/${REPO}/releases/latest"

echo "-> Fetching latest release of ${REPO}..."
if [[ -n "$GITHUB_TOKEN" ]]; then
    json=$(curl -fsSL -H "Authorization: Bearer ${GITHUB_TOKEN}" \
                       -H "Accept: application/vnd.github+json" "$api_url")
else
    json=$(curl -fsSL -H "Accept: application/vnd.github+json" "$api_url")
fi

# Extract tag and the download URL of the first .jar whose name contains ASSET_PATTERN
tag=$(printf '%s' "$json" | grep -o '"tag_name": *"[^"]*"' | head -n1 | cut -d'"' -f4)

url=$(printf '%s' "$json" \
    | grep -o '"browser_download_url": *"[^"]*\.jar"' \
    | cut -d'"' -f4 \
    | grep -i "${ASSET_PATTERN}" \
    | head -n1)

if [[ -z "${url:-}" ]]; then
    echo "x No .jar found in release ${tag:-?}" >&2
    exit 1
fi

filename=$(basename "$url")
dest="${OUT_DIR%/}/${filename}"

echo "-> Release: ${tag}"
echo "-> Downloading ${filename} ..."
curl -fsSL -o "$dest" "$url"
echo "OK: saved to ${dest}"

if [[ "$RUN_AFTER" == "1" ]]; then
    echo "-> Running: java -jar ${dest}"
    java -jar "$dest"
fi
