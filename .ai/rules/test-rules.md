# Test Rules (`story-gen-ai`)

Follow these rules whenever writing, updating, or reviewing tests in `story-gen-api/`.

## 1. Test Types, Annotations & Package Layout

All tests use custom meta-annotations under `io.github.yubrajsahoo.story.storygenapi.annotation` built on `@SpringBootTest`:

| Test Type | Annotation | Package Location | Properties File | JUnit Tag |
| --- | --- | --- | --- | --- |
| **Unit Test** | `@UnitTest` | `src/test/java/.../storygenapi/unit/` | `classpath:unit-test.properties` | `unit` |
| **Integration Test** | `@IntegrationTest` | `src/test/java/.../storygenapi/integration/` | `classpath:integration-test.properties` | `integration` |

### `@UnitTest` Rules
1. Annotate every unit test class with `@UnitTest` (which applies `@SpringBootTest`, `@Tag("unit")`, and `@TestPropertySource(locations = "classpath:unit-test.properties")`).
2. Place all unit test classes inside the `/unit` package (`io.github.yubrajsahoo.story.storygenapi.unit` or feature subpackages under `unit/`).
3. **Never hit external services** (OpenAI APIs, third-party HTTP endpoints, external brokers/databases).
4. **Mock external services only using `@MockitoBean`** (for example, Spring AI `ChatClient` / `ChatModel` or dedicated external client wrappers).
5. **Never mock our own services**: Keep internal `@Service` beans, mappers, prompt builders, and domain logic real inside the Spring Boot test context.
6. Test happy paths, boundary/validation cases, and failure paths (such as AI timeouts, blank responses, malformed output, and upstream errors) thoroughly in `@UnitTest`.

### `@IntegrationTest` Rules
1. Annotate every integration test class with `@IntegrationTest` (which applies `@SpringBootTest`, `@Tag("integration")`, and `@TestPropertySource(locations = "classpath:integration-test.properties")`).
2. Place all integration test classes inside the `/integration` package (`io.github.yubrajsahoo.story.storygenapi.integration` or feature subpackages under `integration/`).
3. **Hit actual external services**: Integration tests exercise the real end-to-end Spring wiring and live external dependencies configured in `integration-test.properties` (such as `OPENROUTER_API_KEY`). Do not mock external services or internal services in `@IntegrationTest`.
4. **One integration test per public method hitting an external service**: It is sufficient to write **one integration test for one public method** if it is hitting an external service. Do not multiply slow/paid external-service integration tests for edge cases—cover variations and error paths in `@UnitTest` with `@MockitoBean`.

## 2. Test Properties & Isolation

- **Unit test properties** (`src/test/resources/unit-test.properties`):
  - Uses dummy/offline credentials (e.g., `spring.ai.openai.api-key=unit-test-dummy-key`).
  - Must run completely offline with zero external network calls or paid API usage.
- **Integration test properties** (`src/test/resources/integration-test.properties`):
  - Binds real external credentials via environment variables (e.g., `spring.ai.openai.api-key=${OPENROUTER_API_KEY}`).
  - Never hardcode real API keys or secrets in any `.properties` file.

## 3. Test Data & `JsonConverter`

To convert JSON test strings into Java objects cleanly:

- **Converter**: Use [`JsonConverter`](../../story-gen-api/src/test/java/io/github/yubrajsahoo/story/storygenapi/converter/JsonConverter.java) (`io.github.yubrajsahoo.story.storygenapi.converter.JsonConverter`), backed by Jackson 3 (`tools.jackson.databind.json.JsonMapper`).
- **Usage**: Call `JsonConverter.toObject(jsonString, MyDto.class)` to deserialize JSON strings into objects and `JsonConverter.toJson(object)` to serialize objects into JSON strings.

## 4. Naming, Structure & Assertions

- **Class naming**:
  - Unit tests (under `unit/`): `<ClassUnderTest>Tests.java` or `<ClassUnderTest>Test.java` (e.g., `StoryServiceTest.java`).
  - Integration tests (under `integration/`): `<ClassUnderTest>IntegrationTest.java` (e.g., `StoryServiceIntegrationTest.java`).
- **Method naming**: Use descriptive `@DisplayName` or clear `should_<expectedBehavior>_when_<condition>` names.
- **Structure**: Follow **Arrange – Act – Assert** (Given – When – Then) separated by blank lines.
- **Assertions**: Prefer AssertJ (`assertThat(...)`, `assertThatThrownBy(...)`) and MockMvc matchers over raw JUnit assertions.
- **Determinism**: Tests must be independent, order-agnostic, and free of `Thread.sleep(...)` or shared mutable static state.

## 5. Running Tests & Quality Gates

Configured in `story-gen-api/pom.xml`:
- **Default unit tests** (`@Tag("integration")` is excluded by Surefire and Pitest):
  - Windows: `.\mvnw.cmd test`
  - macOS / Linux: `./mvnw test`
- **Full verification with JaCoCo (80% line coverage) & Pitest (80% mutation coverage)**:
  - Windows: `.\mvnw.cmd verify`
  - macOS / Linux: `./mvnw verify`
- **Integration tests** (requires required environment variables such as `OPENROUTER_API_KEY`):
  - Windows: `.\mvnw.cmd test -Pintegration-tests`
  - macOS / Linux: `./mvnw test -Pintegration-tests`
