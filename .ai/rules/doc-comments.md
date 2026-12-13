# Documentation & Comment Rules (`story-gen-ai`)

Follow these rules whenever writing Javadoc, OpenAPI annotations, or inline comments in `story-gen-api/`.

## 1. Javadoc Rules

### Where Javadoc Is Required
- **Public classes, interfaces, enums, and records** in `controller`, `service`, `dto`, `exception`, and `common` packages.
- **Public methods** on service interfaces/classes, controllers, and non-trivial shared utilities.
- **Custom exceptions** (state what condition triggers the exception and how it maps to an HTTP status).
- **Configuration property records** (`@ConfigurationProperties`) explaining what each setting controls and expected format/units.

### Where to Skip Javadoc
- Private methods that are short and self-explanatory.
- Standard `@Override` methods, unless the implementation adds important behavioral constraints or side effects.
- Boilerplate getters/setters or Lombok-generated methods.
- Test classes and test methods (prefer clear method names and `@DisplayName` instead).

### Javadoc Style
- Start with a **concise one-sentence summary** in active third-person present tense (e.g., *"Generates a structured story from the supplied prompt parameters."*).
- Always include `@author Yubraj Sahoo` in the Javadoc of top-level public classes, interfaces, enums, and records.
- Document `@param`, `@return`, and `@throws` only when they add real clarity beyond the type/name (avoid noisy restatements like `@param id the id`).
- For Java `record` DTOs, document the record's purpose and use `@param` tags on the record header for non-obvious fields (units, constraints, defaults).

Example:
```java
/**
 * Request payload for generating a new AI story.
 *
 * @author Yubraj Sahoo
 * @param prompt core premise or theme provided by the user
 * @param genre target literary genre (for example, fantasy or sci-fi)
 * @param maxWords upper word-count guideline applied to the generated story
 */
public record GenerateStoryRequest(
        @NotBlank String prompt,
        @NotBlank String genre,
        @Min(50) @Max(5000) Integer maxWords
) {}
```

## 2. REST API & SpringDoc OpenAPI Annotations

Because `springdoc-openapi-starter-webmvc-ui` (`3.2.1`) is included in `pom.xml`, REST endpoints and DTOs must carry clean OpenAPI metadata so Swagger UI stays accurate without separate manual specs:

- **Controllers**: Annotate with `@Tag(name = "...", description = "...")`.
- **Endpoint Methods**: Annotate with `@Operation(summary = "...", description = "...")` and `@ApiResponses` covering success and key error codes (`400`, `404`, `502`/`503` when AI upstream fails).
- **DTO Records / Fields**: Use `@Schema(description = "...", example = "...")` on public API request/response record components where examples or constraints help API consumers.
- Keep OpenAPI descriptions concise—do not duplicate the full `@Operation` description verbatim in method Javadoc if they say the exact same thing; let Javadoc explain internal/service behavior if needed and OpenAPI annotations document the HTTP contract.

## 3. Inline Comment Rules

1. **Explain *why*, never *what***:
   - Good: `// Cap temperature at 0.8 to keep multi-chapter character names consistent`
   - Bad: `// Set temperature to 0.8`
2. **Document non-obvious invariants & workarounds**:
   - AI prompt formatting constraints or token limits.
   - Transaction boundaries, idempotency guarantees, or concurrency assumptions.
   - Intentional dual-DB behavior (JPA vs. MongoDB).
3. **No commented-out dead code**: Delete unused code instead of commenting it out; Git preserves history.
4. **Actionable `TODO` / `FIXME` format**:
   - Format: `// TODO(scope): short actionable description and reason`
   - Do not leave vague `// TODO fix later` comments.

## 4. Keep Project Context & AI Memory Synced

- Keep [.ai/project-context.md](../project-context.md) synced by running `python .ai/tools/sync-project-context.py` whenever modules, endpoints, entities/documents, or configs change.
- Log notable changes, decisions, and gotchas in [.ai/memory/agent-memory.md](../memory/agent-memory.md).
- Update `README.md` only for user-facing setup, run instructions, or high-level project milestones.
