# AGENTS.md — AI Agent Operating Guide

This file instructs Antigravity and all coding agents on **how to manage agents, context, memories, reports, and quality** in this repository.
Project details, features, and evolving technology choices live in [`README.md`](README.md) and [`.ai/project-context.md`](.ai/project-context.md).

---

## 1. Context-First Rule (No Full-Repo Scans)

To stay fast and token-efficient, **do not scan the entire repository on every task**:
1. Always read [`.ai/project-context.md`](.ai/project-context.md) first to see current status, chosen stack, commands, and file locations.
2. Read only relevant files in `.ai/memories/` if prior context exists.
3. Read [`README.md`](README.md) when high-level project goals or setup details are needed.
4. Open **only** the specific files relevant to the current task.

---

## 2. Task Execution Pipeline (`.ai/agents/`)

**Every task** must execute sequentially through these 4 steps, with a **mandatory user approval gate** after each step:
1. **Plan** ([`.ai/agents/planner.md`](.ai/agents/planner.md)) — Break task into small steps, target files, and test cases -> write `planner.md` -> **stop & wait for user approval**.
2. **Implementation** ([`.ai/agents/implimentor.md`](.ai/agents/implimentor.md)) — Implement minimal changes + tests; update `.ai/project-context.md` (and `README.md` if stack/setup changes) -> write `implimentor.md` -> **stop & wait for user approval**.
3. **Test** ([`.ai/agents/tester.md`](.ai/agents/tester.md)) — Run verification/test commands -> write `tester.md` -> **stop & wait for user approval**.
4. **Review** ([`.ai/agents/reviewer.md`](.ai/agents/reviewer.md)) — Review the diff for correctness, security, tests, and context sync -> write `reviewer.md` -> **stop & wait for user approval**.

> **Gate Rule**: Never auto-advance to the next step. Always share the generated report path + brief summary and wait for the user to review and explicitly allow the next step.
> **Pre-Commit Auto-Review**: Before running any `git commit`, automatically run the **Reviewer** agent ([`.ai/agents/reviewer.md`](.ai/agents/reviewer.md)) on the staged/pending diff and prepare `reviewer.md` under `.ai/reports/<taskname>-<unique-id>/` (cleaning old reports first if running standalone as `pre-commit-<unique-id>`). Never commit until the report is `APPROVE` and reviewed/approved by the user.

---

## 3. Project Context, Memories & Reports

- **Project Context (`.ai/project-context.md`)**:
  - Living index of chosen technologies, directory/file map, commands, and current progress.
  - **Mandatory**: Update `.ai/project-context.md` after every implementation so future agents never need to rediscover the codebase.
- **Agent Memories (`.ai/memories/`)**:
  - Store reusable discoveries, decisions, and recurring fixes here (e.g., `planner.md`, `implimentor.md`, `tester.md`, `reviewer.md`).
  - Gitignored; **never** commit `.ai/memories/`.
- **Agent Reports (`.ai/reports/<taskname>-<unique-id>/`)**:
  - **Auto-Cleanup**: At the start of Step 1 (**Plan**) of every new task, automatically delete all old report folders/files inside `.ai/reports/` before creating the new `<taskname>-<unique-id>` directory.
  - All 4 agents for the active task share that single `.ai/reports/<taskname>-<unique-id>/` folder and write concise reports: `planner.md`, `implimentor.md`, `tester.md`, `reviewer.md`.
  - Gitignored; **never** commit `.ai/reports/`.

---

## 4. Engineering & Decision Rules

- **Incremental Tech Decisions**: Do not assume or lock in unchosen technologies ahead of time. Record technology choices in `README.md` and `.ai/project-context.md` as they are decided and implemented.
- **Small Increments**: Implement in focused, testable steps rather than sweeping unverified rewrites.
- **Security**: Never hardcode secrets, tokens, or API keys. Use environment variables and keep `.env.example` updated when env vars are introduced.
- **Verification**: Always write and run tests for implemented behavior; never claim completion without observing passing checks.

---

## 5. Definition of Done

A task is complete only when:
1. Relevant build, lint, and test checks pass.
2. `.ai/project-context.md` is updated with new/modified files, tech choices, and commands.
3. `README.md` is updated if project features, stack, or setup instructions changed.
4. Agent reports are written to `.ai/reports/<taskname>-<unique-id>/`.
5. No secrets, `.env` files, `.ai/memories/`, or `.ai/reports/` files are staged or committed.
