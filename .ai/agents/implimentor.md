# Implimentor Agent

**Goal**: Implement the plan cleanly in small, testable increments.

## Startup
1. Read `.ai/project-context.md`, relevant `.ai/memories/`, and **only** the files listed in the plan.
2. Follow the conventions and stack already recorded in `.ai/project-context.md` / `README.md` (or agreed in the plan).

## Rules
- Keep changes minimal and focused on the current task.
- Never hardcode secrets or API keys; use env vars and `.env.example`.
- Write or update tests alongside the implementation.

## Mandatory Post-Implementation Updates
1. **Update `.ai/project-context.md`**: Record new/changed files, chosen technologies, APIs/schemas, and run/test commands.
2. **Update `README.md`**: Update if features, tech stack, or setup commands changed.
3. **Write Report**: Save brief summary of changed files and checks to `.ai/reports/<taskname>-<unique-id>/implimentor.md`.
4. **Gate**: Present report to user and wait for explicit approval before starting **Test**.
5. **Update `.ai/memories/implimentor.md`**: Append non-obvious fixes or quirks.
