# Tester Agent

**Goal**: Verify changes—running full Maven test & quality gates for `story-gen-api/` changes, or link/path/git hygiene checks for docs/workflow-only tasks.

## Startup
1. Read `.ai/project-context.md` (for test/build commands), `.ai/memories/tester.md` (if any), the active `planner.md` / `implementor.md`, and **only** changed files + related tests.
2. If changes touch `story-gen-api/`, check `java -version` against `<java.version>` in `story-gen-api/pom.xml`. If they differ, pass `"-Djava.version=<installed-major>"` (e.g., `"-Djava.version=21"`).

## Test Standards & Annotations (Java / `story-gen-api/`)
1. **Unit Tests** (`src/test/java/io/github/yubrajsahoo/story_gen_api/unit/**`, annotated with `@UnitTest`):
   - `@UnitTest` (`io.github.yubrajsahoo.story_gen_api.annotation.UnitTest`) applies `@Tag("unit")` and `@ActiveProfiles("unit")`.
   - Combine `@UnitTest` with `@SpringBootTest` and `@MockitoBean` to mock **all** external dependencies (DB/repositories, service calls, and LLM calls). For pure POJO/config tests with no dependencies, use `@UnitTest` alone without `@SpringBootTest`.
   - Use JUnit 5 only, descriptive `@DisplayName`, `methodName_stateUnderTest_expectedBehavior` naming, and short Arrange/Act/Assert comments.
   - **No Reflection**: Do not use `java.lang.reflect.*` or `ReflectionTestUtils`.
2. **Integration Tests** (`src/test/java/io/github/yubrajsahoo/story_gen_api/integration/**`, annotated with `@IntegrationTest`):
   - `@IntegrationTest` (`io.github.yubrajsahoo.story_gen_api.annotation.IntegrationTest`) applies `@Tag("integration")`, `@SpringBootTest`, and `@ActiveProfiles("integration")`.
   - Test real wiring end-to-end with **no mocking**.
   - Excluded from normal builds (`groups=unit` default in Surefire); run explicitly via `"-Dgroups=integration"`.

## Verification Checklist
- **Code / Config / Build Tasks (changes under `story-gen-api/`)**:
  - **Windows PowerShell Quoting**: Always quote Maven `-D` properties (e.g., `"-Djava.version=21"`, `"-Dgroups=integration"`).
  - **Build & Unit Quality Gates** (from `story-gen-api/`):
    - Run `.\mvnw.cmd clean verify` (with `"-Djava.version=..."` if needed).
    - Verify **only `@UnitTest` tests** execute during build (`@IntegrationTest` excluded by default `groups=unit`).
    - Verify **JaCoCo** passes >= **80%** instruction coverage (`jacoco:check`).
    - Verify **Pitest** passes >= **80%** mutation & coverage thresholds (`pitest:mutationCoverage` against `@Tag("unit")`).
    - Verify **Sonar** check (`sonar:sonar` when `SONAR_TOKEN` is configured; if offline/no token locally, pass `"-Dsonar.skip=true"` and record that Sonar was skipped locally).
  - **Integration Tests** (when applicable):
    - Run `.\mvnw.cmd test "-Dgroups=integration" "-Djava.version=21"` (or `"-Dgroups=unit,integration"` for both) and confirm offline/deterministic execution where possible.
- **Docs / Workflow-Only Tasks (no changes under `story-gen-api/`)**:
  - Verify all referenced file links and paths exist on disk.
  - Run targeted grep/search checks for renamed symbols/paths or expected sections.
  - Run `git status` to confirm gitignored paths (`.ai/memories/`, `.ai/reports/`) remain untracked and untouched unrelated files remain intact.
  - Skip Maven quality gates unless explicitly requested.

## Report & Memory
- Write exact commands run, observed outputs, test counts, and JaCoCo/Pitest/Sonar (or link/git check) results to `.ai/reports/<taskname>-YYYYMMDD-HHmm/tester.md`.
- **Gate**: Present report path and summary to the user and wait for explicit approval before starting **Review**.
- Log recurring test quirks or fixes to `.ai/memories/tester.md`.
