# HISAB research evaluation plan

**Task 01.04 · 25 December 2026 · Draft plan · Nothing has been measured**

This plan explains how HISAB will answer the five research questions in the [SoftwareX plan](SoftwareX_Plan.md). For each question it gives the measures, comparisons, data, scripts and evidence. The materials for the volunteer study are in [usability/](usability/README.md).

The approved protocol is in the [specification](../HISAB_Complete_Project_Research.md) §§7.3, 8.2–8.4, 9, 12.4 and 16–17 and in decisions D-H6, D-I3–6, D-J3–5, D-K1–4 and D-L1–5. This plan follows those sources. Anything marked **Proposed** is an implementation suggestion, not an approved decision. Confirm or change it before the task that needs it.

## Summary

| RQ | Main measure | Compared with | Data | Final run |
|---|---|---|---|---|
| RQ1 Reliability | Lost confirmed transactions and duplicate effects. Both must be zero in the tested scenarios. | An independent expected ledger built before faults are injected | D-K2 synthetic shops with 100, 1,000 and 5,000 pending events | 15.02 |
| RQ2 Low-end phones | P95 time for seven tasks, size, memory, storage and traffic | D-K3 limits on the low-end phone. The other phones and the before-optimization runs are comparisons. | The same D-K2 shops on three physical phones and an API 26 check | 15.03 |
| RQ3 Bangla and Banglish questions | Intent accuracy, entity F1, wrong identities, clarifications and latency by script | An exact-match baseline and four versions of the full matcher, each without one capability | At least 300 sealed questions from three independent writers | 15.04 |
| RQ4 Forecasting | MAE, MASE and simulated stockouts, unmet demand and excess stock | All eight §8.2 methods. Naïve is the simplest baseline. | Synthetic and licensed public sales histories, reported separately. The last 28 days are reserved. | 15.05 |
| RQ5 Cart suggestions | Precision, recall, hit rate and coverage at 1, 3 and 5 | Frequency and ordinary confidence against recency-weighted confidence | Synthetic and licensed public baskets. The latest 20% are reserved. | 15.06 |
| Volunteer study | Unaided and overall completion, time, taps, errors, assistance and ratings | Expected results from the fictional shop | 5–10 volunteers and one fictional shop | 15.07 |

