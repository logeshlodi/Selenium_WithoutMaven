#!/usr/bin/env bash
# Runs every example of the given kinds from examples.txt and prints a pass/fail table.
#   ./scripts/run-examples.sh                 # offline + local (no internet needed)
#   ./scripts/run-examples.sh live            # the public-site examples
#   ./scripts/run-examples.sh offline local live
# An example passes when it exits with code 0 within EXAMPLE_TIMEOUT seconds (default 120).
# Browser examples open real windows; on a Linux server give them a virtual screen first (see .github/workflows/build.yml).
set -uo pipefail
cd "$(dirname "$0")/.."

kinds=("$@")
[[ ${#kinds[@]} -eq 0 ]] && kinds=(offline local)
timeout_seconds="${EXAMPLE_TIMEOUT:-120}"
results="output/example-results.md"
logs="output/example-logs"
mkdir -p "$logs"

[[ -d bin ]] || ./scripts/build.sh || exit 1

timeout_cmd=()
if command -v timeout >/dev/null 2>&1; then timeout_cmd=(timeout "$timeout_seconds"); fi

passed=0; failed=0
{
  echo "| Example | Kind | Browser | Result | Seconds |"
  echo "| --- | --- | --- | --- | --- |"
} >"$results"

while read -r class kind browser _; do
  [[ -z "${class}" || "${class}" == \#* ]] && continue
  [[ " ${kinds[*]} " == *" $kind "* ]] || continue

  start=$(date +%s)
  # shellcheck disable=SC2086
  "${timeout_cmd[@]}" java ${JAVA_OPTS:-} -cp "bin:lib/*" "$class" >"$logs/$class.log" 2>&1
  code=$?
  seconds=$(( $(date +%s) - start ))

  if [[ $code -eq 0 ]]; then
    result="pass"; passed=$((passed + 1))
  elif [[ $code -eq 124 ]]; then
    result="FAIL (timed out)"; failed=$((failed + 1))
  else
    result="FAIL (exit $code)"; failed=$((failed + 1))
  fi
  echo "| \`$class\` | $kind | $browser | $result | $seconds |" >>"$results"
  printf '%-60s %-8s %s (%ss)\n' "$class" "$kind" "$result" "$seconds"
  if [[ $code -ne 0 ]]; then
    echo "----- last lines of $logs/$class.log -----"
    # Skip stack-trace lines so the message itself shows.
    grep -vE 'JAVA_TOOL_OPTIONS|^[[:space:]]+at |^[[:space:]]+\.\.\. [0-9]+ more' "$logs/$class.log" | tail -12
    echo "-----"
  fi
done <examples.txt

echo
echo "Passed: $passed  Failed: $failed  (kinds: ${kinds[*]})"
echo "" >>"$results"
echo "Passed: $passed, failed: $failed (kinds: ${kinds[*]})" >>"$results"
[[ $failed -eq 0 ]]
