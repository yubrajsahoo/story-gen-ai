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

## 2. Task Classification & Execution Pipeline (`.ai/agents/`)

- **Exempt Tasks**: Pure read-only Q&A/diagnostics and git-only commands (`git status`, `git commit`, etc.) are exempt from the 4-step pipeline.
- **Pipeline Tasks**: **All** tasks that modify code, configuration, build files, documentation, or agent workflow files must execute sequentially through Steps 1–4 (`Plan -> Implement -> Test -> Review`), with a **mandatory user approval gate** after each step:
  1. **Plan** ([`.ai/agents/planner.md`](.ai/agents/planner.md)) — Break task into small steps, target files, and test plan -> write `planner.md` -> **stop & wait for user approval**.
  2. **Implementation** ([`.ai/agents/implementor.md`](.ai/agents/implementor.md)) — Implement minimal changes + tests; update `.ai/project-context.md` (and `README.md` if needed) -> write `implementor.md` -> **stop & wait for user approval**.
  3. **Test** ([`.ai/agents/tester.md`](.ai/agents/tester.md)) — Run full verification suite/quality gates (or docs/link/git checks for non-code tasks) -> write `tester.md` -> **stop & wait for user approval**.
  4. **Review** ([`.ai/agents/reviewer.md`](.ai/agents/reviewer.md)) — Mandatory for **every implementation** after **Test** passes: inspect diff, `tester.md`, Javadoc, and context/memory sync -> write `reviewer.md` -> **stop & wait for user approval**.
- **Subagent Isolation Rule**: Antigravity and subagent-capable clients **must** define and invoke a dedicated isolated subagent (`planner`, `implementor`, `tester`, `reviewer`) per step, seeding its system prompt with the exact contents of `.ai/agents/<role>.md` and the active `.ai/reports/<taskname>-YYYYMMDD-HHmm/` path. If a client lacks subagent tools, it **must** read `.ai/agents/<role>.md` in full before acting in that step.

> **Gate Rule**: Never auto-advance to the next step. Always share the generated report path + brief summary and wait for the user to review and explicitly allow the next step. No separate review is required during `git commit`.

---

## 3. Project Context, Memories & Reports

- **Project Context (`.ai/project-context.md`)**:
  - Living index of chosen technologies, directory/file map, commands, and current progress.
  - **Mandatory**: Step 2 (`implementor`) must update `.ai/project-context.md` after every implementation so future agents never need to rediscover the codebase.
- **Agent Memories (`.ai/memories/`)**:
  - Store reusable discoveries, decisions, and recurring fixes here (`planner.md`, `implementor.md`, `tester.md`, `reviewer.md`).
  - **Memory Hygiene**: Step 2 (`implementor`) and Step 4 (`reviewer`) must prune or update stale entries in `.ai/memories/*.md` whenever code, stack, or conventions change.
  - Gitignored; **never** commit `.ai/memories/`.
- **Agent Reports (`.ai/reports/<taskname>-YYYYMMDD-HHmm/`)**:
  - **Safe Auto-Cleanup**: At the start of Step 1 (**Plan**) of a new task, delete **only completed** report folders (those containing `reviewer.md`). Preserve any in-progress report folders (missing `reviewer.md`) unless the user explicitly approves cleanup.
  - All 4 agents for the active task share that single `.ai/reports/<taskname>-YYYYMMDD-HHmm/` folder and write concise reports: `planner.md`, `implementor.md`, `tester.md`, `reviewer.md`.
  - Gitignored; **never** commit `.ai/reports/`.

---

## 4. Engineering, Javadoc & Verification Rules

- **Incremental Tech Decisions**: Do not assume or lock in unchosen technologies ahead of time. Record technology choices in `README.md` and `.ai/project-context.md` as they are decided and implemented.
- **Small Increments**: Implement in focused, testable steps rather than sweeping unverified rewrites.
- **Security**: Never hardcode secrets, tokens, or API keys. Use environment variables and keep `.env.example` updated when env vars are introduced.
- **Javadoc Standard**: Add proper Javadoc comments on all Java classes, interfaces, enums, records, and `public`/`protected` methods (including `@param`, `@return`, and `@throws` tags where applicable).
- **Verification Boundary**:
  - **Step 2 (`implementor`)**: Write or update tests alongside implementation and run only compile or targeted smoke checks.
  - **Step 3 (`tester`)**: Run the full verification suite and quality gates (Maven `clean verify`, JaCoCo, Pitest, Sonar, and integration tests when applicable; or file-link, grep, and `git status` checks for docs/workflow-only tasks). Never claim completion without observing passing checks.

---

## 5. Definition of Done

A task is complete only when:
1. Relevant build, lint, Javadoc, and test/verification checks pass in Step 3 (`tester`).
2. `.ai/project-context.md` is updated with new/modified files, tech choices, and commands.
3. `README.md` is updated if project features, stack, or setup instructions changed.
4. Agent reports (`planner.md`, `implementor.md`, `tester.md`, `reviewer.md`) are written to `.ai/reports/<taskname>-YYYYMMDD-HHmm/` and stale `.ai/memories/` entries are pruned/updated.
5. No secrets, `.env` files, `.ai/memories/`, or `.ai/reports/` files are staged or committed.