None of these comparisons has a result yet. The [results register](../HISAB_Complete_Project_Research.md#182-results-register-to-populate-only-with-measured-evidence) in §18.2 stays empty until measured evidence exists.

## RQ1 · Do transactions survive bad connections?

**Question.** Can retail transactions survive intermittent connectivity without confirmed loss or duplication? See §16.1, D-F1, D-F2 and D-K2.

**What we measure.**

- **Lost confirmed transactions**: operations the phone acknowledged that are missing from the recovered history after retry and reconciliation. Explicit reversals are not losses.
- **Duplicate effects**: any extra financial or inventory effect from an operation already applied.
- **Convergence**: whether all authorized devices and the server agree on ledger effects, quantities, balances and resolved revisions. Measure the time from restored connectivity to agreement.
- **Traffic and retries**: bytes sent and received, and retry counts.
- **Unresolved cases**: unresolved conflicts, pending owner reviews and documented rejections. Report each separately from successful convergence and from missing records.

**Compared with.** An independent expected ledger. Before injecting a failure, record each locally confirmed operation, its stable ID and its expected effects. After recovery, compare the server and each phone with that ledger. Runs use one and two devices.

Competitor apps are not fault-tested. §12.4 limits them to ordinary workflows. Their offline behavior is observed only in the D-K4 comparison below.

**Data.** Seeded synthetic shops in the four D-K2 sizes, from 100 products and 1,000 sales to 10,000 products and 100,000 sales. Each shop gets queues of 100, 1,000 and 5,000 pending events, giving 12 baseline combinations. Restore the same starting state before every run.

**Failures to inject.** Use all four §16.1 groups. These are connectivity failures, app, phone and server interruptions, concurrent work on two devices, and long offline periods around the 7-day and 30-day access limits. Record which failures were injected for each workload and keep missing ones visible.

**Scripts.** **Proposed**:

- A shop and queue generator that saves its version, seed and starting counts.
- An expected-ledger builder and comparator.
- A fault harness. It drops responses, times out after a server commit, returns invalid responses and stops the app, phone or server at fixed points.
- A run manifest with the build, workload, faults and repetitions.

Results go under `research/sync/`.

**Evidence to keep.** Each failure trace, workload size, repetition count, build version, ledger diff, convergence time, byte count and retry count. Recovery after losing a phone is a separate backup question.

**When.** Build and rehearse the harness during P04 and P10. §18.1 asks for each failure scenario in P10 and again in P15. The final run is 15.02.

**What a pass means.** Zero lost confirmed transactions and zero duplicate effects in the defined scenarios. A zero-loss test is not a universal guarantee. State the scenarios, sizes and repetitions with the result.

## RQ2 · Is HISAB fast enough on a low-end phone?

**Question.** Can core functions run acceptably on low-end Android? See §16.2 and D-K1–3.

**What we measure.**

| Task | P95 limit on the low-end phone |
|---|---:|
| Cold start | 3,000 ms |
| Warm start | 1,000 ms |
| Local transaction save, including the outbox | 250 ms |
| Product search and customer search, reported separately | 150 ms |
| Hisab AI response | 1,000 ms |
| Single-product forecast | 300 ms |
| Cart suggestions | 200 ms |

Also measure download size, installed size, component storage, idle and peak RAM and network bytes in both directions. State the memory metric. Use release builds only.

**Procedure.** For each build, phone, shop size, task and connection state, run 5 warmups and then 30 measured trials. Exclude the warmups from the statistics. Report the median, interquartile range, raw values and nearest-rank P95, which is the 29th of 30 sorted values. Compare unrounded values. Flag a series with fewer than 30 valid timings as incomplete. Record charging state, temperature, background load and the tools used.

**Compared with.**

- The D-K3 limits on the selected low-end phone for the small, medium and large shops. Report the extreme shop separately as a capacity test.
- A mid-range and a modern phone running the same build and fixtures.
- The same benchmarks before and after optimization, from 14.03 to 14.06. Keep both sets of results.
- The five installed apps in the D-K4 comparison, for size, startup and memory only. Report those observations separately, because their tasks and hardware are not identical.

**Phones.** The preferred low-end phones, in order, are the Tecno Spark Go 2, Infinix Smart 10 and Redmi A5 at 3 GB and 64 GB. None is available yet. The [Galaxy A15](../docs/Android_Device_Plan.md) is the candidate mid-range phone, pending classification. No modern phone has been identified. Run the API 26 compatibility check separately on the `hisab_api26` emulator or an Android 8 phone. Never use emulator timings in place of a missing physical run.

**Scripts.** **Proposed**:

- A timing harness that marks the start and visible end of each task. Android Macrobenchmark is one option for startup. Instrumented timing points could cover saves, searches, Ask, forecasts and suggestions.
- A device record script that captures the specifications listed in §16.2 without device identifiers.
- An aggregation script that turns the raw timings into median, P95 and IQR tables.

Results go under `research/performance/device-research/`.

**Evidence to keep.** Raw timings including warmups, failures and timeouts with their causes, device records, build hashes, dataset counts and before and after runs.

**When.** Profile in 14.03. Optimize and repeat in 14.04–14.06. The final run on all phones is 15.03.

## RQ3 · Can HISAB understand everyday shop questions?

**Question.** Can lightweight methods understand common Bangla, Romanized Bangla and mixed retail queries? See §§7.1, 7.3 and 16.3, D-H6 and D-L3.

**What we measure.** For each of the six configurations and each script group:

- Intent accuracy over all eligible questions.
- Entity precision, recall and F1 using fixed span and normalized-value rules.
- Exact amount accuracy where an amount is required.
- Correct and wrong record selections against the expected customer or product, including wrong answers given instead of a clarification.
- Necessary clarifications handled correctly and unnecessary clarifications, reported separately.
- Answer correctness against the same shop records.
- Median and P95 response time, idle and peak memory and storage.

Give counts and denominators. Report N/A for an empty denominator. Report label agreement as percent agreement and Cohen's kappa for intent before adjudication.

**Compared with.** Six configurations frozen before the sealed set is opened:

1. Exact keyword and name matching.
2. The full matcher.
3. The full matcher without text and digit normalization.
4. The full matcher without transliteration and Romanized spelling rules.
5. The full matcher without stored aliases.
6. The full matcher without approximate matching.

Permissions, identity checks and confirmation rules stay on in every version. Do not add the four differences together, because the capabilities interact.

**Data.**

- **Development set.** Written by the developer. Templates and generated examples are allowed. Save any generator and seed. Use only this set for tuning.
- **Sealed set.** Three independent native Bangla-speaking writers write about 100 questions each from situations alone. All three language types are required, with at least 300 questions in total, at least 100 per type and at least 20 per intent. Two independent reviewers label them. The custodian keeps the file outside the project, and only its SHA-256 digest enters the repository.
- **Robustness tests.** Misspellings, ambiguous names, similar products, unsupported requests, blank text, digits alone and other scripts. Report them outside the accuracy denominator.

Neither the developer nor an AI assistant may write, select, edit or read the sealed questions before the final run. That includes this plan's author. Volunteers in the usability study will see Hisab AI's answers, which makes them ineligible to write sealed questions.

**Scripts.** **Proposed**:

- An evaluation runner that takes a frozen configuration and a file path, checks the digest and stops on a mismatch.
- A scorer that produces per-configuration and per-script counts and confusion matrices.
- An overlap checker for the custodian.
- An agreement calculator with a saved private sampling seed.

Results go under `research/language/`.

**When.** Freeze the intents, situations and scoring in 11.01. Build the development set and comparisons in 11.02. Collect the sealed set in 11.03 and review and freeze it in 11.04. Freeze the configurations in 15.01. Run all six once in 15.04.

## RQ4 · Do simple forecasts give useful stock advice?

**Question.** Can lightweight forecasting provide useful stock decision support? See §§8.2–8.4 and 16.4 and D-I3–6.

**What we measure.**

- **Accuracy.** Next-day and seven-day forecasts are scored separately. Report daily MAE in the product's unit and MASE with the lag-1 scale from training history only. Count cases where MASE is undefined. For seven-day blocks, also report the weekly total error.
- **Coverage.** Usable forecasts and missing forecasts, with reasons.
- **Inventory simulation (D-I5).** Days ending with zero stock, days with unmet demand, total unmet units, average closing stock, excess frequency and mean excess units per scorable day.
- **Cost.** Forecast time and model state size.
- **Weighting.** Report results with and without stockout days. Weight products equally for the main comparison and by units sold as a separate view.

**Compared with.** All eight methods with their tuning grids: naïve, moving average, EWMA, seasonal naïve, Croston, SBA, TSB and Markov. Naïve is the reference a more complex method has to improve on. Pick one production default on development data using the D-I6 weights: accuracy 35%, unmet demand 25%, stockout frequency 20% and excess stock 20%. Freeze it before opening the final 28 days.

**Data.** Report the two sources separately (D-L1). No real shop sales are collected.

- **Synthetic histories.** Use a saved generator, configuration and seeds. Cover steady, trending, weekly, intermittent, Ramadan and Eid, new and discontinued products. Generate demand and stock separately so that unmet demand is known.
- **Licensed public histories.** Selection is pending in 10.12. Verify the licence, dates, product IDs, quantities and coverage first. UCI Online Retail II is one candidate to check. Never infer stockouts from missing records.

Each series needs at least 56 days for the full comparison. Report shorter series separately.

**Scripts.** **Proposed**:

- A history generator.
- A splitter that reserves the final 28 days before anyone sees the development data.
- A walk-forward runner that saves each prediction before revealing its target.
- The replenishment simulator.
- A scorer and the D-I6 selector.

Results go under `research/forecasting/`.

**When.** Prepare the data and reserve the splits in 10.12. Compare methods on development data in 12.07. Simulate and select the default in 12.08. Freeze in 15.01 and run in 15.05.

**What a result means.** No numeric success threshold is approved. **Proposed** reporting rule: say that a method beats naïve only on the measures and data source where it scored better, and report ties and losses. Simulation results do not show real financial benefit.

## RQ5 · Do on-device cart suggestions help?

**Question.** Can on-device co-purchase methods provide useful suggestions? See §§9 and 16.5 and D-J3 and D-J5.

**What we measure.** At K = 1, 3 and 5, report precision, recall, hit rate and coverage. Average them over the same testable baskets and count empty lists as misses. Report the number of empty lists, testable baskets, exclusions and single-product baskets. Measure median and P95 time, peak memory, pair-cache size and behavior with no history.

**Compared with.** Three rankings with the same evidence thresholds, exclusions and tie-breaks:

- Shared-purchase frequency.
- Ordinary confidence.
- Recency-weighted confidence with a 30-shop-day half-life, which is the live method.

Live acceptance is unavailable under D-L1. Taps in the volunteer study are not acceptance data.

**Data.** Synthetic baskets with known pairs, independent products, sparse histories and oversized sales, plus licensed public baskets. Report each source separately and never pool stores. Reserve the latest 20% of eligible baskets per shop. Reveal the first half of each basket using one saved procedure and seed, and hide the rest.

**Scripts.** **Proposed**: a basket splitter and reveal generator that saves its reveal lists, a runner for the three rankings and a scorer. Results go under `research/suggestions/`.

**When.** Prepare the data in 10.12 and rehearse on synthetic fixtures in 13.05. Freeze in 15.01 and run in 15.06.

## Installed-app comparison (D-K4)

The developer compares the HISAB release build with TallyKhata, HishabPati, Halkhata, Dokan and Bonik Hisab under §12.4. This happens in 14.07 and gives context for RQ2 and for the bilingual workflows. Volunteers do not take part.

- **Same inputs.** Use the same fictional shop, permitted test accounts and, where possible, the same physical phone. Record each app's version, plan, date, device, Android build, connectivity and permission requests.
- **Areas.** Installation and resources, sales, stock and baki, offline work and recovery, both languages, and questions and suggestions.
- **Reporting.** For each app and task, record observed completion, observed failure or untested, with the reason. A missing test is not evidence that a feature is absent. Third-party services never receive load or fault injection.

## Volunteer study (D-L2)

This is an exploratory usability study with 5–10 consenting volunteers using one fictional shop. It needs the institutional determination and consent materials from 01.05 before anyone takes part. The materials are drafts for review:

- [Study protocol and codebook](usability/README.md)
- [Fictional shop and expected values](usability/Fixture.md)
- [Bangla and English tasks with expected results](usability/Tasks.md)
- [Satisfaction questionnaire](usability/Questionnaire.md)
- Blank templates for the [observation sheet](usability/templates/Observation_Sheet.csv), [session sheet](usability/templates/Session_Sheet.csv) and [questionnaire responses](usability/templates/Questionnaire_Responses.csv)

The study compares each volunteer's result with the expected values in the fixture. It reports group results and non-identifying themes only. Filled sheets stay in encrypted storage outside the repository (D-L5).

## Planned folders and scripts

The folder layout follows §17. Every dataset folder gets a dataset card and `SHA256SUMS`. Script names are **Proposed**. Apply the [01.06 file access and sales split rules](Dataset_Plan.md) before exposing any development data. Private files and reserved targets stay outside the checkout.

| Folder | Contents | Built in |
|---|---|---|
| `research/sync/` | Shop and queue generator, expected ledger, fault harness, run manifests | P04, P10 |
| `research/performance/device-research/` | Timing harness output, device records, aggregation script | 14.03 |
| `research/language/dev/v1/` | Development questions, generator and seed | 11.02 |
| `research/language/heldout/v1/` | Private evaluation workspace only. The repository holds the digest, not the file. | 11.04, 15.04 |
| `research/forecasting/synthetic/v1/`, `research/forecasting/public/v1/` | Histories, splits, runner, simulator, scorer | 10.12, 12.07–12.08 |
| `research/suggestions/synthetic/v1/`, `research/suggestions/public/v1/` | Baskets, reveal lists, runner, scorer | 10.12, 13.05 |
| `research/usability/` | Protocol, fixture, tasks, questionnaire and blank templates. Aggregation script later. | 01.04, 15.07 |

Every result records the dataset version and hash, software commit, device or environment, configuration, seed and metric definition. Scripts generate the tables. A hand-edited spreadsheet must not be the only record.

## Freeze points

| Task | What is frozen or reserved |
|---|---|
| 10.12 | The final 28 days and the latest 20% of baskets, reserved before development access |
| 11.04 | The sealed language set and its digest |
| 12.08 | The single forecasting default, chosen on development data |
| 13.05 | The basket reveal procedure and seed |
| 15.01 | The release candidate, six language configurations, settings, scripts, datasets and metrics |
| Before 15.07 | The study protocol, fixture version, task cards and questionnaire, after the 01.05 approvals |

Record any change after a freeze, together with its effect on validity. Never tune on reserved or sealed data and retest on the same data.

## Open items

- **Approvals.** The institutional determination, final consent materials and verification of private storage remain open under 01.05. The 01.06 plan assigns custody to the first reviewer as a proposal.
- **People.** Three writers and two reviewers for RQ3 are not recruited. No volunteers are recruited.
- **Phones.** The low-end and modern phones are unavailable. The A15 classification is pending.
- **Public datasets.** None selected. Licences are unchecked.
- **Server.** RQ1 and the study's reconnect task need the server from 02.04 and the sync work in P04.
- **Study preparation.** The owner completed the bilingual wording review on 28 December 2026. Recheck B5 after 12.08 and follow the [protocol](usability/README.md#before-the-first-session) before the first session.
