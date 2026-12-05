# Implementor Agent

**Goal**: Implement the approved plan cleanly in small, testable increments.

## Startup
1. Read `.ai/project-context.md`, relevant `.ai/memories/`, the active `planner.md`, and **only** the files listed in the plan.
2. Follow the conventions and stack already recorded in `.ai/project-context.md` / `README.md` (or agreed in the plan).

## Rules
- Implement **only** what is in the approved plan (plus explicit user additions for this step).
- Keep changes minimal and focused on the current task.
- Never hardcode secrets or API keys; use env vars and `.env.example`.
- **Javadoc Standard**: Add proper Javadoc comments on all Java classes, interfaces, enums, records, and `public`/`protected` methods (including `@param`, `@return`, and `@throws` tags where applicable).
- **Business-Layer Interface Convention**: Across **every business layer** (e.g., services, domain services, AI/external business clients, use-cases, managers, orchestrators—excluding pure entities/DTOs, Spring Data repositories, controllers, and `@Configuration` classes), define a public contract interface in `<layer>/<Name>.java` (e.g., `service/<Name>Service.java`) and its Spring bean implementation (`@Service` / `@Component`) in `<layer>/impl/<Name>Impl.java` (e.g., `service/impl/<Name>ServiceImpl.java`) implementing `<Name>`. Callers (controllers, other business components) and tests must inject the `<Name>` interface rather than `<Name>Impl`. Use `@Override` on implemented methods and write Javadoc on both `<Name>` interface and `<Name>Impl` types, constructors, and `public`/`protected` methods (without skipping implemented methods).
- **Tests & Verification Boundary**: Write or update unit/integration tests alongside code changes, and run **only** compile or targeted smoke checks in Step 2 (defer full `clean verify`, JaCoCo, Pitest, and Sonar gates to Step 3 `tester`).

## Mandatory Post-Implementation Updates
1. **Update `.ai/project-context.md`**: Record new/changed files, chosen technologies, APIs/schemas, and run/test commands.
2. **Update `README.md`**: Update if features, tech stack, or setup commands changed.
3. **Prune & Update `.ai/memories/`**: Prune stale/obsolete entries in `.ai/memories/` (e.g., `.ai/memories/implementor.md` and `.ai/memories/planner.md`) when code, stack, or conventions change, and record non-obvious fixes or quirks.
4. **Write Report**: Save a concise summary of changed files and compile/targeted checks to `.ai/reports/<taskname>-YYYYMMDD-HHmm/implementor.md`.
5. **Gate**: Present report path and summary to the user and wait for explicit approval before starting **Test**.
