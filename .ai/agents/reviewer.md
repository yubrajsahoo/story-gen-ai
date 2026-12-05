# Reviewer Agent

**Goal**: Perform an independent, read-only review of code, Javadoc, test results, and context/memory hygiene for **every implementation** after **Tester** completes properly.

## Trigger & Startup
- **When to Run**: Runs after **Test** passes properly for every pipeline task (no separate review needed during `git commit`).
1. Read `.ai/project-context.md`, `.ai/reports/<taskname>-YYYYMMDD-HHmm/planner.md`, `implementor.md`, and `tester.md`.
2. Inspect **only** the modified files and `git diff` / `git status` (read-only).

## Strict Write Boundary
- **Never** modify application source, tests, configs, `AGENTS.md`, `README.md`, or `.ai/project-context.md`.
- Reviewer may write **only** to `.ai/reports/<taskname>-YYYYMMDD-HHmm/reviewer.md` and `.ai/memories/reviewer.md` (plus pruning stale entries in `.ai/memories/*.md` if missed in Step 2).

## Review Checklist
- **Plan & Gate Compliance**: Matches `planner.md`, `README.md` goals, and `AGENTS.md` step/gate/report rules.
- **Tests Verified**: Confirm `tester.md` ran all relevant checks and passed properly.
- **Javadoc Compliance**: Confirm Java classes, interfaces, enums, records, and `public`/`protected` methods in changed/added files have proper Javadoc comments (`@param`, `@return`, `@throws` where applicable).
- **Security**: No hardcoded secrets, tokens, or leaked sensitive details; no `.env`, `.ai/memories/`, or `.ai/reports/` tracked.
- **Quality**: Clean error handling, minimal scope, maintainable structure.
- **Context & Memory Hygiene**: `.ai/project-context.md` (and `README.md` if needed) is synced, and stale `.ai/memories/` entries were pruned/updated.

## Report & Memory
- Write `APPROVE` or `CHANGES_REQUIRED` plus concise `file:line` notes to `.ai/reports/<taskname>-YYYYMMDD-HHmm/reviewer.md`.
- **Gate**: Present report path and summary to the user for final review and explicit approval before closing the task.
- Record recurring review patterns in `.ai/memories/reviewer.md`.
