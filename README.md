# story-gen-ai

An AI-powered interactive story generator website.

---

## Project Overview

`story-gen-ai` helps users create, read, continue, and organize AI-generated stories through an interactive web experience.

### Planned Core Capabilities
- **Interactive Story Generation**: Create stories from user prompts with configurable attributes such as genre, tone, length, characters, and setting.
- **Live Reading Experience**: Smooth story display (including streaming output where supported) and clean reading layout.
- **Story Continuation**: Extend existing stories with new scenes or chapters guided by user direction.
- **Story Library & Export**: Save, browse, filter, edit, delete, and export stories.
- **Configurable LLM Integration**: Connect to chosen LLM providers/gateways cleanly without hardcoding credentials.

---

## Technology Stack

- **Backend (`story-gen-api/`)**: Java 25 (compatible with `-Djava.version=21` on JDK 21), Spring Boot 4.2.0, Spring WebMVC, Spring Data JPA, SpringDoc OpenAPI, Lombok, `springboot4-dotenv`
- **Database**:
  - **Dev (`dev`, default)**: H2 file database (`jdbc:h2:file:./data/storygendb;AUTO_SERVER=TRUE`) + H2 TCP Server (`port 9092`)
  - **Prod (`prod`)**: PostgreSQL (`org.postgresql.Driver`)
- **Quality & Testing**: JUnit 5, `@MockitoBean` unit suite, unmocked integration suite, JaCoCo (>= 80% instruction coverage), Pitest (>= 80% mutation & coverage), SonarCloud (`sonar-maven-plugin`)
- **Frontend**: *Undecided — to be selected when frontend work begins.*

---

## Repository Structure

```text
story-gen-ai/
├── AGENTS.md                 # AI workflow, agent roles, context, memory & reporting rules
├── README.md                 # Project details, architecture, and setup guide (this file)
├── .env.example              # Environment variable template
├── .gitignore                # Ignores local agent memories/reports, .env*, H2 DB files, and build artifacts
├── story-gen-api/            # Spring Boot backend API
│   ├── pom.xml               # Maven config + Surefire, JaCoCo, Pitest, Sonar gates
│   └── src/
│       ├── main/             # Application code, H2ServerConfig, application*.yaml
│       └── test/             # unit/ (mocked via @MockitoBean) & integration/ (no mocks)
└── .ai/
    ├── project-context.md    # Living context index updated with every implementation
    ├── agents/               # Role guides: planner.md, implimentor.md, tester.md, reviewer.md
    ├── memories/             # Local gitignored agent memories
    └── reports/              # Local gitignored per-task agent reports
```

---

## Getting Started

### 1. Environment Variables
Copy `.env.example` to `.env` (in the repository root or `story-gen-api/`) and fill in your credentials:

```env
SPRING_PROFILES_ACTIVE=dev
DEV_DB_USERNAME=storygen
DEV_DB_PASSWORD=change_me_dev

# For prod profile:
DB_URL=jdbc:postgresql://localhost:5432/story_gen
DB_USERNAME=story_gen
DB_PASSWORD=change_me_prod

# Optional locally (used for SonarCloud analysis):
SONAR_TOKEN=
```

### 2. Running the Backend
From `story-gen-api/` (add `"-Djava.version=21"` if your machine runs JDK 21):

```powershell
# Dev profile (H2 + TCP Server on port 9092)
.\mvnw.cmd spring-boot:run "-Djava.version=21"

# Prod profile (PostgreSQL)
$env:SPRING_PROFILES_ACTIVE = "prod"
.\mvnw.cmd spring-boot:run "-Djava.version=21"
```

### 3. Connecting with DBeaver (`dev` H2)
While `story-gen-api` is running in `dev` mode (using your `DEV_DB_USERNAME` and `DEV_DB_PASSWORD`):
- **Option A — H2 Server (TCP)**:
  - JDBC URL: `jdbc:h2:tcp://localhost:9092/./data/storygendb`
- **Option B — H2 Embedded (`AUTO_SERVER=TRUE`)**:
  - JDBC URL: `jdbc:h2:file:<repo-path>/story-gen-api/data/storygendb;AUTO_SERVER=TRUE`
- **H2 Web Console**: `http://localhost:8080/h2-console`

> **Note**: H2 stores the initial `DEV_DB_USERNAME` and `DEV_DB_PASSWORD` inside `./data/storygendb.mv.db` when the file is first created. If you change dev credentials later, delete `./data/storygendb.mv.db` (or update the user inside H2).

### 4. Running Tests & Quality Gates
Builds run **unit tests only** (`integration` tests are excluded) and enforce **JaCoCo (>= 80%)**, **Pitest (>= 80%)**, and **Sonar**:

```powershell
# Full build + unit tests + JaCoCo (80%) + Pitest (80%) + Sonar
.\mvnw.cmd clean verify "-Djava.version=21"

# Local build without SONAR_TOKEN
.\mvnw.cmd clean verify "-Djava.version=21" "-Dsonar.skip=true"

# Run integration tests explicitly (no mocks)
.\mvnw.cmd test "-Dgroups=integration" "-Djava.version=21"
```
