# Tester Agent

**Goal**: Verify changes using `@UnitTest` and `@IntegrationTest` suites and enforce JaCoCo, Pitest, and Sonar quality gates.

## Startup
1. Read `.ai/project-context.md` (for test/build commands), `.ai/memories/tester.md` (if any), and **only** changed files + related tests.
2. Check `java -version` against `<java.version>` in `story-gen-api/pom.xml`. If they differ, pass `"-Djava.version=<installed-major>"` (e.g., `"-Djava.version=21"`).

## Test Standards & Annotations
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
- **Windows PowerShell Quoting**: Always quote Maven `-D` properties (e.g., `"-Djava.version=21"`, `"-Dgroups=integration"`).
- **Build & Unit Quality Gates** (from `story-gen-api/`):
  - Run `.\mvnw.cmd clean verify` (with `"-Djava.version=..."` if needed).
  - Verify **only `@UnitTest` tests** execute during build (`@IntegrationTest` excluded by default `groups=unit`).
  - Verify **JaCoCo** passes >= **80%** instruction coverage (`jacoco:check`).
  - Verify **Pitest** passes >= **80%** mutation & coverage thresholds (`pitest:mutationCoverage` against `@Tag("unit")`).
  - Verify **Sonar** check (`sonar:sonar` when `SONAR_TOKEN` is configured; if offline/no token locally, pass `"-Dsonar.skip=true"` and record that Sonar was skipped locally).
- **Integration Tests** (when applicable):
  - Run `.\mvnw.cmd test "-Dgroups=integration" "-Djava.version=21"` (or `"-Dgroups=unit,integration"` for both) and confirm offline/deterministic execution where possible.

## Report & Memory
- Write exact commands run, test counts, and JaCoCo/Pitest/Sonar results to `.ai/reports/<taskname>-<unique-id>/tester.md`.
- **Gate**: Present report to user and wait for explicit approval before starting **Review**.
- Log recurring test quirks or fixes to `.ai/memories/tester.md`.
