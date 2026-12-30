# HISAB handoff

**Last update** 31 December 2026 · **P03 in progress** · **Next task** 03.02 · **Latest demonstration** Sample checkout using the shared Kotlin rules on Android 8.0

## Current status

All 144 planning decisions are recorded. Eighteen of 139 roadmap tasks are complete. The Android preview works offline with fictional data in Bangla and English. The preview simulates setup, sales, baki, stock, reports, Hisab AI and sync. Debug and release stop at the setup screen.

| Stage | Complete | Open |
|---|---|---|
| P01 | 01.01–01.04, 01.06–01.07 | 01.05 intentionally deferred pending university review and operational checks |
| P02 | 02.01–02.11 | None. [Owner review 1 closed](evidence/02.11/README.md#owner-approval-on-31-december-2026) on 31 December. |
| P03 | 03.01 | Continue with 03.02. |

**Next action** — Start [03.02](../HISAB_Build_Roadmap.md#p03--data-contracts-and-access). Define record, operation and line IDs, shop and actor references, revisions and links. Use shared examples to distinguish a retry, a conflicting edit and a separate operation with identical totals. Keep 01.05 deferred and recruitment closed.

## Money, quantities and shop dates (03.01)

Kotlin and TypeScript passed [84 shared examples](evidence/03.01.md) for exact conversions, precision, rounding, overflow, warnings and business dates. PostgreSQL migration 003 stores each shop’s local start and subsequent changes. Android uses the same rules in memory. Connect the settings to enrolled shops in 03.04 and encrypted Room in 03.08–03.09. Confirmation and offline atomic writes follow in 04.01.

Local checks passed with 19 Kotlin tests, 102 server tests, eight PostgreSQL integration cases and four Android 8.0 checkout tests. Ktlint, Biome and TypeScript passed. Preview lint reported zero errors and five existing warnings. The original A15 review below covers the P02 APK.

## Continuous integration (02.08)

Added [Server checks](../.github/workflows/server.yml) on 29 December 2026. A clean local copy passed the locked install, Biome, strict TypeScript and all 16 configuration and domain tests. Seven integration cases passed on both PostgreSQL 16.16 and 18.7. The disposable cluster uses loopback TCP only.

**02.08 completed** — [Android checks](https://github.com/mayer-doa-coder/HISAB/actions/runs/52398759013) and [Server checks](https://github.com/mayer-doa-coder/HISAB/actions/runs/52398759012) passed on `main` at `dfe892c`. GitHub ran the missing-key tests for both languages and the PostgreSQL integration suite. The optional emulator steps were skipped. See [verification details](evidence/02.08.md).

## Run the server

Use `npm.cmd --prefix server run dev` for a disposable local database. A successful request to `http://127.0.0.1:3100/_ready` returns HTTP 204. See [setup](../server/README.md) and [02.04 test results](evidence/02.04.md). All nine business route prefixes are reserved. The Android preview runs independently.

## Research follow-up

- **01.04** — [Study wording approved](evidence/01.04.md) on 28 December. Recheck B5 after 12.08. The study still needs 01.05, the real features and their test server.
- **01.05** — [Drafts and fictional checks](evidence/01.05.md) only. When resumed, obtain [KUET's determination](../research/ethics/KUET.md), required approvals, confirmed contacts and retention terms. Review translations, verify private storage and obtain consent before participation. Recheck refusal handling when enrollment exists. Schedule deletion privately at v1.0.0.
- **01.06** — [Fictional access and split checks](evidence/01.06.md) passed. The [dataset plan](../research/Dataset_Plan.md) proposes R1 for custody. Source verification at 10.12 and independent collection and freeze at 11.03–11.04 remain ahead.
- **01.07** — [Coverage verified](evidence/01.07.md) for all 23 features, 187 scenarios, 144 approvals and five research questions. Use the [verification map](Verification_Map.md) for current test status. No formal research results yet.

## Run and review the preview

Use [JDK 21 and the Android SDK](../android/README.md#tools) from the repository root. With one authorized device connected, run:

```powershell
.\android\gradlew.bat -p android :app:assemblePreview
adb install -r android/app/build/outputs/apk/preview/app-preview.apk
```

Open **হিসাব প্রিভিউ / HISAB Preview**. Start sample setup and retry the simulated interruption. Follow the [sample sale](../android/README.md#try-the-sample-sale). **More → Reset sample shop** clears the fictional records and keeps the selected language.

- **02.11** — The owner approved the current design and payment wording on 31 December. Both may change later. The [revised A15 preview](evidence/02.11/README.md#galaxy-a15-recheck-on-29-december) at `dfe892c` passed five focused tests and two English-start repeats. The bilingual walkthrough confirmed ৳60 cash, ৳40 owed by Rahim · North, ৳100 in Reports and Hisab AI, and reset to Bangla Home.
- **PV11** — [Live TalkBack](evidence/02.10/TalkBack.md#revised-preview-on-31-december-2026) reached the revised payment, review and Hisab AI labels. The owner confirmed clear Bangla payment speech including ৳৪০ with Google Bangla. The original voice had skipped Bangla. Phone settings were restored and the temporary helper removed.
- **Verification** — PV01–PV13 have local evidence, with PV11’s voice requirement recorded above. Formal research evaluation and signed release checks are pending. [Verification index](evidence/README.md) · [Detailed implementation history](evidence/P01_P02_History.md)

## Repository organization

31 December 2026 · Updated the [repository guide](../README.md), [architecture](Architecture.md) and [server guide](../server/README.md) so the 03.01 code, shared fixtures, migration and results are easy to find. The [changelog](../CHANGELOG.md) records 03.01 and the P02 phone review. Local documentation links, Git exclusions and verification coverage passed. The working tree is ready for review and commit before 03.02.

29 December 2026 · Updated the [repository guide](../README.md) and [task index](evidence/README.md), filed the 01.04 review with its evidence and grouped blank [study sheets](../research/usability/templates/) alongside the study protocol. [Git checks](../scripts/README.md#files-and-privacy) now cover working copies and all seven public CSV headers. Keep completed records outside the repository.

A clean copy of the Git-visible files passed the coverage and exclusion checks. Both fictional filled-template tests were rejected as expected. The archived specification matches `f438ff1` byte for byte.
