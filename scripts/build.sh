#!/usr/bin/env bash
# Compiles every example with plain javac (no Maven, no Gradle).
#   ./scripts/build.sh
# Output goes to bin/ (ignored by git), the same folder Eclipse uses.
set -euo pipefail
cd "$(dirname "$0")/.."

if ! ls lib/*.jar >/dev/null 2>&1; then
  echo "lib/ is empty. Run ./scripts/fetch-libs.sh first." >&2
  exit 1
fi

rm -rf bin
mkdir -p bin
find src -name '*.java' >bin/sources.txt
# --release 21: compile for Java 21 (the oldest LTS we support) even on a newer JDK.
# -Xlint: show deprecated and soon-to-be-removed APIs, so they get fixed early.
# JAVAC_OPTS adds options; CI sets JAVAC_OPTS=-Werror so a new warning fails the build.
# shellcheck disable=SC2086
javac --release 21 -encoding UTF-8 -Xlint:deprecation,removal ${JAVAC_OPTS:-} \
  -cp "lib/*" -d bin @bin/sources.txt
rm bin/sources.txt
echo "Compiled $(find bin -name '*.class' | wc -l | tr -d ' ') classes into bin/."
