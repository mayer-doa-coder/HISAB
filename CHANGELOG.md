# Changelog

## Unreleased

- Illustrated the khata cover on setup and Home. The preview now explains how much remains to pay and whose baki will increase on confirmation in both languages.
- Added sample checkout in Bangla and English. Confirm a cash and baki sale to update the dashboard, sales history, customer balances, stock, today's report and the Ask Hisab example. Cancel, try a failed save or reset the shop to explore the flow.
- Moved the fictional shop into **HISAB Preview** with a separate app ID, bilingual sample labels and a reset button. Debug and release stop at setup.
- Added clean Android builds, lint, JVM tests, APK identity checks and Bangla and English translation checks in continuous integration, with an optional Android 8.0 emulator run.
- HISAB remembers the selected language across restarts. You can switch inside the sample shop under More → Settings.
- Setup now starts in Bangla and offers an English switch. Both builds include Noto Sans Bengali and Merriweather with their licenses.
- Added the shared Material 3 theme, the setup screen and navigation between Home, Sales, Baki, Stock and More.
- Added a Gradle Android project with a Kotlin and Compose launcher, Bangla and English app labels, and separate debug and release application IDs.
- Documented the project layout, development tools and first preview scenarios.
