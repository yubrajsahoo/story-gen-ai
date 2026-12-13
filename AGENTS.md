# AI Agent Instructions (`story-gen-ai`)

This file is auto-loaded every session. Keep reads minimal and targeted—**never scan the entire repository or read `.ai/` docs unless the task actually requires them**.

## 1. Strict On-Demand Reading (Do Not Pre-Load Everything)

- **Simple questions, explanations, or single-file edits**: Answer directly or read **only** the named/target file(s). Do **not** read `.ai/*` files or list directories.
- **Never scan the whole project**: Avoid recursive directory listings, broad workspace greps, or reading unrelated source files. Rely on the paths below first.

| Document | Read ONLY When |
| --- | --- |
| [.ai/project-context.md](.ai/project-context.md) | Designing new features, adding packages/dependencies, or changing DB/AI/config architecture. |
| [.ai/memory/agent-memory.md](.ai/memory/agent-memory.md) | Investigating past architectural decisions/gotchas, or logging a completed feature/refactor. |
| [.ai/rules/test-rules.md](.ai/rules/test-rules.md) | Adding, modifying, or reviewing tests. |
| [.ai/rules/doc-comments.md](.ai/rules/doc-comments.md) | Writing public APIs, controllers, DTOs, Javadoc, or OpenAPI annotations. |

### Memory Maintenance
- After completing a **meaningful feature, bugfix, or architectural change** under `story-gen-api/`, append a concise 3–4 bullet entry to **Session Change Log** in [.ai/memory/agent-memory.md](.ai/memory/agent-memory.md) (and update [.ai/project-context.md](.ai/project-context.md) only if layout/stack/components changed). Skip this for questions or trivial edits.

## 2. Repository Snapshot & Key Paths

- **Root**: `story-gen-ai/`
- **Backend Service**: `story-gen-api/` (Spring Boot `4.2.0`, Java `25`, Maven Wrapper, Spring AI `2.1.0`)
- **Base Package**: `io.github.yubrajsahoo.story.storygenapi`
- **Key Files** (go straight here without searching):
  - Build: `story-gen-api/pom.xml`
  - Entrypoint: `story-gen-api/src/main/java/io/github/yubrajsahoo/story/storygenapi/StoryGenApiApplication.java`
  - Config: `story-gen-api/src/main/resources/application{,-dev,-prod}.properties`
  - Test Annotations & Helper: `story-gen-api/src/test/java/.../annotation/{UnitTest,IntegrationTest}.java`, `converter/JsonConverter.java`
  - Tests & Test Config: `story-gen-api/src/test/java/.../{unit,integration}/`, `story-gen-api/src/test/resources/{unit,integration}-test.properties`

### Common Commands (run inside `story-gen-api/`)
- **Windows**: `.\mvnw.cmd test` | `.\mvnw.cmd compile` | `.\mvnw.cmd spring-boot:run`
- **macOS / Linux**: `./mvnw test` | `./mvnw compile` | `./mvnw spring-boot:run`

## 3. Non-Negotiable Rules

1. **Architecture**: Layered/feature-based Spring Boot (`Controller -> Service -> Repository`). Controllers handle HTTP/validation only; business logic belongs in services.
2. **DTOs & Entities**: Use Java `record` types for request/response DTOs. Never expose JPA `@Entity` or MongoDB `@Document` classes directly in controller signatures.
3. **Dependency Injection**: Constructor injection only (`private final` fields). Avoid field `@Autowired` in production code.
4. **Validation & Errors**: Validate request DTOs with `@Valid` and handle errors centrally via `@RestControllerAdvice` (`ProblemDetail` or dedicated error DTO).
5. **Secrets & Config**: Never hardcode API keys, credentials, or URLs. Bind configuration via environment variables or `@ConfigurationProperties` records.
6. **Tests & Docs**: Behavioral changes require tests ([.ai/rules/test-rules.md](.ai/rules/test-rules.md)) and docs ([.ai/rules/doc-comments.md](.ai/rules/doc-comments.md)). `@UnitTest` runs offline without calling live OpenAI APIs; live external calls belong strictly in `@IntegrationTest` (`-Pintegration-tests`).
7. **Verification**: Whenever Java/config/test files under `story-gen-api/` are modified, run `.\mvnw.cmd test` (or `./mvnw test`) and confirm it passes before finishing.
