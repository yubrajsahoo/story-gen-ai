# Project Context (`story-gen-ai`)

> Keep this file up to date whenever modules, packages, endpoints, data models, or configuration properties change so AI agents do not need to read the entire codebase each session.

## 1. Overview
`story-gen-ai` is an AI-powered story generation platform. Currently, the repository houses the backend service in `story-gen-api/`.

## 2. Tech Stack (Verified from `story-gen-api/pom.xml`)

| Layer | Technology / Dependency | Version |
| --- | --- | --- |
| Language | Java | `25` |
| Framework | Spring Boot (`spring-boot-starter-parent`) | `4.2.0` |
| Build Tool | Apache Maven (Maven Wrapper `mvnw` / `mvnw.cmd`) | — |
| Web / REST | `spring-boot-starter-webmvc`, `spring-boot-starter-validation` | Managed by Boot |
| API Docs | `springdoc-openapi-starter-webmvc-ui` | `3.2.1` |
| AI Integration | `spring-ai-starter-model-openai` (`spring-ai-bom`) | `2.1.0` |
| Persistence | Deferred (DB dependencies temporarily removed while setting up AI config first) | — |
| Observability | `spring-boot-starter-actuator` | Managed by Boot |
| Boilerplate / DX | `lombok` (optional, annotation processor configured), `spring-boot-devtools` (runtime) | Managed by Boot |
| Coverage & Mutation Testing | `jacoco-maven-plugin` (`0.8.16`, 80% line min), `pitest-maven` (`1.30.2`, 80% mutation min) | Configured in `pom.xml` |

## 3. Repository & Package Layout

```text
story-gen-ai/
├── AGENTS.md                        # AI entrypoint & core rules
├── README.md
└── .ai/
    ├── project-context.md           # Architecture, stack, & project context (this file)
    ├── memory/
    │   └── agent-memory.md          # AI agent change history, decisions, & gotchas
    └── rules/
        ├── test-rules.md            # Testing strategy & conventions
        └── doc-comments.md          # Javadoc, OpenAPI, & comment standards
└── story-gen-api/
    ├── pom.xml
    ├── mvnw / mvnw.cmd
    └── src/
        ├── main/
        │   ├── java/io/github/yubrajsahoo/story/storygenapi/
        │   │   └── StoryGenApiApplication.java
        │   └── resources/
        │       ├── application.properties
        │       ├── application-dev.properties
        │       └── application-prod.properties
        └── test/
            ├── java/io/github/yubrajsahoo/story/storygenapi/
            │   ├── annotation/
            │   │   ├── UnitTest.java
            │   │   └── IntegrationTest.java
            │   ├── converter/
            │   │   └── JsonConverter.java
            │   ├── unit/
            │   │   ├── StoryGenApiApplicationTests.java
            │   │   └── converter/
            │   │       └── JsonConverterTest.java
            │   └── integration/
            └── resources/
                ├── unit-test.properties
                └── integration-test.properties
```

### Target Package Organization
Organize new production code under `io.github.yubrajsahoo.story.storygenapi` using **feature-first packages** (or clear layer subpackages per feature) so related components stay cohesive:

```text
io.github.yubrajsahoo.story.storygenapi/
├── common/                 # Shared config, global @RestControllerAdvice, ProblemDetail/ApiError, utilities
│   ├── config/
│   └── exception/
└── <feature>/              # e.g., story, prompt, user
    ├── controller/         # @RestController (HTTP mapping, @Valid, OpenAPI annotations)
    ├── service/            # Business logic, orchestration, transactions, AI calls
    ├── repository/         # Spring Data JPA / MongoDB repositories
    ├── model/              # JPA @Entity and/or MongoDB @Document classes
    ├── dto/                # Java record Request/Response DTOs
    └── mapper/             # Pure mapping helpers (if non-trivial)
```

## 4. Architectural Conventions

1. **Layered Boundaries (`Controller -> Service -> Repository`)**:
   - **Controllers**: Parse/validate HTTP requests (`@Valid`), delegate to a service, return `ResponseEntity<ResponseDto>` or DTO records. Zero business logic or direct repository calls.
   - **Services**: Own business rules, transaction boundaries (`@Transactional`), Spring AI prompt orchestration, and domain exceptions.
   - **Repositories**: Spring Data interfaces (`JpaRepository`, `MongoRepository`). Keep custom queries focused and typed.
2. **DTOs as Java `record`s**:
   - Use Java `record` for API request/response payloads and immutable internal projections.
   - Apply Jakarta Validation annotations (`@NotBlank`, `@Size`, `@Min`, etc.) directly on request record components.
   - Never return or accept JPA `@Entity` or Mongo `@Document` objects in controller methods.
3. **Spring AI Integration**:
   - Prefer Spring AI's `ChatClient` (built via `ChatClient.Builder`) injected into dedicated AI/story service classes.
   - Keep system/user prompt templates decoupled from HTTP controllers.
   - Configure model parameters and API keys strictly via `spring.ai.openai.*` properties / environment variables (`OPENROUTER_API_KEY`, `OPENROUTER_MODEL`).
4. **Dual Persistence Awareness (JPA + MongoDB)**:
   - Both JPA (`postgresql` / `h2`) and MongoDB starters are present in `pom.xml`.
   - Keep relational entities and MongoDB documents in clearly separated classes/packages with explicit repositories; never mix `@Entity` and `@Document` on the same type.
