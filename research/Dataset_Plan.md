# 01.06 · Who handles the test data and how to split sales

**28 December 2026 · Planning and fictional rehearsal only.** Recruitment, screening and collection are on hold pending [01.05](ethics/README.md). Before involving anyone, obtain KUET's determination and any required approval, check the actual encrypted storage and obtain informed consent for each role. Keep all work within the $0 budget.

The [roadmap](../HISAB_Build_Roadmap.md) and [specification](../HISAB_Complete_Project_Research.md) §§7, 8, 9, 16.3–5, 17, 18.1 and 22 govern F08, F09, F10, F11 and F14. This plan applies D-L1–5, D-H6, D-I1–6, D-J1–5 and D-M2. The codes below describe roles. The choice of R1 as custodian, the file names and the way of packaging the files are proposed arrangements. No people or external sales datasets have been selected.

## Hisab AI · RQ3

The aim is to see how well the six fixed versions of Hisab AI handle questions the developer has never seen. Keep the five contributors independent of the rule developer. Use the [private participant codes and consent procedure](ethics/README.md#assign-and-use-codes). A consent handler passes only the code and current eligibility to the lead.

| Role | Work | Example target by script (Bangla / Romanized / mixed) |
|---|---|---|
| W1 | Independently write about 100 original shop questions | 34 / 33 / 33 |
| W2 | Independently write about 100 original shop questions | 33 / 34 / 33 |
| W3 | Independently write about 100 original shop questions | 33 / 33 / 34 |
| R1 · first reviewer and proposed custodian | Hold the submissions, check overlaps, label every retained item, issue a blind sample, preserve the final file and control handoff | All retained questions |
| R2 · second reviewer | Label the assigned random sample independently. Discuss differences with R1 only after recording agreement | 20% rounded up |

### Collection and review

1. **11.01–11.02.** Freeze the eight intents, situation prompts, annotation rules, expected actions and scoring plan. Cover stock, customer baki, overdue debt, today's sales, period sales, low stock, predicted stockouts and reorder quantities. Give writers only Bangla descriptions of situations with invented details. The developer supplies R1 the separate development corpus for overlap checks. Save its generator and seed when applicable.
2. **11.03.** Each writer must be a native Bangla speaker familiar with everyday shop language. Check prior exposure to matching rules, development examples and Hisab AI answers, including earlier walkthroughs or usability sessions. Any such exposure disqualifies a writer. Each writes as they would type on a phone, independently, without templates, generated wording, copied messages or social media. Use fictional names and placeholder numbers. Keep text out of AI tools, development workspaces, logs, previews and screenshots.
3. **11.04.** R1 preserves each original string. Classify by letters before normalization. Bengali letters alone, Latin letters alone and both together form the three groups. Ignore digits and punctuation for this classification. Keep other scripts and inputs without letters in separate robustness checks. For comparison only, lowercase, collapse whitespace and convert Bangla digits to Latin. Remove duplicates and development overlaps. Request replacements by situation and required group without revealing excluded text. After every change check all three writer codes, all three groups per writer, ≥300 total, ≥100 per group and ≥20 per intent. Keep transaction-form and robustness tests outside these quotas.
4. R1 labels intent and entity spans with normalized values. Draw a reproducible random sample without replacement from the final IDs, keeping the seed, procedure and selected IDs private. R2 gets only the sampled texts and opaque IDs, then returns labels without seeing R1's work. For 300 and 301 records the sample sizes are 60 and 61. Preserve both first passes. Compute intent agreement and Cohen's kappa before discussion, documenting undefined values. Resolve intent and entity differences jointly. Log the item ID, two decisions, resolution and reason privately. Recheck all quotas, overlaps and independent coverage after replacements.
5. R1 freezes the final bytes with fields `id`, `text`, `language_type`, `intent`, `entities`, `writer` and `set`. Keep a separate private record of expected actions and shop-specific answers. Only the file's SHA-256 digest enters the project before evaluation. The digest lets the scoring team detect a changed file.

### File access and sharing

Each row lists allowed access. Deny other access by default. Keep private files and their backups encrypted outside Git, shared drives, assistant context and business systems. Use separate accounts or keys and confirm recovery, access denials and deletion on approved storage under 01.05.

| File or file group | Who creates or reads it | Permitted transfer |
|---|---|---|
| Identity links, consent, approvals, publication decisions, withdrawal records | Authorized consent and withdrawal handlers only | Current eligibility and withdrawal by code to the responsible lead. Keep signed evidence private. |
| Situation brief | Developer prepares, R1 checks | R1 gives approved situations to W1–W3 individually. Exclude example wording, answers and rules. |
| Development corpus, matcher, generators and settings | Developer and development team | Supply R1 a copy for overlap checking. Keep writers away from all development examples. |
| Individual submissions, one per writer | Each writer sees only their own file. R1 receives all three. | Writer to R1 privately. Never forward one writer's work to another. |
| Combined originals, exclusion records, overlap results, first labels and sampling seed | R1 | Only the unlabelled sample goes to R2. |
| Blind sample and R2 labels | R1 issues sample. R2 writes and locks labels. | R2 returns completed labels to R1. Share disputed sample items between reviewers after agreement is recorded. |
| Agreement, adjudication log, quotas and replacements | R1 and R2 for sampled decisions, R1 for full records | R1 keeps the private audit record. Report cleared aggregate statistics after evaluation. |
| Frozen language file, expected answers and private manifests | R1 until handoff, then authorized evaluation staff in the private workspace | Digest alone goes into the project at 11.04. At 15.04 R1 provides the frozen material directly to the private runner. |
| Per-item predictions, error details and timings | Authorized evaluation staff | Keep linked rows private. Export reviewed aggregate scores and limitations. |
| Proposed public subset and license | R1 prepares eligible items. Each contributor sees their own exact proposed material privately. | Release lead receives only de-identified, rights-cleared items covered by current separate permission from every relevant contributor. |

**15.01 and 15.04.** Freeze all six configurations listed in the [evaluation plan](Evaluation_Plan.md#rq3--can-hisab-understand-everyday-shop-questions), scoring, fixture, expected actions and device procedure before disclosure. Use `/research/language/heldout/v1/` in the private evaluation workspace only. Verify bytes against the previously recorded digest before parsing or scoring. Stop on a mismatch, quarantine the copy and request the original from R1. Run all six together once. Keep AI out of private files throughout. Never tune on revealed items.

**Withdrawal and release.** Pause affected output, remove withdrawn contributions from pending and derived files, retire affected frozen versions and issue a new version and digest. Repeat affected reviews, quota checks, scoring and release checks with fixed settings. Flag unsupported claims if independent evidence cannot be replaced. Reconfirm changed offers. Publish only approved language items under CC BY 4.0 with privacy-preserving credit, their own version, dataset card and checksum. Explain any difference from the evaluated set. Follow [01.05 retention and withdrawal rules](ethics/README.md#withdrawal-and-publication) through first public release and schedule private raw-data deletion 12 months after actual v1.0.0, subject to earlier withdrawal and institutional rules.

## Sales · RQ4 and RQ5

### Before development access at 10.12

Use synthetic and suitable licensed public sources separately. Exclude operating-shop histories, volunteer sessions and private app backups. A proposed isolated preparation job produces both splits before it hands development data to the developer. Limit full inputs and seeds that can reconstruct test outcomes to the preparation and evaluation roles until settings are fixed.

| File or file group | Who handles it | Permitted transfer |
|---|---|---|
| Synthetic generator, configuration, seeds, raw demand and stock events | Preparation operator | Developer gets development-only outputs and examples. Publish eligible reproducible synthetic files and seeds with version and license after evaluation. |
| External originals, terms, acquisition record and cleaning log | Authorized preparation operator under the specific license | Give evaluators only permitted fields. Publish permitted references, preparation scripts and labeled synthetic substitutes where redistribution is restricted. |
| Clean sale lines, event history, private split manifest, hidden targets and reveal lists | Preparation job and authorized evaluation runner | Export only cleared earlier records for development. Open the reserved inputs in the corresponding frozen evaluation. Give rankers visible items only and keep targets with the scorer until predictions are saved. |
| Development tables and derived caches | Developer from cleared data | Rebuild after any split change. Keep restricted derived records under their source terms. |
| Predictions, scores and dataset cards | Evaluator, then release lead | Release permitted results, code, exclusions and reproducibility details by source. Check rights and privacy at 16.03 and 16.05. |

1. Save source and version, provenance, license evidence, allowed uses, timezone and shop-day cutoff, coverage, units, preparation revision, seeds, checksums and counts. For synthetic data generate steady, trending, weekly, intermittent, Ramadan/Eid, new and discontinued product histories plus known pairs, unrelated items, sparse histories and oversized purchases. Generate underlying demand separately from stock and observed sales.
2. For each public candidate verify rights, dates, reliable invoice IDs for baskets, product IDs, quantities, coverage, cancellation codes and return semantics. Group lines by source, store and distinct sale ID. Keep the original effective shop date and when each event became available. Record exclusions, unresolved gaps and unavailable measures. If store IDs are absent, use one explicitly labeled dataset-level benchmark. Keep separate sources and stores apart throughout. Verify exact external versions in 10.12.
3. Build the two reservations below independently on the eligible source records. **Block the union of both reservations from all related development data**, including original lines, linked corrections, aggregates, pair caches and generated features. Trace each derived row to source, shop and sale IDs. Withhold a whole linked invoice if any part would leak a target. Mark incomplete shop days as unknown. Never silently move a test boundary or fill gaps with zero to compensate. Save both memberships, overlap counts and actual usable development coverage. Check for intersections again at 15.01.

For example, suppose the forecast test starts on 29 January and the newest fifth of baskets starts on 20 January. A qualifying basket from 22 January stays private even though it precedes the forecast test. A 31-product sale on 1 February stays private because of its forecast date even though it is too large for the cart test.

### Forecasting · 12.07–12.08 and 15.05

- Per source, shop and product, require at least 56 calendar shop days for a full comparison. Keep shorter series for separate insufficient-history checks. Reserve the final 28 shop days including gaps. Distinguish genuine zeros, unknown days and known stockouts. Use inventory evidence for stockouts. Keep returns separate and apply error corrections to the original sale date only once available. Keep previously saved predictions.
- With 56 complete days and no further exclusions, begin with days 1–14. Development targets are days 15–28, with weekly blocks 15–21 and 22–28. Test on days 29–56. Issue 28 next-day forecasts and four fixed seven-day blocks (29–35, 36–42, 43–49, 50–56). Only complete blocks within a partition qualify. Partial development blocks may contribute available history.
- Save each prediction before revealing its targets. Expand history only through the preceding day with observations then available. During final replay update model state only as permitted observations arrive. Keep the eight methods' settings and the single default chosen on development data fixed. Score unknown targets as unavailable. Report each source independently, including coverage and any missing inventory evidence.

### Cart suggestions · 13.05 and 15.06

- Apply D-J1 eligibility first. Count one completed purchase per sale ID across all payment types. Collapse repeated product IDs in first-occurrence order. Keep 1–30 distinct products. Exclude larger baskets from all suggestion counts while retaining valid demand history. Exclude open carts, drafts, repayments, reversals and their cancelled originals. Count corrected replacements once. Genuine returns preserve the original purchase association and create no basket.
- Within each source and shop sort eligible baskets by completion timestamp then stable sale ID. Reserve the latest `ceil(N / 5)`. Keep single-item sales in eligible history and count reserved singletons separately from testable baskets. Never train on reserved co-purchases. At prediction use only permitted earlier completed sales from the current and preceding 89 shop days, accounting for late events.
- For each testable basket with m distinct products, reveal the first `floor(m / 2)` and hide the rest. Use reliable recorded order, otherwise shuffle sorted IDs with a saved seed and procedure. Freeze the actual lists before ranking. Apply identical inputs, D-J2 eligibility and availability evidence to all three rankings at 1, 3 and 5. Missing stock records permit ranking-only public results. Use synthetic fixtures for stock filtering. Report empty predictions as misses and live acceptance as unavailable.

[See the fictional rehearsal and its limits](../docs/evidence/01.06.md)
