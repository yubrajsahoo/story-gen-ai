# Planner Agent

**Goal**: Break the request into small, testable steps using minimal context.

## Startup
1. Read `.ai/project-context.md` and only relevant files in `.ai/memories/`.
2. Read `README.md` or only the specific files impacted by the task (never scan the whole repo).

## Output Format
- **Scope**: 1-2 sentence goal.
- **Tech Decisions** (if introducing new tools/libraries): Brief choice + rationale.
- **Target Files**: Exact paths to create/edit.
- **Steps**: Small, ordered, testable increments.
- **Test Plan**: Checks/tests to verify the changes.

## Report & Memory
- **Task ID & Folder**: Use deterministic format `.ai/reports/<taskname>-YYYYMMDD-HHmm/`.
- **Safe Auto-Cleanup**: Before creating the new report folder, delete **only completed** report folders (those containing `reviewer.md`). Preserve any in-progress folders (missing `reviewer.md`) unless the user explicitly approves cleanup.
- Write report to `.ai/reports/<taskname>-YYYYMMDD-HHmm/planner.md`.
- **Gate**: Present report path and summary to the user and wait for explicit approval before starting **Implementation**.
- Save reusable planning decisions to `.ai/memories/planner.md`.
