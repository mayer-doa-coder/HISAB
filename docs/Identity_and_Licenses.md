# HISAB app identity and licenses

Task 01.02 · Checked 20 December 2026 · [Approved decisions D-M1 and D-M2](../HISAB_Complete_Project_Research.md#21-decision-register-and-required-artifacts)

## Android identity

| Item | Approved value | Check |
|---|---|---|
| English app name | HISAB | Matches §4, §10.1 and 01.02. |
| Bangla app name | হিসাব | Matches the same sources. Bangla is the first-launch default. |
| Preview only | `io.github.mayerdoacoder.hisab.preview` | Launcher labels **হিসাব প্রিভিউ** and **HISAB Preview** distinguish this local build from debug and release. |
| Release application ID | `io.github.mayerdoacoder.hisab` | Matches §4, D-M1 and 01.02. All four segments begin with letters and pass Android’s character rules. Use the same ID in both languages. [Android ID rules](https://developer.android.com/build/configure-app-module#set-application-id) |

**Name overlap requires owner review before distribution.** Another publisher lists **Hisab - হিসাব** on Google Play under `com.syntex.app`. A separate GitHub Android project uses “hisab” in its repository name. Retain the approved labels for development and review possible confusion before release. [Play listing](https://play.google.com/store/apps/details?id=com.syntex.app) · [GitHub example](https://github.com/IamMohiul/hisab-money-tracker)

**Package availability is pending.** The exact ID returned HTTP 404 on the Bangladesh Play listing URL and zero matches in a public GitHub repository search. These checks cover public listings only. The project remote is `mayer-doa-coder/HISAB`. Use the approved spelling `mayerdoacoder` in the Android ID. [Play lookup](https://play.google.com/store/apps/details?id=io.github.mayerdoacoder.hisab&hl=en&gl=BD) · [Repository search](https://github.com/search?q=%22io.github.mayerdoacoder.hisab%22&type=repositories)

**Trademark status is pending.** Public searches for HISAB and হিসাব and a review of the Bangladesh trademark journal index left registration and potential conflicts unresolved. Check both names and similar marks in the relevant national records before publication. [Bangladesh DPDT journals](https://dpdt.gov.bd/pages/static-pages/6922dc84933eb65569e10c76) · [WIPO Global Brand Database](https://www.wipo.int/en/web/global-brand-database/index)

## Code and research data

| Material | License or restriction | What to include or verify |
|---|---|---|
| Original Android and server code, generators and research scripts | MIT | Include the full permission and copyright notice, © 2026 Tawhidul Hasan. [Repository LICENSE](../LICENSE) |
| Original synthetic datasets cleared for publication | CC BY 4.0 | Credit the source, link the license and describe changes. Include a dataset card, version, seed and checksums. [Attribution terms](https://creativecommons.org/licenses/by/4.0/) |
| Bangla, Romanized Bangla and mixed-script questions and annotations | CC BY 4.0 only with explicit permission | Confirm each contribution and its permitted attribution, check withdrawals and de-identify the approved subset. Give it a distinct version if it differs from the evaluation set. Apply D-L4–5. |
| Usability and private records | Private by default | Release only cleared, non-identifying aggregate usability results. Keep participant records, consent forms, identity links and private shop records outside the public package. |

### External research candidates

These resources are listed for planning. Confirm the exact files, provenance, version and rights before use. Preserve each source’s terms. For restricted data publish permitted references, preparation scripts and labeled substitutes.

| Resource | Published terms | Intended use |
|---|---|---|
| [UCI Online Retail](https://archive.ics.uci.edu/dataset/352/online+retail) | CC BY 4.0 | Candidate for sales and cart experiments. Credit D. Chen, cite DOI `10.24432/C5BW33` and document filtering and transformations. |
| [Comprehensive Retail Network Dataset of Bangladesh, v1](https://data.mendeley.com/datasets/mgzvngzng2/1) | CC BY 4.0 | Context and synthetic scenario design. The sales figures are targets. Exclude shop locations from published examples. |
| [BanglaTLit dataset card](https://huggingface.co/datasets/aplycaebous/BanglaTLit/raw/main/README.md) | MIT declared in the card | Optional development reference. Check source material rights and retain applicable notices before redistribution. |
| [BanglaBERT repository](https://github.com/csebuetnlp/banglabert#license) | CC BY-NC-SA 4.0, restricted to noncommercial research | Optional research reference. Check each model and corpus separately. Exclude restricted files from the MIT software and CC BY 4.0 dataset packages. |

## Fonts and dependencies

The [Android build guide](../android/README.md) records the tool and library versions. The [local checks](../scripts/README.md) describe the Android and npm locks. Task 02.06 bundled the original variable [font files](../android/app/src/main/res/font) and their copyright and license notices from the same Google Fonts revision. A complete review of resolved packages remains pending.

| Component | Upstream license | Check during packaging |
|---|---|---|
| [Noto Sans Bengali 3.011](https://github.com/google/fonts/tree/ba5b6e57f9ba58c967fbe54dafb5eaa12fcc77c9/ofl/notosansbengali) | SIL Open Font License 1.1 | Keep the [bundled copyright and license](../android/app/src/main/assets/licenses/NotoSansBengali-OFL.txt). |
| [Merriweather 2.100](https://github.com/google/fonts/tree/ba5b6e57f9ba58c967fbe54dafb5eaa12fcc77c9/ofl/merriweather) | SIL Open Font License 1.1 | Keep the [bundled copyright and license](../android/app/src/main/assets/licenses/Merriweather-OFL.txt). Respect the reserved name “Merriweather” if modifying the font. |
| [AndroidX AppCompat 1.7.1](../android/app/gradle.lockfile) | Apache 2.0 at project level | Added for app languages in 02.06. Include with the AndroidX notices. |
| [Kotlin](https://kotlinlang.org/docs/faq.html), [AndroidX](https://raw.githubusercontent.com/androidx/androidx/androidx-main/LICENSE.txt) including Compose, Material 3, Room, DataStore and WorkManager | Apache 2.0 at project level | Verify each artifact, include the license and applicable notices, and identify modified files. [Apache terms](https://www.apache.org/licenses/LICENSE-2.0) |
| [Navigation 3 1.0.1 and Kotlin serialization](../android/app/gradle.lockfile) | Apache 2.0 at project level | Added in 02.05. Include with the AndroidX and Kotlin notices. AndroidX Test and Compose test libraries stay out of the APK. |
| [Compose UI tooling preview 1.9.5](../android/app/gradle.lockfile) | Apache 2.0 at project level | Preview annotations for 02.09. Include in the preview AndroidX notices. |
| [Interface icons](../android/app/src/main/res/drawable) | MIT | Drawn for HISAB in 02.05. No third-party notice needed. |
| [TypeScript](https://github.com/microsoft/TypeScript/blob/main/LICENSE.txt) | Apache 2.0 | Record compiler version and any redistributed runtime helpers. |
| Fastify 5.12.10 and pg 8.23.1 [runtime dependencies](../server/package-lock.json) | MIT | Keep notices. Across 63 runtime package entries the lock records 53 MIT, 4 BSD-3-Clause, 5 ISC and 1 Apache-2.0. Review distributed copies again at release. |
| [@js-temporal/polyfill 0.5.1 and JSBI 4.3.2](../server/package-lock.json) | ISC and Apache-2.0 respectively | Server business dates in 03.01. Include the package licenses and applicable notices with distributed copies. |
| [PostgreSQL](https://www.postgresql.org/about/licence/) | PostgreSQL License | Keep distribution notices. The optional Windows development binaries stay outside the tracked project and APK. |
| TypeScript 6.0.3 and Node and pg type declarations [development dependencies](../server/package-lock.json) | Apache-2.0 for TypeScript, MIT for the declarations | Verify redistribution notices if shipping these tools. |
| [Android SDK](https://developer.android.com/studio/terms) and [Gradle](https://github.com/gradle/gradle) | Android SDK License Agreement and Apache 2.0, respectively | Record actual build tools and versions. Android Keystore is a platform API. |
| [ktlint CLI 1.7.1](../android/gradle.lockfile) | MIT in the published Maven POM | Developer tool only. Review bundled notices if redistributing the tool. |
| [Biome 2.6.11](../server/package-lock.json) | MIT or Apache 2.0 in npm metadata | Development dependency only. Retain applicable notices if redistributing. |
| [Domain test dependencies](../android/domain/gradle.lockfile) | JUnit 4.13.2 declares EPL 1.0, Hamcrest Core 1.3 declares BSD and the JaCoCo 0.8.14 agent declares EPL 2.0 in their JARs. | Test tools only. Check packaged notices if redistributing them. |

## Remaining checks by task

- **02.04 and later dependencies** — The preview suffix and Android locks were updated in 02.09. Extend the locks as server dependencies are added. Inventory direct and transitive packages, including the network adapter, database encryption library, server runtime, database driver, research tools and assets as selected.
- **16.01** — Inspect the signed APK and signing certificate. Test both launcher labels, language switching, restart, retained shop records and shop identity on receipts. Confirm package availability and applicable registration for distribution outside Play with the authorized account. Document the outcome of the naming review and any $0 distribution constraints. [Android Developer Console](https://developer.android.com/developer-verification/guides/android-developer-console)
- **16.03–16.04** — Reconcile notices against shipped versions, fonts and data. Check permission and withdrawal records privately. Verify the release package and the SoftwareX submission tree carry the MIT terms and required third-party notices.
