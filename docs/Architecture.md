# HISAB application boundaries

Task 02.03 · [Specification §4](../HISAB_Complete_Project_Research.md#4-architecture-and-implementation-stack) · D-A1

The app shows setup first. [Debug and release](../android/app/src/standard/kotlin/io/github/mayerdoacoder/hisab/ui/setup/RememberSetupState.kt) share a closed enrollment gate (D-C1). The separate [preview](../android/app/src/preview/java/io/github/mayerdoacoder/hisab/ui/setup/RememberSetupState.kt) simulates setup and opens the [fictional shop](../android/app/src/preview/java/io/github/mayerdoacoder/hisab/preview/SampleShop.kt). It uses the shared UI and low-stock rule. Reset replaces the preview session, including screen state and tab history. The AndroidX language preference lives outside the session.

## Where code belongs

| Area | Responsibility | Boundary |
|---|---|---|
| [Android UI](../android/app/src/main/java/io/github/mayerdoacoder/hisab/ui/HisabApp.kt) | Compose screens, localized labels and input feedback | MainActivity starts the UI. Screens render state and send actions. Keep SQL, network calls and stock calculations out of composables. |
| [Android domain](../android/domain/src/main/kotlin/io/github/mayerdoacoder/hisab/domain/LowStockAssessment.kt) | Pure Kotlin calculations and validation | The app depends on the JVM module `:domain`. Its production code takes plain values and has no dependency on Android, Compose, the app, a database or HTTP. |
| [Android data](../android/app/src/main/java/io/github/mayerdoacoder/hisab/data/README.md) | Local persistence, settings and synchronization | Reserved for real adapters. Read within the selected shop. Store confirmed changes and their outbox group together. Report local save and server sync separately. |
| [Server domain](../server/src/domain/low-stock.ts) | Pure TypeScript rules | Use the same terms and shared test cases as Kotlin. Keep Fastify and database clients outside this folder. |
| [Server modules](../server/src/modules/README.md) | Routes and persistence for each feature | [One local service](../server/README.md) verifies database identity and runs migrations before listening. Nine reserved namespaces expose no business operations. Future routes must authorize shop and operator, validate inputs and handle transactions. |

Use the same shape across layers when the fields mean the same thing. Convert values only where the representations differ. Keep the preview's sample data isolated from real enrollment, business storage and release builds.

## Worked example for the first preview

The [shared cases](../research/fixtures/low-stock.csv) exercise F03 and F13 under D-E1.2, D-E2.1 and D-E5 (§§5, 8.3 and 18.1). All quantities are integer thousandths of one product's base unit. Blank means absent. Kotlin uses nullable `Long` values and TypeScript uses nullable `bigint` values.

- Before the sample sale, 6,000 thousandths means six packets. With a minimum of five and no forecast, there is no alert. Selling one packet reaches the minimum and triggers the manual alert.
- Uncounted stock is distinct from confirmed zero. If stock is counted but both comparison values are absent, the assessment is unavailable.
- The manual comparison includes equality. The forecast comparison is strictly below demand before delivery. Supply that demand only when the forecast and lead time are usable. Both conditions can produce one alert with two reasons.

## Test scope

The [Kotlin JUnit tests](../android/domain/src/test/kotlin/io/github/mayerdoacoder/hisab/domain/LowStockTest.kt) and [Node tests](../server/test/low-stock.test.ts) each read the same synthetic cases. The CSV is a test resource only. The [local checks](../scripts/README.md) need no emulator, API process, mock service or database. Only initial tool and dependency downloads require connectivity.

This checks the comparison after unit normalization. Unit conversion, producing forecasts, persistence, permissions, UI feedback, and consistency across Home, Stock and Hisab AI after sync still need their own tests. These examples are outside the sealed research evaluation.