5. **Testing Architecture (`@UnitTest` vs `@IntegrationTest`)**:
   - `@UnitTest` (`unit/` package, `unit-test.properties`): uses `@SpringBootTest`, mocks external services/clients with `@MockitoBean`, never mocks internal services, never hits external services.
   - `@IntegrationTest` (`integration/` package, `integration-test.properties`): uses `@SpringBootTest`, hits actual external services, excluded from default builds, run via `-Pintegration-tests` (one integration test per public method hitting an external service is sufficient).
6. **Exception Handling**:
   - Throw meaningful domain exceptions from services and map them in a single `@RestControllerAdvice` class (prefer RFC 7807 `ProblemDetail`).
7. **Lombok Usage**:
   - Prefer Java `record`s over `@Data`/`@Value` for DTOs. If using Lombok on JPA `@Entity` classes, avoid `@Data`; use `@Getter`, `@Setter`, and explicit `@NoArgsConstructor` instead.

## 5. Configuration & Environments

- Main config file: `story-gen-api/src/main/resources/application.properties` (`server.port=${PORT:8080}`, `spring.application.name=story-gen-api`, `spring.profiles.active=${SPRING_PROFILES_ACTIVE:dev}`, OpenRouter `base-url=https://openrouter.ai/api/v1`, `api-key=${OPENROUTER_API_KEY}`, `HTTP-Referer`/`X-Title` headers).
- Environment profiles: `application-dev.properties` (`OPENROUTER_MODEL:openrouter/free`, `OPENROUTER_TEMPERATURE:0.7`) and `application-prod.properties` (`OPENROUTER_MODEL`, `OPENROUTER_TEMPERATURE:0.7`).
- Test configs: `story-gen-api/src/test/resources/unit-test.properties` and `story-gen-api/src/test/resources/integration-test.properties`.
- Never commit real secrets, API keys, or production connection strings.

## 6. Module Inventory

### Build Snapshot (`story-gen-api/pom.xml`)
- **Java**: `25` | **Spring Boot**: `4.2.0` | **Spring AI**: `2.1.0`
- **Plugins**: `spring-boot-maven-plugin`, `maven-compiler-plugin`, `maven-surefire-plugin` (excludes `integration` group by default), `jacoco-maven-plugin` (`0.8.16`), `pitest-maven` (`1.30.2`), plus `integration-tests` profile.

### Component & File Inventory

| Area | File | Details |
| --- | --- | --- |
| Entrypoint | [StoryGenApiApplication.java](../story-gen-api/src/main/java/io/github/yubrajsahoo/story/storygenapi/StoryGenApiApplication.java) | Main app (`io.github.yubrajsahoo.story.storygenapi`) |
| AI Client | [AiClient.java](../story-gen-api/src/main/java/io/github/yubrajsahoo/story/storygenapi/client/AiClient.java) | External AI service wrapper injecting `ChatClient` via `@RequiredArgsConstructor` |
| Configuration | [ChatClientConfig.java](../story-gen-api/src/main/java/io/github/yubrajsahoo/story/storygenapi/config/ChatClientConfig.java) | Spring AI `ChatClient` bean configuration in `config` package |
| Configuration / Resources | [application.properties](../story-gen-api/src/main/resources/application.properties), [application-dev.properties](../story-gen-api/src/main/resources/application-dev.properties), [application-prod.properties](../story-gen-api/src/main/resources/application-prod.properties) | Base config (`PORT`, `dev` default, OpenRouter endpoint/headers) & `dev`/`prod` OpenRouter model settings |
| Test Annotations | [UnitTest.java](../story-gen-api/src/test/java/io/github/yubrajsahoo/story/storygenapi/annotation/UnitTest.java), [IntegrationTest.java](../story-gen-api/src/test/java/io/github/yubrajsahoo/story/storygenapi/annotation/IntegrationTest.java) | `@SpringBootTest` meta-annotations (`@Tag("unit")` / `@Tag("integration")`) |
| Test Converters | [JsonConverter.java](../story-gen-api/src/test/java/io/github/yubrajsahoo/story/storygenapi/converter/JsonConverter.java) | Jackson 3 JSON converter (`toObject`, `toJson`) |
| Test Resources | [unit-test.properties](../story-gen-api/src/test/resources/unit-test.properties), [integration-test.properties](../story-gen-api/src/test/resources/integration-test.properties) | Offline dummy-key unit config & live env-backed OpenRouter integration config |
| Unit Tests | [StoryGenApiApplicationTests.java](../story-gen-api/src/test/java/io/github/yubrajsahoo/story/storygenapi/unit/StoryGenApiApplicationTests.java), [OpenRouterConfigTest.java](../story-gen-api/src/test/java/io/github/yubrajsahoo/story/storygenapi/unit/config/OpenRouterConfigTest.java), [ChatClientConfigTest.java](../story-gen-api/src/test/java/io/github/yubrajsahoo/story/storygenapi/unit/config/ChatClientConfigTest.java), [AiClientTest.java](../story-gen-api/src/test/java/io/github/yubrajsahoo/story/storygenapi/unit/client/AiClientTest.java) | `@UnitTest` context smoke test, config tests, and mocked `StoryAiClient` tests |
| Integration Tests | [AiClientIntegrationTest.java](../story-gen-api/src/test/java/io/github/yubrajsahoo/story/storygenapi/integration/client/AiClientIntegrationTest.java) | `@IntegrationTest` exercising live AI service calls via `StoryAiClient` (`-Pintegration-tests`) |
