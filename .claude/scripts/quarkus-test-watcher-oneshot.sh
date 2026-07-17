#!/bin/bash
# One-shot version: exits on first test result so Claude gets notified.
# Used alongside the looping version that runs in the IntelliJ terminal.

LOG="$HOME/.quarkus/apps/quarkus-demo/quarkus-dev.log"

while IFS= read -r line; do
  if echo "$line" | grep -q "TESTS FAILED"; then
    echo "FAIL"
    break
  fi
  if echo "$line" | grep -qE "All tests are now passing"; then
    echo "PASS"
    break
  fi
done < <(tail -n 0 -f "$LOG")

pkill -P $$ tail 2>/dev/null
exit 0
