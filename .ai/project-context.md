# Project Context Index (`story-gen-ai`)

> **Agent Rule**: Read this file FIRST to locate relevant files. Do NOT scan the entire repository. **Implementor must update this file after every implementation.**

## 1. Current Status
- **Phase**: Backend Core Setup — Spring Boot API, H2/PostgreSQL Profiles & Quality Gates (Security Removed for Future Implementation); Subagent Workflow & Javadoc Standard Configured
- **Last Updated**: 2026-12-05

## 2. Technology Stack & Commands
- **Backend**: Spring Boot 4.2.0, Java 25 (pass `"-Djava.version=21"` on JDK 21 hosts), Spring WebMVC, Spring Data JPA, SpringDoc OpenAPI, Lombok, `springboot4-dotenv` 5.1.0
- **Databases**:
  - `dev` profile (default): H2 (`jdbc:h2:file:./data/storygendb;AUTO_SERVER=TRUE`) + H2 TCP Server on port `9092` for DBeaver
  - `prod` profile: PostgreSQL (`jdbc:postgresql://...` via `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`)
- **Testing & Quality Gates**:
  - Custom JUnit 5 annotations in `story-gen-api/src/test/java/io/github/yubrajsahoo/story_gen_api/annotation/`:
    - `@UnitTest` (`@Tag("unit")`, `@ActiveProfiles("unit")`) — mock external DB/services/LLM calls with `@MockitoBean`
    - `@IntegrationTest` (`@Tag("integration")`, `@SpringBootTest`, `@ActiveProfiles("integration")`) — no mocks, excluded from default build (`groups=unit`)
  - Build & quality gates (from `story-gen-api/`):
    - Compile check (Step 2): `.\mvnw.cmd test-compile "-Djava.version=21"`
    - Unit tests + JaCoCo (>=80%) + Pitest (>=80%) + Sonar (Step 3): `.\mvnw.cmd clean verify "-Djava.version=21"` (or append `"-Dsonar.skip=true"` locally without `SONAR_TOKEN`)
    - Integration tests (Step 3): `.\mvnw.cmd test "-Dgroups=integration" "-Djava.version=21"`

## 3. Repository & File Map
- `AGENTS.md` — AI workflow, task classification, subagent pipeline, context/memory/report rules, Javadoc standard, and verification boundaries
- `README.md` — Project overview, tech stack, DB/DBeaver, and commands
- `.env.example` — Template for `SPRING_PROFILES_ACTIVE`, `DEV_DB_*`, `DB_*`, and `SONAR_TOKEN`
- `.gitignore` — Ignores `.ai/memories/`, `.ai/reports/`, `.env*`, H2 database files (`*.mv.db`, `*.trace.db`, `*.lock.db`, `story-gen-api/data/`), `.sonar/`, and build outputs
- `.ai/project-context.md` — This living context map
- `.ai/agents/` — Compact role guides (`planner.md`, `implementor.md`, `tester.md`, `reviewer.md`)
- `.ai/memories/` — Gitignored local agent memories (`planner.md`, `implementor.md`, `tester.md`, `reviewer.md`)
- `.ai/reports/` — Gitignored per-task agent reports (`<taskname>-YYYYMMDD-HHmm/<agent>.md`)
- `story-gen-api/pom.xml` — Maven build, WebMVC/JPA/OpenAPI dependencies, Surefire `groups=${groups}` (`unit` default), JaCoCo 80%, Pitest 80%, Sonar
- `story-gen-api/src/main/java/io/github/yubrajsahoo/story_gen_api/StoryGenApiApplication.java` — Spring Boot entrypoint (with Javadoc)
- `story-gen-api/src/main/java/io/github/yubrajsahoo/story_gen_api/config/H2ServerConfig.java` — `dev`-only H2 TCP server on port `9092`
- `story-gen-api/src/main/resources/application.yaml` — Base config (`spring.profiles.default: dev`, `.env` import, `open-in-view: false`)
- `story-gen-api/src/main/resources/application-dev.yaml` — Dev H2 file + `AUTO_SERVER=TRUE` + env credentials + H2 console
- `story-gen-api/src/main/resources/application-prod.yaml` — Prod PostgreSQL env-based config
- `story-gen-api/src/test/resources/application-unit.yaml` — Isolated unit test in-memory H2 config
- `story-gen-api/src/test/resources/application-integration.yaml` — Integration test DB config
- `story-gen-api/src/test/java/io/github/yubrajsahoo/story_gen_api/annotation/` — `@UnitTest` and `@IntegrationTest`
- `story-gen-api/src/test/java/io/github/yubrajsahoo/story_gen_api/unit/` — Unit tests (`StoryGenApiApplicationUnitTest`, `config/H2ServerConfigUnitTest`, `config/DatabaseProfileUnitTest`)
- `story-gen-api/src/test/java/io/github/yubrajsahoo/story_gen_api/integration/` — Integration tests (`config/DatabaseIntegrationTest`)

## 4. Architecture, APIs & Data Model
- `H2ServerConfig` (`@Profile("dev")`) starts an H2 TCP Server (`-tcp -tcpAllowOthers -tcpPort 9092`) alongside file-based `jdbc:h2:file:./data/storygendb;AUTO_SERVER=TRUE`.
- No authentication or security layer is currently active; security will be designed and implemented in a future task.

## 5. Key Decisions & Notes
- `com.h2database:h2` uses default (`compile`) scope so `org.h2.tools.Server` is available to `H2ServerConfig`.
- `maven-surefire-plugin` uses `<groups>${groups}</groups>` with `<groups>unit</groups>` default, so builds run only `@UnitTest` while `@IntegrationTest` runs via `"-Dgroups=integration"`.
- H2 embeds initial credentials (`DEV_DB_USERNAME`, `DEV_DB_PASSWORD`) into `./data/storygendb.mv.db` upon first creation.
- **Agent Workflow & Quality**: Pipeline tasks run Steps 1–4 via isolated per-role subagents (`planner`, `implementor`, `tester`, `reviewer`) with mandatory user gates; Step 1 preserves incomplete `.ai/reports/` folders (missing `reviewer.md`); all Java types and `public`/`protected` methods require Javadoc.
- **Business-Layer Interface Convention**: Every business layer (e.g., services, domain services, AI/external business clients, use-cases, managers, orchestrators—excluding pure entities/DTOs, Spring Data repositories, controllers, and `@Configuration` classes) separates the contract interface in `<layer>/<Name>.java` (e.g., `service/<Name>Service.java`) from its Spring bean implementation in `<layer>/impl/<Name>Impl.java` (e.g., `service/impl/<Name>ServiceImpl.java`); callers and tests inject the `<Name>` interface, implemented methods carry `@Override`, and both interface and `*Impl` include Javadoc.
