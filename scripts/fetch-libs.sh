#!/usr/bin/env bash
# Downloads every jar listed in libraries.txt from Maven Central into lib/.
#
# Why this script exists: this project deliberately has no Maven or Gradle,
# so you see exactly which jars Selenium needs. Instead of copying jars from
# one person's D:\ drive, the list of jars lives in libraries.txt, and this
# script fetches them and checks each file's SHA-256 so a broken or tampered
# download is caught.
#
# Usage:   ./scripts/fetch-libs.sh
# Mirror:  MAVEN_REPO_URL=https://my.mirror/maven2 ./scripts/fetch-libs.sh
set -euo pipefail

project_dir="$(cd "$(dirname "$0")/.." && pwd)"
manifest="$project_dir/libraries.txt"
lib_dir="$project_dir/lib"
repo_url="${MAVEN_REPO_URL:-https://repo1.maven.org/maven2}"

mkdir -p "$lib_dir"

sha256_of() {
  if command -v sha256sum >/dev/null 2>&1; then
    sha256sum "$1" | cut -d' ' -f1
  else
    shasum -a 256 "$1" | cut -d' ' -f1   # macOS
  fi
}

download() {
  # Up to 3 tries: mirrors and proxies sometimes fail for a moment.
  local attempt
  for attempt in 1 2 3; do
    if command -v curl >/dev/null 2>&1; then
      curl --fail --silent --show-error --location -o "$2" "$1" && return 0
    else
      wget --quiet -O "$2" "$1" && return 0
    fi
    echo "  try $attempt failed, retrying..." >&2
    sleep $((attempt * 2))
  done
  echo "Could not download $1" >&2
  return 1
}

wanted=()
while read -r coords checksum; do
  [[ -z "${coords}" || "${coords}" == \#* ]] && continue
  IFS=':' read -r group artifact version <<<"$coords"
  jar="$artifact-$version.jar"
  wanted+=("$jar")
  target="$lib_dir/$jar"

  if [[ -f "$target" && "$(sha256_of "$target")" == "$checksum" ]]; then
    continue
  fi

  url="$repo_url/${group//.//}/$artifact/$version/$jar"
  echo "Downloading $jar"
  download "$url" "$target.part"
  actual="$(sha256_of "$target.part")"
  if [[ "$actual" != "$checksum" ]]; then
    rm -f "$target.part"
    echo "Checksum mismatch for $jar (expected $checksum, got $actual)" >&2
    exit 1
  fi
  mv "$target.part" "$target"
done <"$manifest"

# Remove jars that are no longer in the list, so lib/* is exactly the manifest.
for existing in "$lib_dir"/*.jar; do
  [[ -e "$existing" ]] || continue
  name="$(basename "$existing")"
  if [[ ! " ${wanted[*]} " == *" $name "* ]]; then
    echo "Removing $name (not in libraries.txt)"
    rm -f "$existing"
  fi
done

echo "lib/ has ${#wanted[@]} jars."
