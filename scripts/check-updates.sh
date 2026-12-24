#!/usr/bin/env bash
# Lists the direct libraries in libraries.txt that have a newer release on Maven Central.
# Dependabot cannot read libraries.txt, so a weekly CI job runs this instead.
#   ./scripts/check-updates.sh
set -euo pipefail
cd "$(dirname "$0")/.."
repo_url="${MAVEN_REPO_URL:-https://repo1.maven.org/maven2}"
outdated=0
while read -r ga; do
  group="${ga%%:*}"; artifact="${ga#*:}"
  current="$(grep -E "^$ga:" libraries.txt | head -1 | cut -d' ' -f1 | cut -d: -f3)"
  latest="$(curl -fsSL "$repo_url/${group//.//}/$artifact/maven-metadata.xml" \
    | tr -d '\n' | sed -E 's|.*<release>([^<]+)</release>.*|\1|')"
  if [[ "$current" == "$latest" ]]; then
    echo "up to date: $ga $current"
  else
    echo "UPDATE AVAILABLE: $ga $current -> $latest"
    outdated=1
  fi
done < <(grep -E '^DIRECT=' scripts/resolve-libraries.sh | cut -d'"' -f2 | tr ' ' '\n' | cut -d: -f1,2)
if [[ $outdated -eq 1 ]]; then
  echo
  echo "To update: change DIRECT in scripts/resolve-libraries.sh, run it, then ./scripts/eclipse-classpath.sh."
fi
