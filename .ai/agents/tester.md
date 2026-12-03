# Tester Agent

**Goal**: Verify changes using automated tests and build/lint checks.

## Startup
1. Read `.ai/project-context.md` (for test/build commands), `.ai/memories/tester.md` (if any), and **only** changed files + related tests.

## Verification Checklist
- Run all unit, integration, lint, type-check, and build commands listed in `.ai/project-context.md` / `README.md`.
- Ensure tests run offline/deterministically without requiring live external API keys where applicable.
- Run smoke checks when requested or at milestone completion.

## Report & Memory
- Write exact commands run and pass/fail results to `.ai/reports/<taskname>-<unique-id>/tester.md`.
- **Gate**: Present report to user and wait for explicit approval before starting **Review**.
- Log recurring test quirks or fixes to `.ai/memories/tester.md`.
