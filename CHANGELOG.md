# Changelog

## Unreleased

### Project and research

- Added a [task-by-task evidence index](docs/evidence/README.md), a [verification map](docs/Verification_Map.md) for F01–F23 and a coverage checker.
- Grouped blank study sheets under `research/usability/templates/`. Git checks now flag extra rows in the seven public study and ethics templates.
- Planned independent Hisab AI evaluation and chronological sales splits. Rehearsed access and split rules with fictional data.
- Prepared bilingual research consent and separate publication drafts, a KUET review checklist and blank private registers. Rehearsed withdrawal and deletion with fictional records.
- Drafted the research evaluation plan for RQ1–RQ5 and a bilingual usability study with fictional shop tasks, expected results, an observation codebook and a questionnaire.
- Documented the project layout, development tools and first preview scenarios.

### Server

- Added PostgreSQL storage for shop-local business-day start times and cutoff history. The default start is midnight.
- Added TypeScript rules for exact money and quantity calculations, product precision, rounding and shop calendars. Kotlin and TypeScript use the same test fixtures.
- Added a local Fastify service with isolated PostgreSQL profiles, versioned SQL migrations and reserved feature routes.
- Added a GitHub Actions workflow for server checks. It covers the locked install, formatting, lint, type checks, domain rules, database isolation, migration recovery and HTTP startup.

### Android

- Connected the fictional checkout to Kotlin rules for parsing poisha and calculating sale totals.
- Completed the revised Galaxy A15 walkthrough and verified TalkBack payment labels with Google Bangla speech.
- Illustrated the khata cover on setup and Home. The preview now explains how much remains to pay and whose baki will increase on confirmation in both languages.
- Added sample checkout in Bangla and English. Confirm a cash and baki sale to update the dashboard, sales history, customer balances, stock, today's report and the Hisab AI example. Cancel, try a failed save or reset the shop to explore the flow.
- Moved the fictional shop into **HISAB Preview** with a separate app ID, bilingual sample labels and a reset button. Debug and release stop at setup.
- Added clean Android builds, lint, JVM tests, APK identity checks and Bangla and English translation checks in continuous integration, with an optional Android 8.0 emulator run.
- HISAB remembers the selected language across restarts. You can switch inside the sample shop under More → Settings.
- Setup now starts in Bangla and offers an English switch. Both builds include Noto Sans Bengali and Merriweather with their licenses.
- Added the shared Material 3 theme, the setup screen and navigation between Home, Sales, Baki, Stock and More.
- Added a Gradle Android project with a Kotlin and Compose launcher, Bangla and English app labels, and separate debug and release application IDs.
