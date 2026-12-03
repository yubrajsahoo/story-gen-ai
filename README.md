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

> **Status**: Undecided — technologies (frontend, backend, database, AI gateway/SDK, and testing tools) will be selected and documented here incrementally as each part of the project is implemented.

---

## Repository Structure

```text
story-gen-ai/
├── AGENTS.md                 # AI workflow, agent roles, context, memory & reporting rules
├── README.md                 # Project details, architecture, and setup guide (this file)
├── .gitignore                # Ignores local agent memories/reports, secrets, and build artifacts
└── .ai/
    ├── project-context.md    # Living context index updated with every implementation
    ├── agents/               # Role guides: planner.md, implimentor.md, tester.md, reviewer.md
    ├── memories/             # Local gitignored agent memories
    └── reports/              # Local gitignored per-task agent reports
```

---

## Getting Started

Setup, environment variables, and run/test commands will be added here as the first implementation modules are created.
