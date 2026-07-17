See [AGENTS.md](AGENTS.md) for project instructions.

## Continuous Testing Watcher

When the Quarkus app is running in dev mode with continuous testing enabled, set up a background test watcher at the start of each session:

### Setup
1. Enable app file logging: `quarkus_app_log` with action `enable`
2. Run the watcher script in the background: `bash .claude/scripts/quarkus-test-watcher.sh`
3. The script exits on each test result (PASS or FAIL) — restart it after each notification

### On FAIL
The terminal watcher (looping script) handles immediate notification with red output, root cause, and clickable links.
Additionally, run `.claude/scripts/quarkus-test-watcher-oneshot.sh` in the background — when it fires:
1. Read the relevant source files mentioned in the failure
2. Provide a quick diagnosis and suggested fix in the chat
3. Restart the one-shot watcher

### On PASS
The terminal watcher handles immediate green notification.
When the one-shot watcher fires with PASS:
1. Congratulate the user in chat
2. Restart the one-shot watcher

### Stopping
When the user asks to stop the app (`quarkus_stop`), also kill all test watchers:
```
pkill -f "quarkus-test-watcher" 2>/dev/null
```

### Key details
- Use `reuseExistingTerminalWindow: true` to keep output in one terminal tab
- Use `timeout: 100` when starting the watcher via `execute_terminal_command` to avoid blocking the terminal
- The watcher script uses process substitution (`< <(tail ...)`) and `pkill -P $$ tail` for clean exit — this is required so the background task properly completes and triggers a notification
- To navigate to a file at a specific line in IntelliJ: `open "idea://open?file=<absolute-path>&line=<line>"`
- Do NOT auto-open files — let the user click the links in the terminal
