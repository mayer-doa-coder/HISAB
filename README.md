# HISAB · হিসাব

HISAB is an Android research project for shops that need to record sales, stock and customer credit (baki) in Bangla and English, including when offline.

**Current build** — [HISAB Preview](android/README.md#run-the-preview) opens a resettable fictional shop. [Try a sample sale](android/README.md#try-the-sample-sale) with cash and baki, then compare customer balances, stock, today's report and the Ask Hisab example. Setup, sales and sync are simulated. Debug and release stop at setup. See [project progress](docs/PROGRESS.md) for the next task and current limitations.

## Start from a checkout

1. Build and try the fictional shop using the [Android instructions](android/README.md).
2. Find the current task in the [handoff](docs/PROGRESS.md) and its place in the [roadmap](HISAB_Build_Roadmap.md).
3. Look up approved decisions in the [specification](HISAB_Complete_Project_Research.md#21-decision-register-and-required-artifacts) and development conventions in the [contribution guide](CONTRIBUTING.md).

| Directory | Where to start |
|---|---|
| [android/app](android/app/) | Android screens, localized resources, fictional preview and device tests |
| [android/domain](android/domain/) | Kotlin business rules and unit tests |
| [server](server/README.md) | TypeScript business rules and tests for the planned API |
| [research](research/README.md) | SoftwareX plan and shared synthetic fixtures |
| [docs](docs/README.md) | Architecture, handoff, device plan and licenses |
| [docs/evidence](docs/evidence/README.md) | Verification history, walkthrough results and screenshots |
| [scripts](scripts/README.md) | Local verification commands |
| [.github](.github/workflows/README.md) | Android builds, tests, lint and translation checks |

Original code uses the [MIT license](LICENSE). The [license inventory](docs/Identity_and_Licenses.md) explains separate terms for research data, fonts and dependencies. See the [changelog](CHANGELOG.md) for unreleased changes.
