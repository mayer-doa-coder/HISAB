# HISAB · হিসাব

HISAB is an Android research project for shops that need to record sales, stock and customer credit (baki) in Bangla and English, including when offline.

**Current build** — [HISAB Preview](android/README.md#run-the-preview) opens a resettable fictional shop. [Try a sample sale](android/README.md#try-the-sample-sale) with cash and baki, then compare customer balances, stock, today's report and the Hisab AI example. Setup, sales and sync are simulated. Debug and release stop at setup. See [project progress](docs/PROGRESS.md) for the next task and current limitations.

## Start here

- **Resume work** with [current status and next steps](docs/PROGRESS.md). Find the task ID in the [build roadmap](HISAB_Build_Roadmap.md) and its results in the [evidence index](docs/evidence/README.md).
- **Run the project** using the [Android preview](android/README.md#run-the-preview) or the [local server](server/README.md#start-locally). They run independently. The server currently supports database setup and a readiness check. Business routes are reserved.
- **Check a requirement** in the [feature and test map](docs/Verification_Map.md). Follow its links to the [approved decisions](HISAB_Complete_Project_Research.md#21-decision-register-and-required-artifacts) and exact test scenarios.
- **Review the research** using the [SoftwareX plan](research/SoftwareX_Plan.md), [evaluation methods](research/Evaluation_Plan.md) and [dataset plan](research/Dataset_Plan.md). Recruitment is on hold.

## Repository guide

| Directory | Where to start |
|---|---|
| [android/app](android/app/) | Android screens, localized resources, fictional preview and device tests |
| [android/domain](android/domain/) | Kotlin business rules and unit tests |
| [server](server/README.md) | Local Fastify service, TypeScript rules and backend tests |
| [server/migrations](server/migrations/) | Numbered PostgreSQL migrations |
| [research](research/README.md) | Study plans, ethics drafts and blank templates |
| [research/fixtures](research/README.md#shared-development-fixtures) | Synthetic inputs for Kotlin and TypeScript tests |
| [docs](docs/README.md) | Handoff, architecture, device plan, verification map and licenses |
| [docs/evidence](docs/evidence/README.md) | Verification history, walkthrough results and screenshots |
| [scripts](scripts/README.md) | Local verification commands |
| [.github/workflows](.github/workflows/README.md) | Android and server automation for GitHub Actions |
| [.agents](.agents/skills/) and [.claude](.claude/commands/) | Local review tools for Codex and Claude Code |

See [Contributing](CONTRIBUTING.md) for development and privacy checks. [AGENTS.md](AGENTS.md) holds the shared instructions. [CLAUDE.md](CLAUDE.md) imports them and the handoff.

Original code uses the [MIT license](LICENSE). The [license inventory](docs/Identity_and_Licenses.md) explains separate terms for research data, fonts and dependencies. See the [changelog](CHANGELOG.md) for unreleased changes.
