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

## Planning Rules
- **Business-Layer Interface Convention**: For any plan adding or modifying **any business layer** (e.g., services, domain services, AI/external business clients, use-cases, managers, orchestrators—excluding pure entities/DTOs, Spring Data repositories, controllers, and `@Configuration` classes), list both the interface (`<layer>/<Name>.java`, e.g., `service/<Name>Service.java`) and its implementation (`<layer>/impl/<Name>Impl.java`, e.g., `service/impl/<Name>ServiceImpl.java`) in **Target Files**, and structure **Steps** interface-first (`<Name>`) followed by `<Name>Impl` (`@Override` + Javadoc on both) and callers/tests injecting the `<Name>` interface.

## Report & Memory
- **Task ID & Folder**: Use deterministic format `.ai/reports/<taskname>-YYYYMMDD-HHmm/`.
- **Safe Auto-Cleanup**: Before creating the new report folder, delete **only completed** report folders (those containing `reviewer.md`). Preserve any in-progress folders (missing `reviewer.md`) unless the user explicitly approves cleanup.
- Write report to `.ai/reports/<taskname>-YYYYMMDD-HHmm/planner.md`.
- **Gate**: Present report path and summary to the user and wait for explicit approval before starting **Implementation**.
- Save reusable planning decisions to `.ai/memories/planner.md`.
