# HISAB handoff

**Last update** 29 December 2026 · **Next verification** 02.08 hosted checks · **Latest demonstration** Owner review 1 on the Galaxy A15

## Current status

All 144 planning decisions are recorded. Sixteen of 139 roadmap tasks are complete. The Android preview works offline with fictional data in Bangla and English. The preview simulates setup, sales, baki, stock, reports, Hisab AI and sync. Debug and release stop at the setup screen.

| Stage | Complete | Open |
|---|---|---|
| P01 | 01.01–01.04, 01.06–01.07 | 01.05 intentionally deferred pending university review and operational checks |
| P02 | 02.01–02.07 and 02.09–02.11 | 02.08 automation implemented locally. Verify both workflows on the intended GitHub revision. Revised A15 feedback and TalkBack follow-up remain open. |

**Next action** — After publication of the intended revision, verify both [workflows](../.github/workflows/README.md) against that commit and record the run links in [02.08 evidence](evidence/02.08.md). Keep P02 open for those results and the revised phone follow-up below. Keep 01.05 intentionally deferred and recruitment closed.

## Continuous integration (02.08)

Added [Server checks](../.github/workflows/server.yml) on 29 December 2026. A clean local copy passed the locked install, Biome, strict TypeScript and all 16 configuration and domain tests. Seven integration cases passed on both PostgreSQL 16.16 and 18.7. The disposable cluster uses loopback TCP only.

The [Android workflow](../.github/workflows/android.yml) is unchanged. The local clean build, 15 domain tests, APK isolation and PV04 passed. Each variant had five lint warnings and zero errors. The earlier [hosted Android run](https://github.com/mayer-doa-coder/HISAB/actions/runs/51763322592) passed on `f438ff1`. The working changes have no hosted results yet. See [checks and remaining steps](evidence/02.08.md).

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

- **Owner review** — The owner completed all six steps on the earlier Galaxy A15 build. Feedback led to the illustrated khata design, clearer payment wording and an explicit explanation of who will owe the remaining amount. The revised build passed offline emulator checks in both languages and at 200% text. It awaits installation and owner review on the A15. [Walkthrough and screenshots](evidence/02.11/README.md)
- **Accessibility** — One-handed comfort and reading order were checked on the earlier A15 build. Google’s Bangla voice read the Bangla labels clearly during the retest. TalkBack on the revised text awaits a phone run. [TalkBack results](evidence/02.10/TalkBack.md)
- **Verification** — PV01–PV13 have local evidence, with PV11’s voice requirement recorded above. Hosted CI for the working revision, formal research evaluation and signed release checks are pending. [Verification index](evidence/README.md) · [Detailed implementation history](evidence/P01_P02_History.md)

## Repository organization

29 December 2026 · Updated the [repository guide](../README.md) and [task index](evidence/README.md), filed the 01.04 review with its evidence and grouped blank [study sheets](../research/usability/templates/) alongside the study protocol. [Git checks](../scripts/README.md#files-and-privacy) now cover working copies and all seven public CSV headers. Keep completed records outside the repository.

A clean copy of the Git-visible files passed the coverage and exclusion checks. Both fictional filled-template tests were rejected as expected. The archived specification matches `f438ff1` byte for byte.
