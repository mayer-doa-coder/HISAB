# HISAB handoff

**Last update** 25 December 2026 · **Next task** 01.04 · **Latest demonstration** Owner review 1 on the Galaxy A15

## Current status

All 144 planning decisions are recorded. Twelve of 139 roadmap tasks are complete. The Android preview works offline with fictional data in Bangla and English. The preview simulates setup, sales, baki, stock, reports, Ask Hisab and sync. Debug and release stop at the setup screen.

| Stage | Complete | Open |
|---|---|---|
| P01 | 01.01–01.03 and the preview portion of 01.07 | 01.04–01.06 and the rest of 01.07 |
| P02 | 02.01–02.03, 02.05–02.07, Android in 02.08 and 02.09–02.11 | 02.04 server setup and server automation in 02.08, both deferred by the owner |

**Next action** — Start [01.04](../HISAB_Build_Roadmap.md#p01--scope-and-research-preparation). Plan RQ1–RQ5 and the D-L2 study using fictional data. Prepare bilingual tasks, expected outcomes, an observation sheet and a satisfaction questionnaire. See the [SoftwareX plan](../research/SoftwareX_Plan.md).

## Run and review the preview

Use [JDK 21 and the Android SDK](../android/README.md#tools) from the repository root. With one authorized device connected, run:

```powershell
.\android\gradlew.bat -p android :app:assemblePreview
adb install -r android/app/build/outputs/apk/preview/app-preview.apk
```

Open **হিসাব প্রিভিউ / HISAB Preview**. Start sample setup and retry the simulated interruption. Follow the [sample sale](../android/README.md#try-the-sample-sale). **More → Reset sample shop** clears the fictional records and keeps the selected language.

- **Owner review** — The owner completed all six steps on the earlier Galaxy A15 build. Feedback led to the illustrated khata design, clearer payment wording and an explicit explanation of who will owe the remaining amount. The revised build passed offline emulator checks in both languages and at 200% text. It awaits installation and owner review on the A15. [Walkthrough and screenshots](evidence/02.11/README.md)
- **Accessibility** — One-handed comfort and reading order were checked on the earlier A15 build. Google’s Bangla voice read the Bangla labels clearly during the retest. TalkBack on the revised text awaits a phone run. [TalkBack results](evidence/02.10/TalkBack.md)
- **Verification** — PV01–PV13 have local evidence, with PV11’s voice requirement recorded above. Hosted CI, formal research evaluation and signed release checks are pending. [Verification index](evidence/README.md) · [Detailed implementation history](evidence/P01_P02_History.md)

## Repository organization

Prepared the first source commit by removing four verified copies from Android IDE output, adding a rule to ignore that output and consolidating one identical screenshot. The SoftwareX plan is under `research/`. Task evidence is under `docs/evidence/`, with original and revised 02.11 screenshots grouped separately. The roadmap, specification, and shared assistant instructions are at the repository root. [Repository map](../README.md)

A temporary export of the proposed commit passed the Android build and checks, APK identity and preview isolation, translation regression tests, all 13 TypeScript domain tests, Git exclusions and local documentation link checks. The specification matched the original file byte for byte. The working tree is ready for review and staging.

Keep the current status and one next action here. Add detailed checks, screenshots and walkthrough records under [evidence](evidence/README.md).
