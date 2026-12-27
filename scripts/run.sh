#!/usr/bin/env bash
# Runs one example by its full class name, for example:
#   ./scripts/run.sh io.github.logeshlodi.selenium.classic.waits.ExplicitWaitAlertIsPresentExample
# Extra JVM options go in JAVA_OPTS, for example JAVA_OPTS="-Dheadless=true".
set -euo pipefail
cd "$(dirname "$0")/.."

if [[ $# -lt 1 ]]; then
  echo "Usage: ./scripts/run.sh <package.ClassName> [args...]" >&2
  exit 1
fi
[[ -d bin ]] || ./scripts/build.sh

class="$1"; shift
# shellcheck disable=SC2086
exec java ${JAVA_OPTS:-} -cp "bin:lib/*" "$class" "$@"
