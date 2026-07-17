#!/bin/bash
# Runs in the IntelliJ terminal. Watches Quarkus continuous testing log
# and prints colored output with clickable links directly to the terminal.
# Loops continuously — no round-trip through Claude needed for notifications.

LOG="$HOME/.quarkus/apps/quarkus-demo/quarkus-dev.log"

APP_PKG="com\.ibm\.fruit"

while true; do
  buf=""
  capture=false
  rootcause=""

  while IFS= read -r line; do
    # Notify when tests start running
    if echo "$line" | grep -q "Starting test run"; then
      ts=$(date "+%H:%M:%S")
      printf "\033[33m[%s] ⏳ %s\033[0m\n" "$ts" "$line"
    fi
    # Track first app code frame from stack traces (closest to the error) as root cause
    if [ -z "$rootcause" ] && echo "$line" | grep -qE "${APP_PKG}" && ! echo "$line" | grep -q "Test" && ! echo "$line" | grep -q "ClientProxy" && ! echo "$line" | grep -q "Unknown Source"; then
      rc=$(echo "$line" | grep -oE "at ${APP_PKG}[a-zA-Z0-9_.]*\([A-Za-z]+\.java:[0-9]+\)")
      if [ -n "$rc" ]; then
        rootcause="$rc"
      fi
    fi
    if echo "$line" | grep -q ">>>>>> Summary:"; then
      capture=true
      buf=""
    fi
    if [ "$capture" = true ]; then
      buf="${buf}${line}"$'\n'
    fi
    if echo "$line" | grep -q "TESTS FAILED"; then
      capture=false
      # Read next line to get "due to changes to"
      read -r nextline
      changemsg=$(echo "$nextline" | grep -oE "due to changes to [^ .]*")
      count=$(echo "$line" | grep -oE '[0-9]+ TESTS FAILED')
      ts=$(date "+%H:%M:%S")
      if [ -n "$changemsg" ]; then
        printf "\033[31m[%s] 🔴 %s (%s)\033[0m\n" "$ts" "$count" "$changemsg"
      else
        printf "\033[31m[%s] 🔴 %s\033[0m\n" "$ts" "$count"
      fi
      # Extract first error message from summary for root cause
      errmsg=$(echo "$buf" | grep -E '#[a-zA-Z0-9_]+\(' | head -1 | sed 's/^[^)]*) [^)]*) *//')
      if [ -n "$rootcause" ]; then
        if [ -n "$errmsg" ]; then
          printf "\033[31m  Root cause: %s — %s\033[0m\n" "$rootcause" "$errmsg"
        else
          printf "\033[31m  Root cause: %s\033[0m\n" "$rootcause"
        fi
      fi
      echo "$buf" | grep -oE '[a-z][a-zA-Z0-9_.]+#[a-zA-Z0-9_]+\([A-Za-z]+\.java:[0-9]+\)' | while read -r ref; do
        fqn=$(echo "$ref" | sed 's/#/./')
        printf "\033[31m  at %s\033[0m\n" "$fqn"
      done
      break
    fi
    if echo "$line" | grep -qE "All tests are now passing"; then
      # Read next line to get "due to changes to"
      read -r nextline
      changemsg=$(echo "$nextline" | grep -oE "due to changes to [^ .]*")
      ts=$(date "+%H:%M:%S")
      if [ -n "$changemsg" ]; then
        printf "\033[32m[%s] 🟢 All tests passing (%s)\033[0m\n" "$ts" "$changemsg"
      else
        printf "\033[32m[%s] 🟢 All tests passing\033[0m\n" "$ts"
      fi
      break
    fi
  done < <(tail -n 0 -f "$LOG")

  pkill -P $$ tail 2>/dev/null
  sleep 0.1
done
