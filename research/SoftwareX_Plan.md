# HISAB · SoftwareX research plan

**Task 01.01 · 20 December 2026 · Proposed contributions, pending evaluation**

Can a low-end Android phone keep a shop’s accounts correct through connection failures and answer Bangla and Banglish questions about those same records?

HishabPati advertises offline sync. Bonik Hisab advertises multilingual queries about sales, stock and customer balances. Their public descriptions leave open how often retries affect balances or queries select the wrong customer on a low-end phone. HISAB would give researchers an open Android app, server and repeatable tests to measure both risks on the same hardware. [HishabPati](https://www.hishabpati.com/en/) · [Bonik Hisab](https://bonikhisab.com/?lang=en)

## Main contributions

| What HISAB would add | What to compare | Evidence needed |
|---|---|---|
| **Offline ledger and replay scripts (RQ1, D-F1–2, D-K2).** Save each sale and its pending sync operation together. | Compare an independent expected ledger with the server and one or two phones after outages, restarts and retries. | Across four shop sizes and three queue lengths, count lost transactions and duplicate effects. Require zero of each in the tested cases. Report time to agreement, traffic and failure traces. |
| **Low-end Android benchmark (RQ2, D-K1–4).** Publish repeatable workloads and device settings. | Run identical tasks on low-end, mid-range and modern phones. Compare ordinary workflows with the five apps in §12.4 where accessible. | After five warmups, measure 30 runs per scenario. Report median and 95th-percentile times, memory and storage. Check §16.2 targets on the low-end phone and report extreme loads separately. |
| **Retail query benchmark (RQ3, D-H6, D-L3).** Extend evaluation beyond the transliteration task in [BanglaTLit](https://aclanthology.org/2024.findings-emnlp.859/) to selecting records and answering questions. | Compare exact matching, the full matcher and four variants that each omit one capability. Freeze all six before scoring. | Use at least 300 independently written, sealed questions, at least 100 each in Bangla script, Romanized Bangla and mixed text. Report answer and intent accuracy, entity F1, wrong identities, clarification errors and latency by script. |

**Worked test.** Save a ৳100 sale offline with ৳60 cash and ৳40 baki (customer debt). Interrupt the server response after it commits, then retry. Both phones should show one sale, one stock deduction, ৳60 more cash and ৳40 more debt for the correct customer. Ask for that customer’s balance and check the answer against the expected ledger.

## Supporting contributions

Use synthetic and licensed public histories separately. Report simulation results within the tested conditions. Live shop adoption and financial benefits remain unmeasured (D-L1).

| What HISAB would add | What to compare | Evidence needed |
|---|---|---|
| **Reorder experiments (RQ4, D-I3–5).** Test how forecast errors affect stock decisions. | Compare all eight §8.2 methods, including simple forecasts and [intermittent-demand methods](https://doi.org/10.1016/j.ijforecast.2004.10.001), over one and seven days. Reserve the last 28 days for evaluation. | Report forecast errors (MAE and MASE), coverage, simulated stockouts, excess inventory and runtime. |
| **Cart experiments (RQ5, D-J3, D-J5).** Test whether recent purchases improve [association-rule](https://research.ibm.com/publications/mining-association-rules-between-sets-of-items-in-large-databases) suggestions. | Hide the same items in the latest 20% of eligible baskets for frequency, ordinary confidence and recency-weighted confidence. | Report precision, recall, hit rate and coverage at 1, 3 and 5, plus time and memory. Count empty predictions as misses. |
| **Bilingual usability study (§16.6, D-L2).** Apply [prior mobile usability research](https://www.microsoft.com/en-us/research/publication/designing-mobile-interfaces-for-novice-and-low-literacy-users/) to fictional shop tasks. Share scripts and scoring instructions. | After institutional review and consent, compare 5–10 volunteers’ outcomes with expected records, including lookups through screens and Ask Hisab. | Report aggregate completion with and without help, time, taps, errors and satisfaction. Describe the sample and limitations. |

## Publication

Rebuild from a clean checkout and reproduce the published tables with versioned scripts, seeds, permitted data and documented substitutes. Identify results requiring restricted inputs. Report negative findings. Publish only approved contributions and aggregate participant results (F14, D-L4–5).

After evaluation, publish the software on GitHub and archive v1.0.0 on Zenodo. Recheck the SoftwareX Original Software Publication template and cite the verified DOI. Authorship, credits and dates are pending. Obtain written confirmation of zero fees before submission. Reuse the evidence for any required course report (D-M4–5). [Journal scope](https://www.sciencedirect.com/journal/softwarex/about/aims-and-scope) · [HISAB specification, §§13–18 and 21–22](../HISAB_Complete_Project_Research.md)
