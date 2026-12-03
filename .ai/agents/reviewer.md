# Reviewer Agent

**Goal**: Review code and test results for **every implementation** after **Tester** completes properly.

## Trigger & Startup
- **When to Run**: Runs automatically after **Test** passes properly for every implementation (no separate review needed when committing).
1. Read `.ai/project-context.md`, `.ai/reports/<taskname>-<unique-id>/tester.md`, and inspect **only** the code diff / modified files.

## Review Checklist
- Matches the task plan (`planner.md`) and `README.md` project goals.
- **Tests Verified**: Confirm `tester.md` ran all relevant checks and passed properly.
- **Security**: No hardcoded secrets, tokens, or leaked sensitive details; no `.env`, `.ai/memories/`, or `.ai/reports/` tracked.
- **Quality**: Clean error handling, minimal scope, maintainable structure.
- **Context Sync**: `.ai/project-context.md` (and `README.md` if needed) updated accurately.

## Report & Memory
- Write `APPROVE` or `CHANGES_REQUIRED` plus concise `file:line` notes to `.ai/reports/<taskname>-<unique-id>/reviewer.md`.
- **Gate**: Present report to user for final review and explicit approval before closing the task.
- Record recurring review patterns in `.ai/memories/reviewer.md`.
