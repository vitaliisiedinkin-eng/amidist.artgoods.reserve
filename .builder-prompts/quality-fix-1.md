Fix the Android project at /tmp/ami-creative-cart so the failing quality-fix-1 step passes.

Use these orchestrator instructions: /home/codex-agent/codex-app-agent/AGENTS.md
Screen spec: /home/codex-agent/codex-app-agent/screens-shop.md
Do not push to GitHub, do not update Asana, and do not send Slack.

Recent failure log:
```text
=== QUALITY CHECK: /tmp/ami-creative-cart ===

WARN: Only 1 commit(s) — final implementation commit may not exist yet
  OK: Repository: 12 entries
  OK: 9 images
  OK: All images valid
  OK: No placeholder-like drawable images
  OK: No empty onClick
  OK: No obvious no-op onClick handlers
  OK: icon.png (1033894B)
FAIL: Manifest references .SkeletonApplication but class not found — CRASH
  OK: HomeScreen.kt: 355 lines
  OK: No project-local agent instruction files
  OK: dynamicColor not enabled
  OK: Google Fonts dependency found
FAIL: font_certs.xml missing
  OK: HorizontalPager used
  OK: No drawable resources detected in AsyncImage lines

=== RESULT: 2 error(s) ===
FIX ALL ISSUES BEFORE PUSH

```
