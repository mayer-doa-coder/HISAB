# HISAB (হিসাব)
## An Offline-First, Resource-Efficient Smart Retail Assistant for Small Retailers in Bangladesh

**Master project specification, literature review, research protocol and development reference**  
**Version:** Consolidated research plan, 19 December 2026  
**Academic context:** CSE 3200 — System Development Project, Department of Computer Science and Engineering, Khulna University of Engineering & Technology (KUET)  
**Publication target:** Public research software on GitHub and Zenodo at $0. Target SoftwareX after evaluation and archival of v1.0.0, subject to confirmation of zero fees (D-M4).  
**Status:** All 144 planned decisions are recorded in [§21](#21-decision-register-and-required-artifacts). Start with [roadmap task 01.01](HISAB_Build_Roadmap.md#p01--scope-and-research-preparation). Implementation, pilot readiness, experimental results and publication remain unverified.

> **Rebuild from scratch · 14 December 2026.** This repository starts with a specification and an MIT license. The project owner has requested a fresh build. No earlier milestone, benchmark, account, dataset or approval carries over automatically. [Section 21](#21-decision-register-and-required-artifacts) tracks decisions for this build. Each settled rule has one operative version in Parts I–III. Appendices A–D preserve the original evidence.

> **How to use this document.** Part I is the integrated working specification; Part II contains external research and comparative analysis; Part III is the evaluation, release and governance plan. Appendices A–D retain every line of all four supplied source documents, including their historical claims, examples, requirements, diagrams, milestones and references. The appendices are evidence of the source documents, not an assertion that every historical feature is still required or implemented. New recommendations are explicitly marked as proposed. No experiments were conducted in compiling this document.

## Contents

- Part I — Product definition, scope reconciliation, requirements, workflows, architecture, data, synchronization, intelligence, security and UX (Sections 1–10)
- Part II — Bangladesh context, competitive landscape, literature review, research gap and external references (Sections 11–15)
- Part III — Research questions, experimental protocols, development milestones, threats to validity, publication, impact and approved decisions (Sections 16–22)
  - [Build roadmap with task checks and source mappings](HISAB_Build_Roadmap.md)
- Appendix A — Product Requirements Document (complete original)
- Appendix B — Phase Guide (complete original; Steps 1–116)
- Appendix C — Research Plan (complete original)
- Appendix D — CSE 3200 Academic Report (complete original, historical)

# Part I — Integrated product specification

## 1. Abstract and project vision

Hisab is a native Android application intended to help small Bangladeshi shop owners and authorized employees manage sales, inventory, customer credit (বাকি), received payments, and future stock requirements on affordable devices. The primary interaction is a Bangla-first bilingual interface, with optional text questions in Bangla, Romanized Bangla (Banglish), or mixed Bangla–English. Registering a shop and enrolling each new device require an internet connection. After enrollment, an authorized operator can save a sale, stock adjustment or credit payment locally while offline. When connectivity returns, changes are synchronized with a shop-scoped backend using a persistent outbox, unique event identifiers, and an explicit conflict policy. Lightweight, on-device demand estimation, transparent reorder recommendations, and complementary-item suggestions convert transaction history into useful decision support without a cloud LLM or large neural model.

The research contribution is not the invention of a digital ledger, point-of-sale software, offline operation, or forecasting. It is the design, integration, reproducible evaluation and public release of a practical retail system operating under a specific combination of language, resource, connectivity and reliability constraints. Research must determine whether the system actually meets those constraints, not assume success from its architecture. The intended release is pilot-ready research software, not a certified payment service, enterprise ERP or commercial-production-ready product.

**Keywords:** offline-first; micro-retail; Bangladesh; Bangla/Banglish; local-first persistence; transaction integrity; intermittent demand; inventory management; market-basket analysis; low-end Android; research software.

### 1.1 Problem and stakeholders

A small grocery shop may use a paper baki khata, a calculator and memory to run its business. Missing or inconsistent records can make payment reconciliation difficult, and a shopkeeper may have little evidence for how much inventory to buy. Network interruptions and unfamiliar interfaces can discourage digital record keeping. This is a plausible problem model supported by the project's source documents and contextual literature (Sections 11 and 13), not a claim that every shop operates identically.

| Stakeholder | Need | Hisab response |
|---|---|---|
| Shop owner/operator | Reliable cash, digital and credit sales and stock records | Offline workflows, immediate local save, ledger-based balances |
| Authorized employee | Access to the tasks assigned by the shop owner | Individual employee permissions for the current shop (§4.2) |
| Customer | Correct dues and payment history | Transaction history and corrections, not a hidden blacklist |
| Researcher | Inspectable methods and repeatable evaluation | Open code, data cards, scripts, fixed protocols and archived versions |
| Developer | Maintainable low-resource implementation | Native Android, modular backend, shared business semantics |

### 1.2 Objectives and success boundaries

**D-A2 · Approved by the project owner on 14 December 2026.** The first release will aim to support a pilot in real Bangladeshi shops. The project includes reproducible evaluation of all five research questions and a planned SoftwareX submission based on the archived release. Commercial rollout is outside this release. D-L1 keeps pilot readiness as a software goal while removing any dependency on operating shops for forecasting and cart research. Use SoftwareX as the primary publication target. Reuse the same implementation and verified evidence for any CSE 3200 report. Apply the $0 limit and submission conditions in §22 (D-M4–5).

- Deliver complete daily retail workflows without continuous internet: products, sales, stock, customers, baki, payments and transaction history.
- Provide Bangla and English for every user-facing string; support natural retail text queries in Bangla/Banglish without relying on external inference.
- Ensure confirmed financial history is never silently rewritten; correct it through traceable reversals.
- Synchronize reliably across intermittent connections and devices; aim for zero lost confirmed transactions in defined tests.
- Compare simple forecasting techniques on future-held-out sales and recommend quantities using transparent arithmetic.
- Suggest products commonly purchased together at checkout; avoid unsupported guesses.
- Evaluate reliability, resource consumption, language understanding, forecasting and suggestions; release the methods and evidence for independent reuse.

## 2. Source reconciliation and scope authority

**D-A1 · Approved by the project owner on 14 December 2026.** Build HISAB from scratch as a native Android application using Kotlin, Jetpack Compose and Room. The backend uses TypeScript, Fastify and PostgreSQL. Offline retail operations, typed Bangla/Banglish queries and lightweight on-device decision support define the starting scope.

The PRD, Phase Guide and Research Plan in Appendices A–C provide the basis for the rebuild. Appendix D preserves the earlier prototype for historical reference only. The following table identifies where the working specification defines each part of the build. Section 21 records the approved decisions and lists the evidence still needed.

| Area | Direction for the rebuild | Details |
|---|---|---|
| Android and server | Native Android client with local persistence and a modular backend | §4 |
| Sales, stock and baki | Append-only ledgers and linked corrections that reverse all effects of a credit sale together | §§3, 5 |
| Synchronization | Persistent outbox, push and pull, revision checks and failure tests | §§6, 16.1 |
| Interaction | Bangla-first bilingual interface. Ask Hisab answers typed questions and prefills transaction forms from typed requests (D-A3.1, D-H2). | §§7, 10 |
| Existing baki | Shopkeepers manually enter customer opening balances. Ledger scanning and handwriting recognition are deferred beyond v1 (D-A3.2). | §§3, 5 |
| Customer repayment history | Show factual repayment insights from the current shop’s ledger. Exclude trust scores and risk labels (D-A3.10). | §§3, 5, 18, 20 |
| Product trends | Identify fast-selling, slow-selling, rising and declining products offline using only the current shop's history. Switch between 7-day and 28-day comparisons (D-A3.11–12). | §§3, 8, 18 |
| Customer receipts | Generate offline PDF receipts in Bangla or English for confirmed cash sales, digital sales, credit sales and baki repayments. Support saving and sharing through Android (D-A3.3). | §§3, 10, 18 |
| Payment methods | Record cash, bKash, Nagad, Rocket, bank transfers and other digital payments manually. Combine multiple methods in one sale and optionally leave the unpaid portion on baki (D-A3.13, D-D3). | §§3, 5, 18 |
| Business reports | Explore sales, inventory, inventory losses, outstanding baki and received payments by date range. Generate, save and share offline PDFs in Bangla or English (D-A3.4). | §§3, 10, 18 |
| Cashbook | One cashbook per shop tracks opening cash, automatic cash receipts, categorized manual income and expenses, running cash and closing cash (D-A3.5). | §§3, 5–6, 18 |
| Profit reporting | Use moving weighted average cost for each product. Show gross profit, estimated operating profit, margins and product-level gross profit. Flag missing costs and label stock shortfall estimates separately (D-A3.6–7, D-E3.3). | §§3, 5, 18 |
| Expiry reminders | Record optional batch expiry dates, review alerts offline and resolve them manually. The shop's default reminders are 30, 7 and 1 day before expiry, with optional per-product schedules (D-A3.8–9). | §§3, 5–6, 18 |
| Decision support | On-device demand estimates, reorder guidance and complementary items from the shop's sales | §§8–9 |
| Protection and recovery | Shop isolation, protected local storage, secure sessions and independently restorable backups | §10 |
| Evaluation and delivery | Build and evaluate pilot-ready research software. Publish the approved research artifacts and archive v1.0.0 before writing the final SoftwareX manuscript. Reuse the evidence for any KUET CSE 3200 report (D-M4–5). | §§16–18, 21–22 |

**Outside the current v1 scope** are voice ASR, handwritten OCR, direct Bluetooth thermal printing, multiple cash or bank accounts, transfers between accounts, full financial statements, automatic batch quantity tracking and FEFO deduction, rule-based customer trust scoring, advanced forecasting governance, area-level trending, payment-provider integration and separate wallet balances, iOS support and Play Store deployment. Customer history and low-stock identification are core features. Recording a payment documents money received by the shop. HISAB does not transfer funds.

**V1 exclusions based on PRD §33.** OCR, handwritten OCR, customer-facing SMS, SMS transactions, USSD, cloud LLM chatbot, facial recognition, global blacklist, cross-shop reputation, deep learning for forecasting/recommendations, individual personalization, advanced ERP, full accounting, multi-branch enterprise management, payment gateway and blockchain. D-C3.6 narrows the original SMS exclusion to allow account security codes only (§4.1.6). D-A3.1 defers speech recognition beyond v1. Data-sharing extensions require independent consent and privacy review.

### 2.1 Source check for the rebuild

The four embedded texts reproduce their listed SHA-256 digests. For extraction, take the bytes after the opening marker's newline and before the closing marker. Remove the single separator LF after the source text for A and D only. Keep the final LF in B and C.

The local **Hisab-Final** working tree contains matching copies of all three documents in A–C after line-ending normalization. Its `DECISIONS.md` contains D001–D056. The reviewed copy includes local edits beyond commit `a23df4a` and has SHA-256 `e603f421df9e2d4c5d46eb5654c7924e8bb97e121c6e8bda8bd605c12688e22d` with LF endings. Section 2.2 explains how to review these entries for this rebuild. The separate repository behind D has not been authenticated from the report alone.

| Evidence recovered from Hisab-Final | Consequence for this specification |
|---|---|
| D026 supersedes the mapping approach in D023. D028 fixes the Android floor and planned low-end device. D029 describes the previous visual design. | Keep platform support, physical hardware actually tested and visual style as distinct decisions. The previous Step 88 protocol names a Galaxy A15 for development timing. That cannot establish a Tecno result. |
| D031–D035 and `docs/DATA_MODEL.md` document negative stock, per-line rounding, linked negative sales and the credit-sale schema. D038 groups the whole sale for push and pull. | Resolve checkout and reversal policy before implementing the ledger. Step 40 depends on customer and credit records originally scheduled at Steps 50–51 and 58. |
| D041–D044 allow advances and apply payments to the earliest recorded debt first. Appendix D rejects excess payments. Section 7 mentions due-date order. | D-D5 requires confirmation before recording an excess as an advance. D-D6.1 prioritizes the earliest due date and allows manual selection. D-D6.2 counts unpaid amounts as overdue from the next shop-local day. Test payments, reversals and concurrent devices together. |
| D039 describes one shared sequence. D045–D046 describe retries and status. D055 and `docs/BACKUP_AND_RESTORE.md` acknowledge that a restored server can leave removed sales on phones. | Test two transactions committing in reverse allocation order. Test a stale phone returning after a restore with both removed and unsent sales. |
| D047–D053 describe query language, forecasts and basket ranking. D052 explicitly identifies missing Ask UI and response text. | Include screen-level checks for all supported intents. Prior development scores and tuning choices provide no held-out evidence for this build. |
| D054–D056, `docs/SECURITY_CHECKLIST.md`, `docs/TEST_COVERAGE.md` and `CURRENT_PHASE.md` distinguish demo authentication and unverified work from deployment. | Persistent accounts, app locking, recovery, test results and pilot readiness each need evidence. The previous language freeze tooling does not establish a completed independent dataset. |

### 2.2 How to review earlier decisions

**D-B1 · Individual review.** The 56 entries in Hisab-Final are references. An earlier entry alone cannot settle a choice for this build. Keep the owner's approved decisions in force. If new evidence raises a choice outside the approved scope, explain the earlier approach and its consequences, recommend one option and ask the owner one question at a time. Record the selected rule in §21 and update the relevant requirements, examples, checks and roadmap. If an entry contains several independent choices, review them separately. If a choice is already settled, link it to the existing rule and skip the repeat question.

The index groups each earlier entry by its main subject. The last column points to the working sections or decision groups for review. A reference in this table carries no approval. Historical measurements and test claims still require fresh evidence.

| Earlier entries | Subject | Where to check the rebuild |
|---|---|---|
| D001, D002, D020 | Deriving baki and stock from ledger entries | §§3, 5 and D-D, D-E |
| D003, D004, D016, D017, D018 | Sync, duplicate operations, conflicts and offline IDs | §6 and D-F, D-G |
| D005, D006, D023, D026 | Technology and layer boundaries | D-A1 and §4. D026 revised D023 in the earlier project. |
| D007, D019, D032 | Money, quantity, rounding and time | §5 and D-D1, D-E1, D-G5 |
| D008, D049, D050, D051, D052 | Demand history, forecasting, evaluation and replenishment queries | §§7–8, 16.4 and D-E, D-H, D-I |
| D009, D010, D011, D014 | Languages, fonts, stable status codes and translated messages | §§4, 10 and D-H |
| D012, D053 | Basket counts, ranking and display | §§9, 16.5 and D-J |
| D013, D035, D036 | Build order, credit prerequisites and temporary sync deferral | D-A4.3 and P04–P08. Each confirmed business write includes its outbox record from the start. |
| D015, D027, D054 | Shop access, authentication and security review | §§6, 10 and D-C, D-G1 |
| D021, D033, D038 | Credit corrections, linked reversals and sale grouping | D-D3, D-D7–8, D-F1 and D-G3 |
| D022, D025, D028 | Android support and physical test devices | §§4, 16.2 and D-K1 |
| D024, D055 | Backup and recovery after sync | §10.3 and D-F7–8 |
| D029, D037, D042 | Visual design, checkout and customer screens | D-H1, D-D3 and §§3, 6. The temporary delay in queuing manual baki in D042 conflicts with §6. |
| D030, D034, D056 | Database setup, schema changes, shared fixtures and test coverage | §§4, 18 and D-G6, D-M3 |
| D031, D040 | Negative stock and physical counts | D-E2–3 and D-F9 |
| D039, D045, D046 | Pull order, retries, sync status and device testing | §§6, 16.1 and D-F, D-K |
| D041, D043, D044 | Baki entry types, payment allocation and concurrent reversals | §§5–6 and D-D4–10, D-F5 |
| D047, D048 | Language processing, answers and independent evaluation | D-A3.1, §§7, 16.3 and D-H, D-L3 |

### 2.3 Additional repository evidence

**D-B2 · Reviewed 15 December 2026.** The owner included all three additional projects as references. Section 21 records the outcomes of the individual reviews under §2.2. File paths below are relative to the named project. The review covers local source, documentation, tests and research artifacts. It establishes no match to the original repository behind Appendix D. No legacy application, server or full test suite was run.

| Local project | Git revision | Material examined |
|---|---|---|
| `Hisab-v2` | `fedacec` | Clean working tree. Expo mobile client, TypeScript domain package, Node HTTP and PostgreSQL server, tests, plans and research templates. |
| `System Project Hisab Temp/Hisab` | `6f2440d` | Includes local edits and untracked files, including the requirements and research folders. Expo Router, SQLite repositories, services and stores. |
| `System Project Hisab Temp/Hisab - Copy` | `3cd2e2a` | Includes local edits and untracked application screens and backend. The checkout at this commit alone would omit those files. |

**Hisab-v2.** The mobile entry point `apps/mobile/App.tsx` opens the local customer and baki flow and separates the Phase 4 preview. `apps/mobile/src/data/bootstrap.ts` creates a local shop ID without login. The server has separate registration and session routes in `server/src/routes/auth.ts`. Neither component demonstrates how an offline shop becomes a verified server account. D-C1 requires online registration and device enrollment before business use in this rebuild.

- **Ledger and sync.** `apps/mobile/src/data/eventStore.ts` can reconstruct balances from recorded events. Compare rebuilt totals with live totals after interruptions. `docs/DECISIONS.md` describes a late-commit gap in the sequence used by `server/src/routes/events.ts`. Test a lower sequence committing after a higher one has been read (D-F3, task 04.04). Sorting events locally cannot recover a record that the server never sends.
- **Baki and stock.** `packages/domain/src/commands.ts` accepts overpayment. `anomalies.ts` in the same folder flags negative balances, negative stock and suspected duplicate payments. A repeated request with the same ID and two genuine equal payments need distinct tests (D-D5, D-F2, D-F5). The inactivity flag in `attention.ts` cannot establish a missed due date. Use D-D6 and D-D10 for overdue measures.
- **Interface.** `docs/UI_SPEC.md` proposes a customer-facing view. `docs/TESTING_LOG.md` distinguishes interruption during typing from interruption after saving. D-H7 approves a protected customer view. D-H8 approves encrypted local drafts with authenticated recovery. Restoring a draft never posts a transaction.
- **Research.** Part 7 of `HISAB_V2_REBUILD_AND_RESEARCH_PLAN.md` asks eight questions. The companion execution plan records earlier answers. D-A1, D-A2 and D-A4 govern the platform, goal, staffing and schedule here. Use the D-K3 limits and D-L1 synthetic and licensed public sales data. Earlier estimates of four or five potential shops carry no recruitment commitment. Use the academic deliverables and confirmation rules in D-M5 and the sensitive-data controls in D-C and D-L. The earlier voice study falls outside D-A3.1. All six rows of `research/claims.csv` are marked TODO. Both rows of `research/literature/extraction.csv` still contain verification notes. Neither file supplies measured results for §18.2.

**Hisab.** `app/_layout.tsx` initializes a local database with development-only sample data. `docs/srs.md` §4.2 excludes cloud sync at that stage, while FR-5 and FR-30–34 describe offline storage and later sync. The rebuild follows §§4–6. FR-21–22 and UC-11–12 cover selling-price changes and a read-only history, adopted under D-G7. D-G3 separately preserves the original price of each sale. FR-27 and UC-13 describe shop profile editing, adopted and extended under D-G8.

- **Checkout.** `repositories/SQLiteSaleRepository.ts` groups the sale, items, stock, weekly totals and applicable baki in a local transaction. Its stock update clamps the result to zero. An isolated in-memory SQLite 3.50.4 check of that statement started with one unit and deducted one, two or five in separate runs. All returned zero. D-E3.1 requires a warning and explicit confirmation when a sale exceeds recorded stock. Preserve the full negative balance. Preserve the attempted quantity in the test and verify reconciliation across devices. `services/transactionService.ts` rejects overpayment, unlike Hisab-v2.
- **Recommendations.** `services/suggestionEngine.ts` uses weekly sales, exponential smoothing, Markov transitions and similarity between transition matrices. Similar demand patterns do not establish that two products were bought together. Compare forecast candidates under D-I3 and use actual baskets for §9. Prior constants carry no validation for this build.

**Hisab - Copy.** `app/_layout.tsx` opens `App.js`. `context/AuthContext.js` calls the account API and restores stored session state. `screens/HomeScreen.js` loads customers and products from the API and disables actions at zero stock. `screens/CustomerDetailScreen.js` updates the opening balance directly. The rebuild retains separate opening, credit, payment and reversal entries. D-C2.10 defines shared-phone use in this rebuild. Sections 4.1.8 and 4.1.9 define owner recovery with and without access to a verified contact.

- **Checkout and receipts.** `screens/PaymentScreen.js` computes change, saves item history via `utils/FileStorage.js` and offers PDF sharing. Lines 120–129 catch a failed history save and proceed to a success message. The rebuild requires durable local confirmation before success or a receipt. A later PDF failure must leave the sale intact. D-D11 adds optional cash tender and change display while retaining the exact allocation rule in D-D3.
- **Evidence limits.** `screens/SuggestionScreen.js` reads local sales history for Markov suggestions. This history alone cannot establish synchronized inventory or comparative accuracy. In both older Expo projects, the four Markdown files in each `research/` folder are empty. Earlier feature checklists, sample sales and UI previews provide no pilot or benchmark results.

## 3. Functional requirements and workflows

| ID | Module | Required behavior | Source |
|---|---|---|---|
| F01 | Product | Add, edit, search and deactivate products. Support names, aliases, predefined and custom units, per-product quantity precision, standard and product-specific conversions, selling price and optional purchase price. Show a read-only selling-price history with the old and new prices, date, time, responsible operator and optional reason. | PRD §7, D-E1.1–3, D-G7 |
| F02 | Sale | Support paid, credit, split and entirely free sales. Free items require explicit confirmation and a recorded reason. Require a customer for any unpaid amount. Round each line to the nearest poisha with ties away from zero. Offer optional cash received and show change. Require extra confirmation for unusually large entries and known stock shortages. Preserve original sale details and product links. Support linked full and partial customer returns separately from mistake corrections. | §8, D-A3.13, D-D1.1–3, D-D2.1, D-D3, D-D11, D-E3.1, D-E4.1–3, D-G3 |
| F03 | Stock | Allow an optional opening count. Distinguish uncounted stock from a confirmed zero. Accept a physical count or signed adjustment with a required correction reason. Retain movement history and display negative balances until resolved. Require owner review for shortages discovered when offline sales synchronize. Restore only resellable returns to available stock. | §9, D-E2.1–3, D-E3.1–2, D-E4.2 |
| F04 | Customer | Generate a unique customer ID offline. Support optional nicknames, phone numbers and private identification notes. Show matching customers for explicit selection and keep each history separate. | §10, §24, D-G2 |
| F05 | Baki/payment | Allow one active opening balance per customer per shop dated today or earlier, enter positive amounts for new credit and repayments, record cash or digital methods, allocate repayments by earliest due date or manual selection, confirm any excess as a customer advance, calculate outstanding balances, track optional due dates and mark unpaid amounts overdue from the next shop-local day, reverse mistakes and show one customer’s protected read-only ledger | §10, D-A3.2, D-D2.2, D-D4.1–3, D-D5, D-D6.1–2, D-D7, D-H7 |
| F06 | Offline | After online device and operator authorization, F01–F05, cashbook, receipts, reports including profitability, expiry reminders, repayment insights, product trends, supported queries and forecasting work locally. Offer the original operator authenticated recovery of encrypted local drafts (UC21, D-H8). No server round-trip to commit. | §11, D-A3.3–13, D-D3, D-C1, D-C2.10, D-C4.1–3 |
| F07 | Sync | One shared push endpoint for ordinary business writes, persistent queue, automatic retries with increasing delays, notice after five consecutive temporary failures, manual retry, deduplication, ordered pull, safe resync after missed deletions, recovery, automatic merging of independent edits, one effect for equivalent reversals and owner review for disputed fields, access changes, reused IDs with changed details and financial conflicts | §12, §25, §6, D-C4.4, D-F1–6 |
| F08 | Language | Bangla default, English switch, typed Bangla, Banglish and mixed-script questions and transaction requests, independent Ask Hisab reply language and digit choices, both input digit scripts, spelling and transliteration support, clarification for uncertain matches and editable forms requiring confirmation | §13–14, D-A3.1, D-H2, D-H4–5 |
| F09 | Forecast | Compare all eight methods in §8.2 and select one production default by the weighted development ranking in §8.4. Require at least 14 observed shop days, sales on at least 3 distinct days and sufficient history for the method. Look ahead 30 shop days for stockouts. | §§8.1–4, 15, 16.4, D-I1–6 |
| F10 | Reorder | Show demand, stock, supplier lead time, ordering interval, safety percentage, extra quantity and any increase required by the product’s minimum order or pack size. Identify the source of each time setting and the safety percentage. | §16, §8.3, D-E6.1–4, D-G4 |
| F11 | Cross-sell | Suggest items offline from the current cart and eligible purchases in the same shop over the last 90 shop days. Exclude entire sales above 30 distinct products from suggestion statistics. Apply all five evidence thresholds to raw counts, then sum recency-weighted confidence over distinct cart products. Show up to three confirmed in-stock suggestions with names, prices, single-tap add and dismissal for this sale. | §9, PRD §17, D-J1–4 |
| F12 | Protection | One owner per shop, multiple independent shops per owner account, online shop registration and enrollment of each new device, individual authentication, offline profile switching, six editable templates, per-employee controls for actions and sensitive information, individual four-digit app PINs, optional biometrics on personal devices, escalating delays for incorrect PINs, automatic app locking, online password verification for PIN resets, 90-day online sign-in limit, sync before sign-out with confirmation if work remains, tenant isolation, full local database encryption, secure transport, daily encrypted backups retained for 30 days, optional owner exports, two owner recovery methods, selective recovery, coordinated full restore and authenticated exit from the customer ledger view | §19–20, D-C1, D-C2.1–10, D-C3.1–11, D-C4.1–4, D-C5.1–5, D-C6.1–2, D-C7.1–2, D-F7–8, D-G1, D-H7 |
| F13 | Dashboard | Today's sales, outstanding baki, low-stock summary and quick actions using the shared HISAB theme | §§8.3, 10.1, D-E5, D-H1 |
| F14 | Research | Reproducible benchmarks, versioned datasets and release. Report the approved P95 checks separately from extreme workload measurements. | PRD §§26–34, §§16.2, 18.1, D-K3 |
| F15 | Customer receipts | Generate a PDF on the device after local confirmation of any sale, including a split sale, or a baki repayment. Regenerate sale receipts from original checkout details. Support individual shop profile visibility controls, Bangla and English, local saving and Android sharing. | D-A3.3, D-G3, D-G8 |
| F16 | Business reports | View interactive sales, inventory, inventory loss, outstanding baki and received-payment reports offline. Choose a day, week, month or custom date range. Use the shop’s configured week start, defaulting to Saturday. Show corrected sales on the original sale date and linked corrections in history on the day made. Generate, save and share a PDF in Bangla or English. | D-A3.4, D-D8, D-E2.3, D-H3 |
| F17 | Cashbook | Suggest the previous closing cash for an authorized operator to confirm or correct. Record differences separately with a required reason. Flag conflicting openings for the owner to resolve. Automatically include the cash portion of sales and cash repayments of baki, enter positive amounts for other income and expenses by category, and show running and closing cash. | D-A3.5, D-D2.2, D-D9.1–3 |
| F18 | Profit reporting | Use moving weighted average cost. Show gross profit, estimated operating profit after operating expenses and inventory losses, both margins and product-level gross profit. Flag missing costs, separate provisional estimates from confirmed results and show adjustments or pending review after late sync on screen and in PDFs. | D-A3.6, D-A3.7, D-E2.3, D-E3.3, D-F9 |
| F19 | Expiry reminders | Support optional batch expiry dates, configurable shop-wide reminders, per-product overrides, offline lists of expiring and expired batches, and manual resolution. | D-A3.8, D-A3.9 |
| F20 | Repayment insights | Show amount-weighted average repayment time, overdue frequency, last payment date, total credit received and total repaid for each customer within the current shop. | D-A3.10, D-D10.1–3 |
| F21 | Product trends | Compare the latest 7 or 28 days with the immediately preceding period of equal length. Show independent selling-speed and direction labels using comparable sales from this shop only. | §8.5, D-A3.11–12, D-I7 |
| F22 | Payment recording | Manually record cash, bKash, Nagad, Rocket, bank transfer or Other digital for a sale or baki repayment. Allow an optional digital transaction reference. Work offline without payment-provider verification. | D-A3.13 |
| F23 | Split checkout | Combine cash and digital payment amounts with optional baki in one offline sale. Require exact allocation of the sale total and save all effects atomically. | D-D3 |

### 3.1 Core use cases

**Independent shops (D-G1).** Each shop has exactly one owner. An owner can register additional shops online under the same account. When several shops are available, let the owner select one and clearly display its name during use. Keep inventory, customers, employees, settings, transactions, reports, sync and backups separate for each shop. Each shop operates independently. V1 excludes consolidated branch management.

**First use and return visits (D-C1, D-C3.1, D-C3.3, D-C3.6–7).** The owner registers online with a mobile number and enrolls the shop's first device. The owner can verify the mobile number by SMS. Registration requires no email address. The owner can add and verify an email address for later online sign-in. For an existing shop, the owner uses a verified sign-in identifier and password to sign in online. Enrolling an additional or replacement device also requires a one-time password (OTP). Before requesting it, the owner chooses SMS to the verified mobile number or email to a previously verified linked address, if available. Until setup succeeds, show the connection requirement and a retry action in the selected language. Keep business records and transaction entry unavailable on the unenrolled device. No provisional offline shop is created.

**Offline access (D-C4.1–2).** After setup, the owner can work offline for up to 30 days and each employee for up to 7 days from the last successful server authorization of that profile on that device. Reconnection triggers automatic revalidation and sync of authorized changes. If the offline limit has already passed, the operator must also authenticate locally after the server confirms access. Section 4.4 defines both steps.

**Forgotten owner password (D-C3.8).** Choose Forgot password, select SMS to the verified mobile number or email to the verified linked address, enter the recovery code and set a new password. If the owner has no verified email, offer SMS alone. A new or replacement phone still requires enrollment.

**Emergency owner recovery (D-C3.9).** During account setup, give the owner single-use emergency codes to save or print and keep private. If the owner later loses access to all verified contacts, they can use one saved code, verify a replacement mobile number and set a new password for the same account.

**Back up a shop (D-F7).** HISAB creates a daily encrypted backup in separate server-managed storage and retains it for 30 days. The shop owner can also export an encrypted copy to a location they choose. Show the backup time and the data it covers. See §10.3.

**Unlock a backup (D-C7.2).** Verify the shop owner's identity and enroll the replacement phone online. The owner can then unlock an encrypted shop backup through the server or with their separate backup recovery key. Keep that key separate from the single-use emergency codes for account recovery.

**Restore shop data (D-F8).** The verified owner can recover selected deleted records while keeping newer transactions, or restore the whole shop to a chosen backup. A full restore requires a fresh safety backup, explicit confirmation and coordinated resynchronization. Preserve unsent work for reconciliation (§10.3).

**Employee access (D-C2.1–9, D-C3.2, D-C3.4).** The owner creates an individual employee account, assigns a username unique within the shop and chooses one of the six templates in §4.2. Within each expandable category, the owner reviews which actions the employee can perform and which sensitive information they can see, then confirms the selection. The owner can later change that employee's permissions independently. Each workflow below is subject to the current operator's permissions. For example, an employee allowed to record sales can complete checkout even when the owner keeps purchase costs and profit private.

**Employee sign-in (D-C3.4–5).** Employees sign in online with their individual password and either their Shop ID and username or their verified linked mobile number. The shop owner must approve each employee's first sign-in on each device. The owner authenticates on the requesting phone or remotely on an authorized owner device, reviews the employee and device details, then approves or denies the request online. For example, when two cashiers share one shop phone, the owner approves each cashier separately. A cashier moving to a second phone needs approval for that phone too.

**Forgotten employee password (D-C3.10).** An employee with access to their verified personal mobile number can request a reset code by SMS. If they have no verified number or cannot reach it, they can request authorization from their shop owner. In both cases, the employee chooses their own new password.

**After a password reset (D-C3.11).** Sign the affected owner or employee out everywhere, including on the phone used for recovery. Ask that person to sign in online with the new password. Keep any saved work waiting to sync. Other operators on a shared phone retain their own access.

**Manage access (D-C4.3).** The owner can view the shop's authorized devices and each device's last successful connection. For an employee leaving the shop, revoke their access on all devices. For a change of assignment, remove their access on just one phone. For a lost shared phone, revoke the whole device. The owner can also temporarily suspend and reactivate an employee and review the access history (§4.5).

**Online sign-in (D-C6.1).** HISAB renews an active online session automatically. Every 90 days, even with daily use, sign in again with your account password to continue online work. Your offline time limits remain unchanged.

**Sign out (D-C6.2).** HISAB first tries to sync your pending transactions. If any remain, it warns you and asks whether to sign out anyway. You can cancel and stay signed in. If you confirm, HISAB keeps the remaining transactions on this phone for your next authorized sign-in.

**Unlock HISAB (D-C5.1–4).** Each owner and employee creates an individual four-digit app PIN. On a personal device, the operator can also enable Android biometric authentication and use the PIN if biometrics fail or are unavailable. After 5 consecutive incorrect PINs, wait 1 minute. After 10, wait 15 minutes. After 15, sign in online again. These limits apply only to the affected profile and preserve unsynced work.

**Forgot PIN (D-C5.5).** Connect to the internet, verify your own account password and choose a new four-digit app PIN. Employees can do this without asking the shop owner. Unsynced work and permissions stay intact.

**Automatic locking (D-C5.4).** HISAB locks after 30 minutes of inactivity on a personal device or 5 minutes on a shared device. Locking the phone locks HISAB immediately on either device.

**Switch operators (D-C2.10, D-C5.1–4).** On a shared shop phone, choose Switch profile, select an authorized profile and enter that operator's four-digit app PIN. Show the active operator before they confirm work. For example, a cashier can save a sale offline and hand the phone to a collector. After switching, the collector can receive a repayment under their own permissions. When the phone reconnects, the sale remains attributed to the cashier and the repayment to the collector.

**UC01 Paid sale.** Home → New Sale → choose products and quantities → view total → select cash or a digital method → optionally enter Cash received for cash or a transaction reference for digital payment → review and confirm. If Cash received is entered, show change immediately. For a ৳370 cash sale with ৳500 received, display ৳130 change. Leaving the field blank allows checkout without a change calculation. Validate active products, positive quantities and business rules. Persist sale, line items, outgoing movements and outbox events together. Display success only after local commit; decrement stock. No internet is required.

**Stock warning at checkout (D-E3.1).** For a product with counted stock, compare the total quantity leaving in this sale with the recorded quantity. If the sale would leave stock below zero, show the current stock, requested quantity and projected balance. Let the operator edit, cancel or explicitly confirm the shortage before saving. Recheck after edits. For example, selling five bottles with three recorded requires confirmation. On confirmation, record all five and show −2 bottles until the discrepancy is resolved. Apply the same rule offline.

**Offline sales conflict (D-E3.2).** If two phones each show one bottle and each records a sale of one while offline, keep both valid sales. After synchronization, both phones show −1 bottle. Flag the discrepancy for the shop owner to review. Show the owner both sales, their operators and the stock movements that explain the shortage. Reviewing the conflict leaves the recorded quantities and payments intact.

**UC02a Full credit sale.** Choose a customer and assign the entire sale to Baki. The confirmed sale must also generate a matching credit entry. Example: sell ৳500 on credit to Rahim; stock decreases by the items sold and Rahim's outstanding balance increases by ৳500. Failure must leave none of the related records half-written.

**UC02b Split sale.** At checkout, add each payment method and amount. Allow an optional reference on each digital payment. Show the amount paid and the remaining balance after each change. If the sale includes cash, calculate change against the cash portion only (§5.6). To leave a balance on baki, explicitly choose Baki and select a customer. Block confirmation if any amount is unallocated, allocations exceed the total or the credit portion lacks a customer. Confirm once for the whole sale. A later repayment is a separate transaction.

**UC02c Free items (D-D2.1).** Mark the specific items and quantities as free, enter a reason and explicitly confirm the giveaway. Allow free items alongside charged items or on their own. Keep paid and free quantities of the same product distinguishable. Preserve the catalog price. Save the reason with the sale and identify the free lines in transaction history. Canceling or leaving the reason blank must leave the sale uncommitted.

**Product units (D-E1.1).** When adding or editing a product, choose a common unit such as piece, packet, kilogram, gram, litre, bottle or dozen. If the shop uses a different unit, create it from the same screen and reuse it across products in that shop. Examples include carton, bundle, বাক্স and বস্তা. Show the selected unit alongside quantities in stock records, checkout, receipts and reports.

**Quantity precision (D-E1.2).** Suggest a maximum number of decimal places based on the selected unit. For example, suggest whole quantities for eggs sold by the piece and up to three decimal places for rice sold by kilogram. An operator authorized to add or edit the product can choose 0, 1, 2 or 3 decimal places for that product, including products with custom units. Changing one product’s setting leaves other products using that unit unchanged.

**Unit conversions (D-E1.3).** Choose a base stock unit for each product. Use standard conversions such as 1 kg = 1,000 g and 1 litre = 1,000 ml. For custom packaging, set the conversion for that product, such as 1 rice sack = 50 kg or 1 biscuit carton = 24 packets. Let the operator select an applicable purchase or sale unit and show its equivalent stock quantity before confirmation. A carton size set for one product has no effect on another product.

**Opening stock (D-E2.1).** An authorized operator can enter the initial count when creating a product or leave it blank and count later. A blank field keeps the label “Stock not counted yet” until a physical count is confirmed. Entering zero confirms that no stock was found. Show the count status on Home, in Stock, in inventory reports and in Ask Hisab.

**UC03 Restock/stock correction.** Open Stock and choose a product. For a delivery, enter the quantity received through Add Stock. For a correction, an authorized operator can enter the actual shelf count or the signed change. Show the previous quantity, change and resulting stock before confirmation. Require a reason in either correction mode. Keep the complete movement history, including the responsible operator. Record known damage or loss separately as a negative movement.

**Inventory loss (D-E2.3).** An authorized operator selects a product, enters the quantity removed and records the reason as damage, expiry, theft, spoilage or other loss. Confirm once to reduce stock and record the loss together. Resolving an expiry reminder alone leaves stock and profit unchanged.

**Choosing a customer (D-G2).** Search within the active shop by name, nickname or optional phone number. Show matching customers before selection. For example, three separate customers named Rahim may be identified as “Tea stall owner”, “School teacher” and “Mosque Road”. Show authorized identification details and a distinct customer ID when names alone are insufficient. A customer without a phone, nickname or note remains selectable by ID.

For baki sales, opening balances, credit, repayments and other customer-linked actions, require the operator to choose the intended record. Show the selected identity for confirmation. Never default to the first matching name. If the operator cannot distinguish candidates, allow cancellation without a ledger change. Show existing matches during customer creation so the operator can deliberately select an existing record or create another person with the same name.

**UC04a Existing baki.** Select or create a customer → Opening balance → manually enter the amount owed from the paper ledger → keep today’s date or select an earlier effective date → add a repayment due date if known or leave it blank → review the customer, amount and dates → Confirm. Save the opening entry and its sync event together, even offline. Label it as an opening balance in the customer's history and show its effective date. If this customer already has an active opening balance in the shop, show it and block a second opening. For mistakes, direct the operator to the authorized linked correction workflow. Record subsequent credit through Add Baki. No ledger photograph is required or processed.

**UC04b Credit and repayment.** Customer → Add Baki or Receive Payment → enter a positive amount. For credit, enter an optional due date. The customer has the entire due date to pay. Any remaining unpaid amount becomes overdue when the next calendar day begins in the shop’s timezone. For repayment, select cash or a digital method and optionally enter a digital transaction reference. Review how much will go to each debt. Keep the earliest-due-first allocation or select the debt to pay first and review the updated amounts before confirming. For example, enter ৳500 as credit, ৳200 as a repayment and ৳100 as credit. HISAB applies the signs and shows ৳400 outstanding. Reject zero or negative input and offer guidance on correcting an earlier entry (§5.1).

**UC04c Excess repayment (D-D5).** When a repayment exceeds the selected customer’s outstanding baki, warn the operator and show the amount received, the portion settling debt and the proposed advance. Require explicit confirmation of the split before saving. Allow editing or cancellation without posting anything. For example, if Rahim owes ৳500 and pays ৳700, confirmation clears the ৳500 debt and records ৳200 held for Rahim. Show ৳0 outstanding and ৳200 in advance.

**UC05 Reverse a transaction.** Open History, select the transaction and choose Reverse/Correct. For a partly or fully repaid credit sale, show the unpaid amount to cancel and the amount already repaid toward this sale. Require the authorized operator to select **Record refund** or **Keep as customer advance** and explicitly confirm the choice. Show the resulting cash and customer balances before confirmation. Canceling leaves all records unchanged.

Reverse the sale, checkout allocations, stock movements, cost allocation and related baki together with the confirmed refund or advance (§5.6). Keep the original sale and repayment history, link the reversal and prevent repeated reversals.

**UC05b Customer returns (D-E4.1–3).** Open the original sale in History and choose Return items. Select all remaining items for a full return or choose the lines and quantities being returned. For each line, split the returned quantity between resellable and damaged items. Show the quantities already returned, remaining eligible quantities, stock effect and calculated adjustment before confirmation. Preserve the original sale and show each linked return in its history. Use Reverse/Correct for a mistaken sale.

For example, a customer buys five packets for ৳200 and returns two the following day. The return records two packets and an ৳80 adjustment at the original ৳40 price. Three packets worth ৳120 remain eligible for return. If one returned packet is resellable and one is damaged, add one to sellable stock and record one linked damage loss automatically. The return amount remains ৳80.

**Return settlement (D-E4.3).** Apply the return amount to the original sale’s remaining baki first. Show the debt reduction and any amount owed back to the customer. If money remains, require an explicit choice and confirmation of **Record refund** or **Keep as customer advance**. An advance requires an identified customer. For an anonymous sale, offer a refund. Canceling before confirmation leaves all records unchanged.

For example, Rahim pays ৳800 on a ৳1,000 sale and returns ৳350 of goods. Clear the ৳200 still owed on that sale. Record either a ৳150 refund or a ৳150 advance for Rahim after confirmation. The original sale and payment history remain visible.

**UC06 Ask Hisab (D-H2, D-H4–5).** Choose a reply language mode and digit script independently in Ask Hisab settings. Type a question or a transaction request. Answer supported questions locally without changing records. For a recognized sale, credit or repayment request, open the ordinary editable form with the recognized fields filled in. Show that the transaction is still unsaved. Resolve unambiguous questions automatically. When a name, product variant or request is uncertain, ask for clarification before displaying individual figures. For customer-linked transactions, show authorized matches and require explicit customer selection under D-G2, even for a single suggested match. The operator reviews the details, supplies missing fields and explicitly confirms in the form. Canceling leaves the transaction unrecorded. See §§7.1–2.

**UC07 Reorder.** Review the shortfall, available history and suggested purchase in units or packs. If history is insufficient, show the observed days, distinct days with sales and what is still needed before recommending a quantity (D-I1). Explain any increase due to a minimum order or whole packs. The merchant decides whether to buy. HISAB never places an order automatically.

**UC08 Complementary item suggestion.** When a product enters the cart, use eligible purchases from the active shop on this device (D-J1, §9). Only offer an item when at least one distinct cart product meets all five D-J2 thresholds with it. Allow the operator to add or dismiss a suggestion. Recalculate the D-J3 ranking on each cart change, including a removal or a quantity edit. Use the entire cart even when search hides some products. Show up to three eligible suggestions above the checkout controls with their names and selling prices (D-J4). Only an explicit add tap changes the cart. Dismissing a product hides it for the rest of this sale. Checkout remains usable while suggestions load or if they fail.

**Review pending transactions (D-C4.4).** After a suspension or revocation, the owner opens a separate review queue. Each transaction shows the original operator, device, recorded date and time, details and total. The owner can approve or reject one transaction or select several for approval together. Each rejection requires a reason. See §6.4.

**UC09 Sync and recovery.** Complete tasks offline, reconnect, upload pending events and retrieve remote changes. After five consecutive temporary failures, show that automatic retries continue and offer Retry now (D-F3). App termination or repeated network request must not lose or duplicate a locally confirmed transaction. Merge independent edits automatically. If two devices set the same field to different values, keep both proposals visible to the owner for resolution (D-F4). Show when a duplicate reversal has been resolved automatically. Send conflicting repayments, returns and uncertain reversals to the owner for review (D-F5). If deletion history has expired, show that a full resync is needed. Protect unsent work during the refresh and surface any conflicts afterward (D-F6).

**UC10 Customer receipt.** From the confirmation screen or transaction history, open Receipt → choose Bangla or English → Save or Share. Generate the PDF from the locally committed record without waiting for synchronization. Issue one receipt per sale. Show the sale total, each amount paid by method, total paid and any new baki from this sale. When the operator entered Cash received, also show the amount tendered and change due on the receipt, including regenerated copies. Omit both fields when no tender was entered. A repayment receipt shows the full amount received, method, amount applied to baki and any advance separately. Label digital receipts as recorded by the shop, without implying provider verification. An opening balance is ineligible for a payment receipt.

Use the original transaction reference, shop, date, time and amount. Apply the shop’s profile visibility choices to both sale and repayment receipts (D-G8, §10.1.1). For sales, include the items, quantities, unit prices and line totals from the sale. Show each free item with its quantity, a Free label and a zero line total. For an entirely free sale, show a zero total with no payment method or debt. Regenerate a sale receipt from the original product names, unit labels, quantities, prices and checkout allocations even after the catalog changes (D-G3). If the device knows a transaction has been reversed, mark any newly generated copy as reversed. Previously exported files remain unchanged.

**UC11 Business reports.** Open Reports → choose a report and period → review the summary and underlying entries → optionally choose a PDF language and save or share. Changing the period refreshes the report from the local ledger. Show the selected business dates and actual start and end times in the shop timezone. Include both selected business dates. Use the same boundaries for business totals in Ask Hisab and the dashboard (D-G5, D-H3). In shop settings, choose the first weekday for reports. The default week runs from Saturday through Friday.

| Report | What the selected dates mean |
|---|---|
| Sales | Count each sale once. Break down its value by cash, each digital method and the amount added to baki. These portions must sum to total sales. Show customer returns separately with their original sale references and adjustment amounts. Exclude opening balances and baki repayments. |
| Inventory | Show each product's opening quantity, movements during the period and closing quantity in its own unit. Include earlier movements when calculating opening stock. Mark quantities for dates before the first confirmed count as uncounted. Keep recorded movements visible. |
| Outstanding baki | Show the amount owed per customer at the end of the selected period, including earlier unpaid debts. Include opening debts from their effective dates. Keep unpaid opening balances without a due date in outstanding totals and exclude them from overdue totals (D-D4.1–2). Show how opening balances, credits, repayments and corrections affected the amount owed. |
| Received payments | Show receipts by payment method for the period, separating the amount applied to baki from advances received. Keep them separate from checkout payments so collecting an old debt never increases reported sales. |
| Inventory losses | Show the date, product, quantity, unit and reason for each confirmed loss. Show authorized viewers the cost of each loss and totals by product and reason. Apply §4.2 valuation and export permissions. Flag missing costs. |
| Profit | Show the period's sales, cost of goods sold, gross profit, recorded operating expenses, inventory losses, estimated operating profit and margins. Open a product to inspect its sales, costs, gross profit and gross margin. Apply §5.3 to the screen and exported PDF. |

**D-D8 · Correction dates.** Keep both views. In transaction history, preserve the original sale and show the linked correction on the day the operator made it. Retain the timestamp and responsible operator for each event. In corrected sales reports, apply a reversal of a mistaken sale to the original sale’s business date (D-G5). Apply it once even when the report covers both days. Use the same corrected totals in sales summaries, the dashboard, Ask Hisab and newly generated report PDFs. A later correction leaves previously exported files unchanged.

For example, a mistaken ৳1,000 sale on 10 December reversed on 15 December contributes ৳0 to corrected sales for 10 December, 15 December and the combined period. The 15 December history still shows the linked reversal. Keep actual cash movements on the dates they occurred. Use the dedicated return workflow in UC05b for a genuine customer return. Preserve both the sale and return dates.

Identify the local data cutoff and sync status so an offline report does not imply that all other devices have synced. For an ongoing period, calculate balances through the cutoff.

**UC12 Cashbook (ক্যাশবুক).** For the first opening, enter the shop's starting cash. Use the configured start of the shop’s business day (D-G5) for cash openings and closings. On the next business day, review the previous closing cash. Confirm it if the count matches. Otherwise, enter the actual amount, review the shortage or surplus and give a reason before confirming. Only an operator authorized to record opening cash may complete this step. If offline devices submit different openings for the same shop and day, show the conflict. The shop owner reviews the amounts, operators and recorded reasons and selects the correct submission. Post the cash portion of each sale and the full amount of each cash repayment including any confirmed advance once, linked to the original transaction. Digital portions, unpaid baki, opening customer debts and stock adjustments have no physical cash effect.

For other cash movements, select Income or Expense → choose a category → enter a positive amount → confirm. If the amount is zero or negative, follow the correction guidance in §5.1. For example, record rent and transport as expenses. Review the running balance after each entry and the calculated closing cash for the day. If a cash sale or payment was entered incorrectly, correct it at its source. Correct a manual entry through a linked reversal.

**UC13 Profit report.** Open Reports → Profit → choose a period. Review the calculation and inspect the products contributing to it. Show inventory losses separately. If a cost is unknown, identify the affected products, sale lines and stock losses. Keep confirmed sales visible. Never substitute zero for a missing cost. If a sale exceeded recorded stock, show any provisional gross profit separately, identify the quantity with unverified cost and keep confirmed profit marked incomplete until reconciliation (§5.3.1).

**UC14 Expiry reminders.** Set the reminder days in shop settings. Products inherit these settings unless the shopkeeper chooses a custom schedule on the product screen. Show the active schedule and offer “Use shop settings” to remove an override.

When recording opening stock or a restock, the shopkeeper can enter a separate expiry date for each batch. Leaving the date blank allows the stock entry to proceed without an alert. Under Stock → Expiry, review expiring and expired batches by product, batch reference and date. Check the shelf and mark each alert resolved manually. If goods are discarded, record the actual quantity removed separately through the stock loss workflow.

**UC15 Customer repayment history.** Open Baki → select a customer → review their outstanding balance, overdue amount and five repayment insights. Open the underlying entries to check the figures. For average repayment time, show the amount and elapsed days for each confirmed repayment applied to debt, including installments on debts that still have a balance. For overdue frequency, show how many debts missed their deadlines out of all debts with deadlines that have passed. Include debts settled late and those still overdue. Present dates, amounts and counts in the selected language. Keep credit decisions with the shopkeeper. HISAB assigns no trust score, risk label or automatic credit limit.

**UC16 Product trends (D-I7).** Open Product Trends → choose 7 days or 28 days → select a product. Show both date ranges, quantities sold, unit and gaps in stock availability. Show selling speed and direction separately. Explain any missing label and retain the recorded figures (§8.5). Switching periods updates the comparison for the same product offline in Bangla or English. Custom ranges remain available in Business Reports (UC11).

**UC17 Record a digital payment.** At checkout or when receiving a baki repayment, select bKash, Nagad, Rocket, Bank transfer or Other digital. Enter the external transaction reference if available. Review the amount and method, then confirm. HISAB records what the shopkeeper reports. It does not initiate, verify or reverse transfers with a provider. Correcting a record changes only the shop ledger.

**UC18 Selling-price history (D-G7).** Open Stock → select a product → Price history. Highlight the current selling price and show each change with the previous and new prices, pricing unit, shop-local date and time, responsible operator and reason if entered. Display pending offline changes separately from accepted changes. The shop owner and employees authorized to view this history can read it offline under §4.2. Viewing history grants no permission to change prices.

An authorized operator can edit the product’s selling price, optionally enter a reason and confirm. Save a new entry for every actual price change, even if there were no sales between changes. Changing ৳80 to ৳90 and then to ৳100 produces two entries. Canceling or saving an unchanged price produces none. Correct a mistake through a new price change. Keep the original history read-only. Existing sales and receipts retain their recorded prices under D-G3.

**UC19 Shop profile (D-G8).** The owner opens More → Settings → Shop profile for the active shop. Edit the shop name, business phone, address, owner display name, logo and business category, and optionally add a receipt footer. Give each field its own receipt visibility switch. Preview sale and repayment receipts in Bangla or English before saving. Canceling leaves the profile unchanged. Confirming an edit updates only the selected shop.

The business phone and owner display name are public-facing profile details. Editing them never changes sign-in credentials, verified recovery contacts, ownership or permissions. Never fill a blank receipt field from the account’s sign-in details. Profile display settings cannot hide transaction amounts, dates, references, payment breakdowns or reversal notices.

**UC20 Show Customer (D-H7).** An operator authorized to view the customer’s ledger opens Baki, confirms the intended customer under D-G2 and selects Show Customer. Show only that customer’s read-only ledger for the active shop. Use large, high-contrast text for the outstanding balance, dated transactions, repayments and the running balance after each entry. Identify linked corrections and distinguish an advance from outstanding debt. Support Bangla and English offline.

Hide other customers, private notes, repayment insights, purchase costs, profit, settings and all transaction controls. The customer can scroll the selected ledger. They cannot change customers, use search or Ask Hisab, edit, reverse, export or share records. When the operator takes the phone back, require authentication before returning to any staff screen (§4.3.1).

**UC21 Recover an unfinished transaction (D-H8).** As the operator fills in a transaction form, automatically save the selected customer, products, quantities, entered amounts and other unfinished fields in encrypted storage on that phone. Preserve edits to prefilled values. An interruption can occur without a final close event, so save during entry. A draft has no effect on stock, balances, cash, receipts, reports or sync.

On reopening, require authentication as the original operator and check current access to the original shop and action (§§4.3–4.4). Only then offer **Resume** or **Discard** for an uncommitted draft. Discard deletes that draft. Resume opens the last saved input for review. Recheck customers, products, prices, stock, balances, permissions and applicable warnings against current data. Show changes and require explicit confirmation through the normal form. Never submit on recovery.

If the local save succeeded before the interruption, use the existing transaction and its sync status. Never offer it as unfinished, even if the phone stopped before showing success or receiving server acknowledgment (§6.1).

### 3.2 Illustrative end-to-end ledger

The following is a constructed example, not pilot data. Begin with 10 bottles of cola and 20 bread packs; sell two cola bottles at ৳40 and one bread pack at ৳50 on credit to Rahim. Record repayment ৳50 and restock three cola bottles.

| Event | Cola stock | Bread stock | Rahim baki |
|---|---:|---:|---:|
| Opening stock | 10 | 20 | ৳0 |
| Credit sale (2×40 + 50) | 8 | 19 | ৳130 |
| Payment | 8 | 19 | ৳80 |
| Restock | 11 | 19 | ৳80 |

Daily sales remain ৳130 before reversals, cash collected from the debt is ৳50. Do not count the repayment as a second sale.

**Cashbook example.** With ৳500 opening cash, Rahim's ৳130 credit sale leaves cash at ৳500. His ৳50 cash repayment brings it to ৳550. A separate ৳100 cash sale, ৳20 other cash income and ৳40 transport expense bring closing cash to ৳630. Sales total ৳230 and Rahim owes ৳80. The cash balance alone cannot establish profit.

**Reversal example (D-D7).** In a separate run, reverse Rahim’s credit sale after the restock and the cashbook entries above. Cancel the remaining ৳80 owed, restore two cola bottles and one bread pack, and reverse the original cost allocation. Stock becomes 13 cola bottles and 20 bread packs. Net sales across the example fall to ৳100. The original ৳50 repayment remains in history. Recording a ৳50 cash refund brings cash from ৳630 to ৳580 and leaves no advance. Retaining ৳50 as an advance leaves cash at ৳630. Rahim owes ৳0 in either case.

**Profit example before reversal.** For the original ৳230 of sales, assume the goods sold cost ৳150 and the ৳40 transport charge was an operating expense. Gross profit is ৳80 (34.78% of sales). Estimated operating profit is ৳40 (17.39%). The ৳50 repayment, ৳500 opening cash and ৳20 of other cash income are excluded from the sales-based calculation.

**Digital payment example.** Start a separate example with ৳500 physical cash and ৳130 owed by Rahim. Record a ৳100 sale paid by bKash and a ৳50 repayment from Rahim via Nagad. The sales report shows ৳100, the repayment report shows ৳50, Rahim owes ৳80 and the cashbook still shows ৳500.

**Split checkout example.** For one ৳1,000 sale, record ৳400 cash, ৳300 bKash and ৳300 baki for Rahim. The receipt shows ৳700 paid and ৳300 added to baki. Sales increase by ৳1,000, physical cash by ৳400 and Rahim's outstanding debt by ৳300. The sale creates one basket and one set of stock movements. Collecting that ৳300 later reduces baki without increasing sales.

## 4. Architecture and implementation stack

```mermaid
flowchart TB
  U[Shopkeeper or employee] --> UI[Compose screens / Bangla and English]
  UI --> D[Domain use cases and invariants]
  D --> R[(Room / local ledger)]
  D --> L[On-device query and decision engines]
  L --> R
  D --> O[(Persistent outbox)]
  O --> W[Connectivity-aware WorkManager]
  W <-->|Authenticated HTTPS push/pull| B[Fastify modular backend]
  B --> P[(PostgreSQL / shop-scoped records)]
  R --> UI
```

The local database serves the UI. Domain changes and their outbox records are committed atomically. WorkManager handles network-dependent reconciliation outside the critical sale path. Server validation is still authoritative for authorization and sync conflict decisions. Local saved and server synchronized are distinct states, not interchangeable promises.

| Layer | Technology for the native build | Responsibility |
|---|---|---|
| Android UI | Kotlin + Jetpack Compose + Material Design 3 | Use a shared HISAB theme for onboarding and daily work, including bilingual text, accessible controls and clear confirmation states (D-H1). |
| Domain | Kotlin functions/use cases | Calculations, validation, ledger invariants and intelligence |
| Data | Room, DataStore, network adapter | Persistence, settings, outbox and repositories |
| Background | WorkManager | Persistent, connectivity-aware retry/sync |
| Key protection | Android Keystore | Protect the device-specific key for full local database encryption (§10.2) and sensitive session material. |
| Server | TypeScript + Fastify | Authenticated API, validation and business rules |
| Server storage | PostgreSQL | Durable shop-scoped transactions, processed-event log, change stream |
| Research | Separate scripts/configuration under `/research` | Benchmarking, evaluation, reproducibility |

Three Android layers `ui/`, `domain/`, `data/`; server `domain/` and `modules/<name>/`. Prefer shared conceptual shapes and only introduce mappings at real boundaries. No microservices or heavyweight dependency stack. Use the same fixtures to check Kotlin and TypeScript rules, not a claim that code is literally shared.

**Database upgrades (D-G6).** Version the Android and server schemas from the first release. Preserve existing records, relationships, encrypted local data and pending operations through every supported upgrade. Never reset a production database to recover from a missing or failed migration.

- **Android.** Commit exported Room schemas from version one. Generate migrations for simple changes that preserve existing values and relationships. Write explicit migrations for complex changes such as splitting a payment into linked allocations, converting units or transforming queued operations. Review the resulting schema and data in both cases.
- **PostgreSQL.** Apply numbered, version-controlled SQL migrations in order. Record each completed version in the same transaction as its changes. A failed step must leave the prior version intact. Repeating the upgrade skips completed versions.
- **Verification.** Test fresh installation and upgrades from supported earlier versions in continuous integration. Check shop boundaries, keys, constraints, indexes and totals against the expected schema and records. Preserve original operation IDs, operators, dependencies, sync cursors and pending reviews. After an interruption, resume safely without marking an unfinished step complete. See §18.1.

Repository layout: `android/`, `server/`, `research/`, `docs/`, `scripts/`, `.github/`, README, LICENSE, CONTRIBUTING and CHANGELOG. Server modules: auth, shops, products, customers, sales, inventory, baki, cashbook, sync. Proposed dependency versions must be locked and recorded at release; avoid choosing untested versions in this report.

**Hosting and environments (D-M3).** Deploy the TypeScript and Fastify API on managed application hosting with managed PostgreSQL for the research release. Keep development, test and release environments separate. Give each its own configuration, credentials, database, backup destinations and service endpoints. Keep secrets out of source control, logs and the APK. Use HTTPS for client connections to the hosted API and encrypted database connections. Run failure tests against isolated test services. Apply the $0 limit in D-M4. Run development and isolated tests locally on available equipment.

**Research demo at $0 (D-M4).** Plan one [Render Free web service](https://render.com/docs/free) for Fastify on its [included subdomain](https://render.com/docs/web-services) and one [Neon Free PostgreSQL project](https://neon.com/pricing). Use fictional shop records only. Keep research participants’ details and private evaluation material off the demo. Check these limits again at deployment.

- Render currently allows 750 free instance hours per workspace per month. After 15 idle minutes the service sleeps and can take about a minute to wake. Its local files are temporary. Its free PostgreSQL databases expire after 30 days, so use Neon for persistent records.
- Neon currently lists 100 compute-unit hours monthly, 1 GB of database storage and 5 GB of public transfer per free project. Measure actual usage, including synchronization, exports and backup traffic. Recheck quotas before each study or demonstration.
- Use free accounts without a payment method, billable overages, automatic upgrades or expiring paid trials. If a service requires billing or approaches a quota, pause the affected demo and publish its status. Maintain the public instructions and reproducible local setup independently. Never promise continuous service or use this host for operating shops.

Keep setup reproducible for self-hosting. Document dependencies, configuration keys with placeholders, migrations, HTTPS setup, backup and restore, the Android endpoint configuration and a smoke test using fictional data. Check enrollment, offline save and later sync on a fresh deployment. Keep the offline behavior in §§4.1–4.4 unchanged.

**Application identity (D-M1).** Use **HISAB** as the English display name and **হিসাব** as the Bangla display name. Set the release Android application ID to `io.github.mayerdoacoder.hisab`. Use that same ID in both languages. The ID is selected for this rebuild. Availability and registration remain unverified. Check the release artifact, distribution account and naming risks before publication (§§19, 22).

**Android support (D-K1).** Set minSdk to 26 (Android 8.0). The source PRD uses compileSdk and targetSdk 36 as its baseline. Check applicable platform requirements before release. Test compatibility on API 26 separately from the physical performance benchmarks (§16.2).

**Low-end benchmark phone (D-K1).** Use the Tecno Spark Go 2 with 3 GB RAM and 64 GB storage as the preferred reference. If unavailable, use the Infinix Smart 10 with 3 GB/64 GB, followed by the Redmi A5 with 3 GB/64 GB if the first alternative is also unavailable. Record the actual model, variant and reason for any substitution. Compare the chosen phone with one mid-range and one modern physical phone.

Hisab-Final D028 describes the intended Tecno configuration as Android 15, Unisoc T7250, eMMC 5.1 and a 6.67-inch 720×1600 display. Verify the hardware and software of each test unit independently. A device listed in the plan is not evidence of access or completed testing. Attribute all results to the device actually measured.

### 4.1 Online enrollment and offline operation

**D-C1 · Approved.** The server must confirm the shop and authorize the device before business use. Keep setup incomplete until the device has saved the confirmed enrollment and completed any required initial retrieval. If the connection drops after the server accepts registration, retry against the same shop without creating a duplicate. For a replacement device, apply the recovery rules in §10.3. Restoring local data alone cannot authorize a new device.

After setup, normal restarts and temporary loss of connectivity do not require fresh enrollment. Local access remains subject to the operator's permissions and the offline session policy. WorkManager resumes authenticated synchronization independently of checkout.

#### 4.1.1 Owner sign-in identifiers

**D-C3.1 · Approved.** A mobile number is the required primary identifier for a shop owner. Once verified, it can be used for online sign-in. An owner may also link an email address. Only a verified linked email can serve as an alternative sign-in identifier. Skipping email or leaving verification unfinished must preserve access through the verified mobile number.

Both identifiers resolve to the same owner account and the same set of owned shops. Each shop retains its own transaction history. Linking email creates no additional user, shop or device enrollment. Both sign-in routes use the same authentication rules in §4.1.3. Both verified contacts are eligible for owner password recovery under §4.1.8.

#### 4.1.2 Employee sign-in identifiers

**D-C3.2 · Approved.** The shop owner creates each employee account. For online sign-in, the employee enters the Shop ID and their assigned username. Two shops may use the same username for different people. No personal phone number, email address or personal device is required. An employee can complete initial online authorization on a shared shop phone and subsequently switch profiles offline under §4.3.

An employee may link a personal mobile number to their account. Once verified, the number provides an alternative to entering the Shop ID and username. The original sign-in option remains available. Both routes must authenticate the same employee and preserve their shop membership, permissions and transaction history. If a number could identify more than one account, resolve the intended account before granting access. The sign-in identifier alone cannot authorize shop access.

#### 4.1.3 Owner online authentication after registration

**D-C3.3 · Approved.** On a device already enrolled for the owner, ordinary online sign-in requires the owner's password with either verified identifier from §4.1.1. No routine OTP is required. When enrolling a new or replacement device, require the password and a valid OTP before confirming enrollment or granting access to shop data. If the check is interrupted or fails, keep enrollment pending and preserve the existing account.

A local profile switch or an authorized offline return follows §4.3. Neither requires an online OTP. Section 4.1.7 defines delivery of the owner’s enrollment OTP. Sections 4.1.8–4.1.10 cover account recovery separately from enrollment.

#### 4.1.4 Employee online authentication and device approval

**D-C3.4 · Approved.** Check the employee's individual password for either sign-in route in §4.1.2. First access requires the shop owner's approval for that specific employee on that device in that shop. Device enrollment and employee approval are separate requirements. A verified mobile number does not waive approval. Employees can sign in and obtain device approval without a personal phone, email or employee sign-in OTP. If they choose to link a personal number, they can verify it by SMS (§4.1.6).

Keep shop data and offline access unavailable to the requesting employee while approval is pending or denied. Once the server confirms approval, the employee can sign in online with their password on that device without repeated approval while authorization remains valid. Switching to the authorized profile offline uses the local authentication rules in §4.3. An approval for one employee or device cannot authorize another.

#### 4.1.5 In-person and remote employee approval

**D-C3.5 · Approved.** Offer both paths for the same pending request. Both require the shop owner to authenticate, review the employee and requesting device, and submit a decision for online confirmation. The device enrollment requirements in §4.1 still apply.

- **In person.** The owner authenticates on the requesting phone. After the decision, close the approval view and return to the employee sign-in flow. Keep the owner's session, permissions and private screens inaccessible to the employee.
- **Remotely.** The owner reviews and decides the request from an authorized owner device. The requesting phone must obtain the server-confirmed decision before granting the employee access.

A pending, denied or unconfirmed request grants no access. If connectivity is interrupted, check the existing request when connectivity returns. A repeated submission or a second response through the other path must not duplicate an approval or silently reverse a completed decision. After approval, §4.3 governs offline switching.

#### 4.1.6 SMS for account security

**D-C3.6 · Approved.** HISAB may send SMS codes to verify an owner's mobile number, verify an employee's optional personal number and authenticate an owner enrolling a new or replacement device. SMS also supports owner password recovery through an existing verified number (§4.1.8) and verification of a replacement number during emergency recovery (§4.1.9). An employee can receive a password reset code at their own verified mobile number (§4.1.10). Under D-M4, keep real enrollment closed on the research demo unless delivery can be verified at $0. A [common SMS service](https://firebase.google.com/docs/auth/limits) requires a billing plan for verification messages. No free real SMS route for Bangladesh has been confirmed for HISAB.

For demonstrations use isolated, pre-created fictional accounts with individual access and online device authorization. Exercise SMS and email codes through simulated delivery in isolated tests. Keep test delivery out of the release configuration. Never accept a universal code or mark a real contact verified through simulation. Distinguish simulated tests from actual delivery results and list unverified real enrollment and recovery paths as limitations. Preserve the verification requirements for live use.

HISAB does not send customer payment confirmations, baki reminders, promotions or other retail messages by SMS. It does not accept transactions by SMS. A phone number in a customer record gives no permission to send account codes. Customer receipt sharing still uses the explicit Android sharing flow in §10.1.1. Offline sales, repayments and authorized profile switches require no SMS delivery.

#### 4.1.7 Owner choice of enrollment OTP delivery

**D-C3.7 · Approved.** After the password check, let the owner choose the delivery channel before requesting the OTP for a new or replacement device. Offer SMS to the verified registered mobile number. Also offer email when the account already has a verified linked email address. Either sign-in identifier can be used with either eligible channel. The owner can choose email immediately without first attempting SMS.

Send the code only to the selected, previously verified contact on that owner account. With no verified email, use SMS alone. The enrollment screen cannot add or replace a destination. This choice leaves initial mobile verification, employee device approval and offline profile switching unchanged. If no verified contact is accessible, follow §4.1.9 before enrolling the new device.

#### 4.1.8 Owner password recovery through a verified contact

**D-C3.8 · Approved.** An owner who forgets their password can choose either the verified mobile number or a previously verified email address linked to the same account. Send a one-time recovery code to the selected contact. Verification through that one contact is sufficient to set a new password. A pending or absent email leaves SMS available. Keep the registered contacts unchanged throughout this flow.

The new password applies to both sign-in identifiers on the existing account. A password reset preserves all shop memberships, permissions and transaction history. Use separate codes for password recovery and new-device enrollment. Completing a reset grants no new device authorization. If the owner is using a replacement phone, follow §§4.1.3 and 4.1.7 after the reset.

#### 4.1.9 Emergency owner recovery without access to verified contacts

**D-C3.9 · Approved.** Generate single-use emergency recovery codes during owner account setup. Offer private saving or printing through Android. Explain that the owner should keep the codes accessible even if the shop phone is lost. Keep the codes out of employee profiles, business records, receipts, logs and research exports.

1. When the owner cannot access any verified contact, validate one unused emergency code for the existing account online. A code can authorize only one recovery.
2. Verify the replacement mobile number by SMS before changing the account. If verification fails or is interrupted, preserve the current account and contacts. A retry must not create a second account or authorize a second recovery with the same code.
3. After both checks succeed, replace the primary mobile number and allow the owner to set a new password. The used emergency code is invalid. Preserve the original user ID, all shop memberships, permissions and transaction history.
4. On a new phone, complete the separate device enrollment in §§4.1.3 and 4.1.7. The emergency code and replacement-number verification cannot serve as the enrollment OTP.

If no usable code or verified contact remains, v1 has no manual support override. The owner would need to regain access to a registered contact.

#### 4.1.10 Employee password recovery

**D-C3.10 · Approved.** Employees have two ways to reset a forgotten online password.

- **Self-service.** Send a recovery code to the verified personal mobile number already linked to the employee account. Successful verification lets the employee set a new password without owner approval.
- **Owner-assisted.** If the employee has no verified number or cannot access it, they can request a reset using their Shop ID and username. The authenticated owner of that shop may authorize or deny the reset for that specific account. A pending or denied request leaves the password unchanged. Once authorized, the employee sets the new password privately, without receiving an SMS or disclosing the password to the owner.

Both paths retain the employee ID, shop membership, permissions, transaction history and original operator attribution. The new password applies to both available sign-in routes. A reset grants no access to a new device. First use on another device still requires the separate owner approval in §§4.1.4–4.1.5.

#### 4.1.11 Sign out everywhere after password recovery

**D-C3.11 · Approved.** A successful password reset through any flow in §§4.1.8–4.1.10 ends every existing session for that account. Apply this rule to all devices, including the recovery device, and to both sign-in identifiers when available. The server rejects further use or renewal of the old sessions. Starting, canceling or failing a reset leaves existing sessions unchanged.

- **Online.** Require a fresh sign-in with the new password before resuming work. Continue to apply the enrollment and approval rules for new devices. An employee reset leaves the approving owner's own sessions intact.
- **Offline.** A disconnected device enforces the sign-out when it reconnects to the server or the profile's existing offline authorization expires, whichever happens first. Once enforced, local unlocking and profile switching cannot restore that account's access until it signs in online with the new password. The time limits in §4.4 apply even if the phone stays disconnected after the reset.
- **Pending transactions.** Preserve locally confirmed work, outbox records, original operator IDs and operation IDs. After fresh authentication, resume authorized sync under §6. Keep rejected items for explicit reconciliation. Signing out one account must leave other profiles and their pending work intact.

#### 4.1.12 Online session expiry and renewal

**D-C6.1 · Approved.** Automatically renew an active, authorized online session for each operator on each device. Measure 90 days from the successful password sign-in that started the session. Background sync, automatic renewal, local unlock and profile switching leave this deadline unchanged.

At the 90-day deadline, reject further online use and renewal of that session. Require a fresh password sign-in to start a new session. Preserve pending work, original operator IDs and operation IDs while sync is paused. Other operators retain their own sessions. Password resets (§4.1.11) and access revocation (§4.5) can end access earlier.

The offline limits in §4.4 still apply independently. If the online session expires while the device is disconnected, the existing offline authorization retains its original deadline. Require a fresh password sign-in before resuming online work or renewing offline authorization. If offline authorization has also expired, apply the local authentication check in §4.4 after successful server authorization.

#### 4.1.13 Voluntary sign-out with pending transactions

**D-C6.2 · Approved.** Apply this flow when an operator chooses to sign out of their profile on this device.

1. Attempt to sync that operator's pending work. If nothing is pending or the server acknowledges all outstanding transactions, complete sign-out.
2. If any transactions remain unconfirmed, including when offline or after a partial sync, warn the operator that unsynced records remain on this phone. Offer **Cancel** and **Sign out anyway**. Only explicit confirmation completes voluntary sign-out. Canceling leaves the authorized session active and retains any successful sync results.
3. On sign-out, close access to that profile and preserve every pending record, its original operator and its operation ID. Pause its normal sync until that operator signs in again and the server confirms authorization. Retry using the original IDs under §6.1. Preserve other profiles and their pending work.

Switching profiles follows §4.3. Mandatory restrictions after a password reset, session expiry, suspension or revocation take effect without waiting for sync or confirmation. Keep the owner review rules in §6.4 for affected transactions.

### 4.2 Owner and employee permissions

**D-C2.1 · Approved.** The owner has full access within their shop and controls each employee's permissions independently. Changing one employee's access leaves the owner's access and other employees' permissions intact. Employees cannot grant themselves access or change another employee's permissions.

Apply permissions to the person using the app. Enrolling a device alone grants no employee privileges. Check access before displaying data or committing work offline. The server independently authorizes protected operations and data returned during sync. When an allowed sale affects restricted records, apply all required stock, cost, baki and cash effects together without exposing restricted figures to the employee.

**D-C2.2 · Editable permission templates.** Selecting a template fills in the new employee's permission form. The owner can turn individual permissions on or off before confirming. Selecting a template alone grants no access. Canceling setup discards the selection. Confirmation saves a separate set of permissions for that employee. Changing one employee's selection leaves the starting template unchanged. Later revisions to a template cannot change existing employees' access automatically.

**D-C2.3 · Approved employee templates.** Offer these six starting templates in v1. Each row describes the selection before the owner makes changes.

| Employee template | Initial permissions |
|---|---|
| Cashier | Full-service Cashier defaults (D-C2.5 below) |
| Inventory Assistant | Standard Inventory Assistant defaults (D-C2.6 below) |
| Baki and Payment Collector | Standard Baki and Payment Collector defaults (D-C2.7 below) |
| Accountant | Standard Accountant defaults (D-C2.8 below) |
| Manager | Standard Manager defaults (D-C2.9 below) |
| Custom | All permissions off |

The owner retains full shop access outside this list. A template name alone conveys no authority. For example, selecting Manager never makes an employee the shop owner.

**D-C2.4 · Individual actions and sensitive information.** Group the controls into expandable categories. Let the owner set permissions for individual actions and separately control access to sensitive figures. The examples below define combinations the app must support. The template-specific decisions below determine the initial selections.

| Area | An employee can be allowed to | The owner can independently restrict |
|---|---|---|
| Checkout | Record a sale | Viewing purchase costs |
| Inventory | Manage stock | Viewing profit and margins |
| Stock records | View quantities | Viewing inventory valuation |
| Baki | Receive a repayment | Reversing a repayment |
| Reports | View an authorized report | Exporting that report |

Apply the same visibility rules to details, totals, search results, Ask Hisab answers and exported files. When an employee can export a report, limit the export to data the employee may view. Keep restricted amounts out of the displayed results while preserving the complete underlying ledger and calculations.

**D-C2.5 · Cashier defaults.** The Cashier template starts with the full-service selection below. The owner can change each permission independently for any employee.

| Cashier action or information | Default |
|---|---|
| View products and selling prices | On |
| View available stock | On |
| Record cash, digital and fully paid split sales | On |
| Generate and share customer receipts for sales and repayments | On |
| View customer names and outstanding baki | On |
| Record full-credit sales and sales with partial baki | On |
| Add new customers | On |
| Receive baki repayments | On |
| View the cashier's own transaction history | On |
| Reverse transactions | Off |
| Change prices or manually modify inventory | Off |
| View purchase costs, profits or business reports | Off |
| Manage employees or shop settings | Off |

An authorized sale still deducts stock and allocates cost automatically. A cashier can see the customer's outstanding baki even when another employee recorded part of that debt. This balance lookup does not open the other employee's transaction history. Receipt sharing remains separate from business report access.

**D-C2.6 · Inventory Assistant defaults.** The Inventory Assistant template starts with the standard selection below. The owner can change each permission independently.

| Inventory Assistant action or information | Default |
|---|---|
| View products and selling prices | On |
| View stock quantities and movement history | On |
| View low-stock and expiry alerts | On |
| Record incoming stock | On |
| Enter purchase costs for incoming stock | On |
| Record batch expiry dates | On |
| Resolve expiry alerts | On |
| Add and edit product information | Off |
| Record damaged or lost stock | Off |
| Perform physical stock corrections | Off |
| View historical purchase costs | Off |
| Modify selling prices | Off |
| View profits or inventory valuation | Off |
| Record sales or manage baki | Off |
| Manage employees or shop settings | Off |

An assistant can enter and review the purchase cost of the current delivery before confirming it. Keep prior purchase costs out of the entry form and movement history. Once confirmed, the delivery becomes part of that history. Its cost contributes to the shop's moving weighted average under §5.3.1. Resolving an expiry alert under §5.4 changes only its status. Recording a loss or correcting stock requires separate permission.

**D-C2.7 · Baki and Payment Collector defaults.** The standard template lets an employee review customer debts and collect repayments. The owner can change each permission independently.

| Baki and Payment Collector action or information | Default |
|---|---|
| View customer names and phone numbers when recorded | On |
| View outstanding baki and due dates | On |
| Receive cash and digital repayments | On |
| Generate and share repayment receipts | On |
| View the collector's own collection history | On |
| View complete customer baki history | On |
| View overdue customer lists | On |
| View customer repayment insights | On |
| Add new customers | Off |
| Edit customer information | Off |
| Record new manual credit | Off |
| Set or modify due dates | Off |
| Enter opening balances | Off |
| Reverse credit or repayment entries | Off |
| Record sales or modify inventory | Off |
| View profits or business reports | Off |
| Manage employees or shop settings | Off |

The customer's baki history includes entries recorded by other staff in the same shop. The collector's own history includes only repayments that collector recorded. Overdue lists and customer repayment insights remain available independently of business reports. Repayment receipts omit private notes and repayment insights (§§5.5, 10.1.1).

**D-C2.8 · Accountant defaults.** The Standard Accountant template gives the employee financial reporting and bookkeeping access. The owner can change each permission independently.

| Accountant action or information | Default |
|---|---|
| View sales and payment history | On |
| View customer baki and repayment history | On |
| View purchase costs and inventory valuation | On |
| View cashbook and expense history | On |
| View profit and margins | On |
| View all business reports | On |
| Generate, save and share financial reports | On |
| Record opening cash | On |
| Record income and expenses | On |
| Manage income and expense categories | On |
| Reverse manual income and expense entries | On |
| Enter customer opening balances | Off |
| Record credit and repayments | Off |
| Reverse credit and repayment entries | Off |
| Record or reverse sales | Off |
| Modify inventory or selling prices | Off |
| Manage employees or shop settings | Off |

An accountant can enter the shop's opening cash while customer opening debts remain restricted. Manual cashbook corrections apply to income and expense entries. Automatic cash movements from sales and repayments can only be corrected through their source transactions (§5.2), which the standard template does not authorize the accountant to reverse.

**D-C2.9 · Manager defaults.** The Standard Manager template covers day-to-day shop operations, corrections and operational reporting. The owner can customize employee permissions within the ownership rules in §4.2.

| Manager action or information | Default |
|---|---|
| Record all sale types and issue receipts | On |
| Manage customers and baki | On |
| Receive repayments | On |
| Manage products and incoming stock | On |
| Manage expiry reminders | On |
| View all transaction histories | On |
| Modify selling prices | On |
| Record stock corrections, damage and losses | On |
| Reverse sales, credit and repayments | On |
| Manage the cashbook, income and expenses | On |
| View purchase costs | On |
| View operational business reports | On |
| View profits, margins and inventory valuation | Off |
| Export business reports | Off |
| Enter customer opening balances | Off |
| Manage employee permissions | Off |
| Manage account security and backups | Off |
| Transfer shop ownership | Off |

The opening balance restriction applies even when adding a customer. A manager can view sales, inventory quantities, outstanding baki and received payments in the app. Omit profit, margin and inventory valuation fields from these views, including totals and product details. The manager can issue customer receipts without gaining business report export access. Since purchase costs and selling prices are visible, a manager may still estimate a margin manually.

### 4.3 Personal and shared phones

**Shop selection (D-G1).** Keep the signed-in account separate from the selected shop. Register each additional shop online without creating a second owner identity. Check device enrollment and operator authorization separately for each shop (§4.1). Offline switching is available only for shops already enrolled on this device where the operator still has valid local access. Authorization or renewal for one shop cannot unlock another. Account-wide password reset and session invalidation still apply across shops.

Before showing the next shop, clear the previous shop’s screens, searches and previews. Keep unfinished entries private to the original shop and operator (UC21). Clear draft previews on switching or locking. Never offer recovery in Show Customer mode. Preserve every queued operation with its original shop and confirming operator. Switching shops must never redirect a background upload. Show the active shop on transaction, sync, export and restore screens.

**D-C2.10 · Quick offline profile switching.** Support both personal phones and phones shared by authorized operators of the same shop. Enroll the device online under D-C1. Each operator must complete online authorization on that device before using their profile offline. A previously authorized operator with valid offline access can switch profiles without connectivity. On a shared phone the incoming operator must enter their own app PIN.

- Protect the outgoing profile as soon as switching begins. If authentication fails or is canceled, keep business data hidden. On success, apply the incoming operator's permissions before displaying any business information. Clear restricted screens, searches, report previews and navigation history from the prior session.
- Commit each transaction and its outbox record with the identity of the operator who confirmed it. Preserve that identity through profile changes, restarts, retries and synchronization. A reversal records the operator who performed it and keeps the original transaction and its operator linked.
- A profile switch preserves pending work. Automatic sync must verify the originating operator's authority independently of the active screen. If authorization cannot be established, retain the pending record for resolution. Never reassign it to another operator.

Sections 4.1.1–4.1.13 define online sign-in, device approval, password recovery, session renewal and sign-out. Section 4.4 covers offline authorization. Section 4.3.1 defines the local authentication method.

#### 4.3.1 Local app unlock

**D-C5.1 · Approved.** Every owner and employee sets a personal HISAB PIN for local access. The online account password and enrollment codes remain separate from this PIN. A local unlock never grants an unapproved profile access or extends its offline authorization.

| Device use | Local authentication |
|---|---|
| Personal | Use the app PIN or opt in to Android-supported biometric authentication. Keep PIN entry available if biometric authentication fails, is canceled or is unavailable. |
| Shared | Require the selected operator's app PIN for every unlock and profile switch. Disable biometric unlock for all profiles, including the owner's, even if it was previously enabled for personal use. |

**Protected ledger exit (D-H7).** Within HISAB, require fresh authentication by the originating operator to leave Show Customer, even during an unlocked session. Use their app PIN on shared phones. On personal phones allow the existing opt-in biometric method with PIN fallback. Keep normal PIN delays, automatic locking, authorization expiry and revocation checks in force.

Back, a navigation shortcut, failed or canceled authentication, app switching or a restart must never expose a staff screen or another customer’s data. Hide the ledger from the app switcher. If the session can no longer be restored safely, keep HISAB locked until the applicable sign-in checks succeed. Recheck access before restoring any private screen. Opening, scrolling and closing this view have no ledger or sync effects.

**D-C5.2 · Fixed PIN length.** Every local app PIN contains exactly four digits. Apply this rule to setup, changes, PIN recovery, local unlock, shared-phone profile switching and fallback from biometrics. Preserve leading zeros. Reject shorter, longer or nonnumeric entries without padding or truncating them. Online passwords and verification codes follow their own rules.

**D-C5.3 · Repeated incorrect PINs.** Count consecutive incorrect PIN entries for each operator profile on that device, including attempts during profile switching. Show the operator the remaining wait or the sign-in requirement.

| Consecutive incorrect PINs | Restriction on the affected profile |
|---|---|
| 5 | Lock for 1 minute. |
| 10 | Lock for 15 minutes. |
| 15 | Require the operator to sign in online again. The profile stays locked while offline. |

Keep the count across waits, profile switches and restarts. A successful unlock clears the count. During a lock, biometric authentication cannot bypass the restriction. At 15 failures, require successful online reauthentication to clear the restriction. Preserve unsynced records and their original operator IDs. Other authorized profiles keep their own access. The offline limits in §4.4 still apply.

**D-C5.4 · Automatic locking.** Measure inactivity from the operator's last interaction with HISAB. Lock the app after 30 minutes on a personal device or 5 minutes on a shared device. If the phone locks, lock HISAB immediately, regardless of elapsed time. On return, require the applicable local authentication before showing business data. Preserve unsynced work and enforce any existing PIN restrictions and offline authorization limits.

**D-C5.5 · Forgotten app PIN.** On the enrolled device, require the server to verify the selected operator's current account password and access before accepting a new four-digit PIN. Biometrics alone cannot authorize this change. Employees need no additional owner approval. If offline, verification fails or the operator cancels, leave the PIN unchanged.

Replace only that profile's PIN on this device. Preserve permissions, unsynced records and their operator IDs. Keep any suspension or revocation in force. A PIN reset leaves the account password and other sessions unchanged. If the operator also forgot the account password, follow §§4.1.8–4.1.11 first, including account-wide sign-out after a successful password reset.

### 4.4 Offline authorization limits

**D-C4.1 · Approved.** Measure elapsed time from the last successful server authorization of each operator profile on each enrolled device.

| Profile | Maximum offline working time |
|---|---|
| Shop owner | 30 days |
| Employee, including a manager | 7 days |

When the device reconnects, automatically revalidate the profile with the server. A successful check starts a fresh period from the time of that check. If the previous period already expired, the profile stays locked until the local check below succeeds. Connectivity alone, a failed check, a local unlock, a profile switch or an app restart cannot renew access. Revalidating one profile does not extend the time remaining for another profile or for the same user on another device.

**Example.** A shop owner and a cashier both receive authorization on a shared phone at 10:00 on 15 December 2026, Dhaka time. Without further authorization the cashier reaches the limit at 10:00 on 22 December 2026 and the owner at 10:00 on 14 January 2027. If the cashier alone successfully revalidates at 10:00 on 20 December, their new limit is 10:00 on 27 December. The owner's limit stays unchanged.

**D-C4.2 · Return after ordinary offline expiry.** At the limit, lock the affected profile's business screens and actions. Preserve confirmed transactions, operator IDs and unsent work. Other authorized profiles on a shared phone keep their own access.

1. Ask the operator to reconnect. Automatically check that profile's authorization with the server. If the server is unreachable or denies access, keep the profile locked.
2. After successful revalidation, require the same operator to authenticate locally using the method for that device in §4.3.1. A failed or canceled check leaves the profile locked. Restarting, switching profiles or repeating a background sync cannot clear this requirement.
3. Once both checks succeed, restore business access with the permissions confirmed by the server. Ordinary offline expiry alone does not require a full password sign-in.

For example, if the cashier in the first scenario reconnects at 11:00 on 22 December after the 10:00 expiry, the server can renew the cashier's authorization at 11:00. The cashier must still authenticate locally before reopening the till. In the second scenario, successful revalidation on 20 December occurs before expiry and does not trigger this additional check.

A disconnected device learns of a remote revocation on reconnection. Local authentication cannot restore revoked access or replace the fresh password sign-in required after a password reset (§4.1.11). Section 4.1.12 governs online session expiry and renewal. Section 4.1.13 covers voluntary sign-out with pending transactions.

### 4.5 Owner controls for employees and devices

**D-C4.3 · Approved.** The shop owner can inspect authorized devices, their last successful server connection and the profiles approved on each one. A device's last connection is distinct from the last successful authorization of each operator in §4.4.

| Owner action | Scope and effect |
|---|---|
| Suspend an employee | Temporarily block that employee across the shop's devices. Preserve their history and existing permission settings. |
| Reactivate a suspended employee | Lift the suspension. Keep separate employee or device revocations in force. |
| Revoke an employee across the shop | End that employee's access on all devices. Other users retain their access. Keep historical transactions attributed to the original employee. |
| Revoke one employee on one device | Remove only that employee's authorization on the selected phone. Preserve their other authorized devices and the other profiles on this phone. |
| Revoke an entire device | Block every shop profile on the selected device, including any owner profile. Keep access on other authorized devices unchanged. |

The server enforces a confirmed suspension or revocation immediately for the affected scope. A disconnected profile can continue only until it reconnects or its current offline authorization expires, whichever comes first. At reconnection check the employee, device and individual profile authorizations before allowing further use. Local authentication cannot override a denial. Reaching the offline limit locks the profile even when the phone cannot yet receive the decision.

Keep an owner-visible audit history of approvals, suspensions, reactivations and revocations. Show the acting owner, action, affected employee or device, scope and time. Preserve the history when an employee loses access or a device is revoked. Access changes must preserve confirmed transactions, original operator attribution and pending work. Section 6.4 defines how the owner reviews the affected pending transactions without restoring access.

## 5. Domain data model and invariants

| Entity | Minimum information and purpose |
|---|---|
| Shop | id, required owner_user_id referencing one owner account (D-G1), name, currency (BDT), timezone, business_day_start (shop-local time, default 00:00), week_start_day (default Saturday), created_at, optional default_supplier_lead_time_days, optional default_order_interval_days, optional default_safety_margin_percent, expiry reminder days (default 30, 7, 1), amount warning threshold (default 10,000,000 poisha), quantity warning threshold (default 1,000,000 thousandths of the configured unit) |
| Shop profile (D-G8) | One profile per shop. Use the shop’s existing name and store business phone, address, owner display name, a versioned logo reference, business category, optional receipt footer and a visibility setting per field. Track profile revision, operator and edit time. |
| Receipt profile (D-G8) | Preserve the profile values and visibility choices in effect when the sale or repayment was confirmed. Retain access to the corresponding logo version for offline receipt generation. Keep the original shop ID on each record. |
| User | Stable account ID across all linked sign-in identifiers. An owner account can be referenced by multiple shops. |
| Employee membership | Link each employee account to its shop. Keep username uniqueness, status, device approvals and permissions within that shop. An employee membership never grants ownership. |
| Owner sign-in identifiers | Required primary mobile number, optional email address and separate verification status for each, linked to the owner’s user ID (§4.1.1). |
| Owner authentication | Keep the password hash on the server under §10.2. Track enrollment completion separately from identifier verification (§4.1.3). |
| Emergency recovery codes | Associate each code with the owner account and track whether it has been used. Keep verification records separate from shop data and device enrollment (§4.1.9). |
| Employee sign-in identifiers | Shop ID and username, unique as a pair. Store an optional personal mobile number and its verification status against the same employee ID (§4.1.2). |
| Employee authentication | Keep the individual password hash on the server under §10.2. Track the same approval request and confirmed status for the specific shop, employee and device across both approval paths (§§4.1.4–4.1.5). |
| Employee permission | Identify the shop, employee and the action or sensitive information covered by each permission. Store the owner's confirmed selections independently of the template used during setup (§4.2). |
| Device enrollment | Identify the device, shop, enrollment status and last successful server connection. Keep any access secrets separate from business records. See §§4.1 and 4.5. |
| Access history | Record shop, acting owner, action, affected employee and device as applicable, scope and time. Keep employee status, device enrollment and individual device approvals separately enforceable (§4.5). |
| Ask Hisab preferences (D-H4) | Store the operator’s reply mode (automatic, always Bangla or always English) and digit script (Bangla or Latin) separately. Keep these available offline and load the active operator’s choices on shared phones. |
| Operator profile | Link each authorized user to the enrolled device and shop. Track permissions, last successful server authorization, offline expiry and any outstanding local authentication requirement per profile and device (§§4.3–4.4). |
| Product unit | Provide common units with Bangla and English labels. Keep each custom unit in the shop that created it. Preserve its entered name across language changes. Reference units by stable ID so a product uses the same unit offline and after sync. |
| Product conversion | Link an alternate unit to the product’s base unit with an exact positive conversion factor. Keep product-specific packaging within the shop. Preserve the entered unit, quantity and factor used with each converted transaction. |
| Product | id, shop_id, name, aliases, base_unit_id, quantity_decimal_places (0–3), optional purchase_price, selling_price, optional low_stock_threshold in base units, optional supplier_lead_time_days override, optional order_interval_days override, optional safety_margin_percent override, optional expiry reminder days override, active, revision, updated_at, deleted_at |
| Selling-price change (D-G7) | Stable change ID, shop ID, product ID, source operation and revision, old and new selling prices in poisha, pricing unit, operator ID, event time, server receipt time, optional reason and any linked conflict resolution. Keep this history separate from purchase costs and sale lines. |
| Product order rules (D-E6.4) | For each product, support individual quantities or whole packs using the product’s configured conversion (D-E1.3). Store any minimum purchase quantity in the base unit. Keep these settings distinct from the low-stock threshold. |
| Reorder settings (D-E6.3, D-G4) | Store the shop default and optional product override separately as nonnegative percentages. An explicit 0% is valid. An unset product rate inherits the current shop default. Recalculate the extra quantity from each forecast (§8.3). |
| Customer | id (automatically generated and immutable), shop_id, name, optional nicknames (aliases), optional phone, optional private identification notes, revision, updated_at, deleted_at |
| Sale | id, shop_id, operator_id, original checkout mode and shop display name, occurred_at, server_received_at, total, optional cash tendered in poisha for receipt regeneration (§5.6), recorded reason required for any free items, customer_id required for any baki. Link the unpaid portion to its credit entry. |
| SalePayment | One linked record for each amount paid at checkout. Include id, sale_id, method, amount in poisha and optional digital reference. A fully unpaid sale has no payment rows. |
| Customer return | Record a unique return ID, shop, original sale ID, operator and return time. Link each returned quantity and adjustment amount to its original sale line. Preserve resellable and damaged quantities and references to their inventory movements. Keep the amount applied to the original debt and any confirmed refund or advance with the return. Preserve the refund method or advance customer reference and all prior returns. |
| SaleItem | Immutable line ID, sale_id, product_id, original product name, entered quantity and unit label, conversion factor, base quantity and unit, charged unit price and its pricing unit, rounded line total, explicit free-item flag, traceable cost allocation or explicit unknown-cost status (§5.3). For shortfalls, preserve the unverified quantity, the last known weighted average used for any estimate and its source separately from verified costs. Use the line ID for stock, cost, return and reversal references across devices. |
| Initial stock count | Preserve whether the product has a confirmed count, its counted quantity (including zero), operator and time. Keep the state consistent offline and across devices. |
| Cost adjustment (D-F9) | Link the shop, product, source movement IDs, affected allocation and prior calculation to the revised calculation. Preserve the original times, before and after amounts, difference in poisha, reason, calculation time and any owner decision. Identify each adjustment uniquely across retries. |
| StockMovement | id, product_id, operator_id, movement_type, quantity_delta in the base unit, source_reference, occurred_at, server_received_at. Preserve available acquisition costs for opening stock and restocks (§5.3). For damage or loss, store the reason and allocated cost or explicit missing-cost status. For corrections, record the input mode, entered value and unit, quantity before correction, calculated change and required reason (§5.1). |
| BatchExpiry | Proposed fields include id, shop_id, product_id, incoming stock movement reference, batch reference, expiry date, resolution status, resolved_at and resolved_by. No remaining batch quantity. |
| Credit sale reversal (D-D7) | Link the reversal to its sale and affected repayment allocations. Preserve the confirmed choice, amount, operator and refund method where applicable. |
| Repayment allocation | Link the repayment ID to each debt ID and its applied amount in poisha. Preserve the confirmed split with the payment (§5.6). |
| BakiEntry | id, customer_id, operator_id, amount_delta, type, reference, optional due date, occurred_at, server_received_at. For opening balances, store the effective date separately from the original creation timestamp and server receipt time. For repayments, preserve the method, optional digital reference and breakdown of the amount received into debt repaid and confirmed advance (§5.6). |
| Opening cash discrepancy | Link to the confirmed opening. Preserve the suggested amount, counted amount, signed difference in poisha, reason, operator and time. Keep the discrepancy separate from cash movements (§5.2). |
| Cash opening resolution | Link the shop and business day to the competing opening IDs, selected opening ID, deciding owner and decision timestamp. Keep all submissions and linked discrepancy records. |
| CashEntry | Proposed for opening cash and manual movements only. Fields include id, shop_id, operator_id, type, category, signed amount in poisha, optional reversal link, occurred_at and server_received_at. |
| Financial conflict (D-F5) | Link the shop, original transaction and competing operation IDs. Preserve operators, devices, times, allocations, quantities, settlement details and outcomes. Link an equivalent reversal to the single applied reversal. For owner review retain the disputed effects, decision, owner, time and any linked correction. |
| Operation ID conflict (D-F2) | Link the shop and accepted operation ID to the original and rejected versions, their operators, devices and timestamps. Retain the owner’s review status, decision, time and any linked correction. Keep rejected versions out of accepted totals. |
| Transaction review | Link the shop, original operation ID, operator, device, recorded time, details and total to the applicable access change. Retain review status and a decision history with owner, action, decision time and rejection reason when applicable (§6.4). |
| Pending edit and field conflict (D-F4) | Keep the edited record ID and type, common base revision and original field values, pending edits, latest accepted values, source operations and operators within the shop. Track unresolved fields and the owner’s choice, decision time and resulting revision. |
| Transaction draft (D-H8) | Store only on the device in the encrypted database. Bind a stable operation ID to the shop, operator, form type, saved inputs and revision. For a sale, preserve its dismissed suggestion IDs with the draft (D-J4). Exclude drafts from sync, shop backups and exports. Apply autosaves only to the expected live revision so delayed writes cannot recreate a committed or discarded draft. |
| SyncOutbox | event_id, shop_id, operator_id, entity_type, entity_id, operation, payload, base_revision, client_timestamp, status, retry_count |
| Deletion tracking (D-F6) | Keep the shop, record type, ID, revision, server deletion time and change cursor for each deletion marker. Track durable acknowledgments per shop and device, plus the minimum cursor from which incremental sync remains complete. |
| Restore history (D-F8) | Record the shop, restore ID, owner, mode, source snapshot, selected records or full-restore safety backup, confirmation, time, outcome and affected sync versions. Retain links to reconciliation decisions. |
| SyncMetadata | Keep the shop’s recovery generation, last committed pull cursor and full resync progress on the device. Persist consecutive temporary failures and notice state for the affected sync queue across restarts (D-F3). |

```mermaid
erDiagram
  USER ||--o{ SHOP : owns
  SHOP ||--o{ EMPLOYEE_MEMBERSHIP : authorizes
  USER ||--o| EMPLOYEE_MEMBERSHIP : identifies
  EMPLOYEE_MEMBERSHIP ||--o{ EMPLOYEE_PERMISSION : receives
  SHOP ||--|| SHOP_PROFILE : configures
  SHOP ||--o{ PRODUCT : owns
  PRODUCT ||--o{ SELLING_PRICE_CHANGE : records
  SHOP ||--o{ CUSTOMER : records
  SHOP ||--o{ SALE : records
  SHOP ||--o{ CASH_ENTRY : records
  SALE ||--|{ SALE_ITEM : contains
  SALE_ITEM ||--o{ RETURN_LINE : identifies
  SALE ||--o| SALE_REVERSAL : corrects
  SALE ||--o{ SALE_PAYMENT : receives
  PRODUCT ||--o{ SALE_ITEM : referenced_by
  PRODUCT ||--o{ STOCK_MOVEMENT : tracks
  STOCK_MOVEMENT ||--o{ BATCH_EXPIRY : identifies
  CUSTOMER ||--o{ BAKI_ENTRY : owes_or_pays
```

**Shop isolation (D-G1).** The required owner reference on each shop enforces one owner and may recur on other shops. Derive owner access from that reference and employee access from the selected shop’s membership. Validate all business links within the same shop, including sale lines, product conversions, payments and customer debts. Keep the original operator ID on every confirmed operation (D-C2.10). Common ownership never permits a cross-shop reference.

**Original sale and linked records (D-G3).** At checkout, commit the sale, its stable line IDs, the displayed product and unit details, prices, payment allocations and linked movements as one immutable group. Preserve the original checkout mode and amounts for paid, full-credit, split and free sales. A later repayment changes the outstanding balance without changing the sale’s original baki. Keep the original shop and transaction references and any customer details actually shown on the receipt. Use the same recorded details offline, after sync and after restore.

Keep the product ID on each line for navigation and reporting within the shop. Transaction details may show the current product name separately. Always show the original name and charged price in sale history and regenerated receipts, even if the product has since been renamed, deactivated or deleted. For example, a sale of Coca-Cola 250ml at ৳30 retains that name and price after the product is renamed Coke 250ml and repriced to ৳35.

Link each return to its original sale and line IDs. Link each reversal to the original sale or ledger entry and its affected lines, payment allocations and movements. Use recorded quantities, conversion factors and amounts under §5.6. Preserve the original sale alongside any returns, reversals and linked cost adjustments (D-F9). Enforce shop-scoped references and one effective reversal per original under D-F5. Maintain unique constraints for reversal and idempotency, shop-scoped indexes for date, product and customer queries, and explicit protocol and schema versions through every migration (D-G6). The diagram summarizes the main relationships.

### 5.1 Exact arithmetic

- Monetary values are integer poisha; ৳80 = 8,000 poisha. Currency is explicit (BDT).
- Store inventory quantities in integer thousandths of the product’s base unit. For example, 0.5 kg = 500 and three pieces = 3,000. Check for overflow in products, sums and stored results.
- **D-E1.3 · Automatic conversion.** Convert entered quantities to the product’s base stock unit using exact ratios before stock checks, quantity warnings, costing and inventory updates. Use the same rules offline and on the server. Require a defined conversion for the selected product and units. Preserve the original entry and converted quantity through sync, receipt generation and reversal, even after a pack size changes.
- **D-E1.2 · Quantity validation.** Validate converted sale and stock quantities on the device and server against the product’s saved precision. For 0, 1, 2 and 3 decimal places, the smallest positive increments are 1, 0.1, 0.01 and 0.001 units respectively. Reject quantities that cannot be represented exactly at the selected precision. Show the allowed increment so the operator can correct the entry. Keep past quantities intact and reverse the original recorded quantity exactly.
- **D-D1.1 · Approved.** Match the quantity to the unit used for the price before calculating the line total. Keep any conversion exact through the final rounding step. Compute each line in integer arithmetic. Let `n = unit_price_poisha × quantity_scaled`. Then `line_total_poisha = sign(n) × ((abs(n) + 500) div 1000)`, where `div` means integer division. Use checked or wider intermediates. This rounds to the nearest poisha with exact ties away from zero, as in D032 (§2).
- At ৳90.50 per kg, 1.25 kg costs ৳113.125 before rounding and ৳113.13 on the receipt. Two such lines total ৳226.26. A full reversal negates the original recorded amounts, so reversing one of these lines offsets exactly ৳113.13.
- `sale_total = sum(line_totals)`. Never compute money using binary floating-point.
- **D-E2.1 · Opening stock.** Leaving the opening count blank creates no stock movement. Until the first confirmed count, the on-hand quantity is unknown. Preserve any recorded movements and reconcile them to the first count without adding them twice. A counted zero is a valid opening. Once counted, use `current_stock = sum(quantity_delta for product)`. For customer balances use `customer_balance = sum(amount_delta for customer)`. Opening stock is an explicit movement. Cache only if it is provably consistent and rebuildable.
- **D-E3.1 · Confirmed stock shortage.** Combine all outgoing lines for each product, including free units, in its base unit before checking stock. Preserve the full signed movement and resulting negative balance in the ledger, reports and Ask Hisab. Keep the discrepancy visible until recorded movements resolve it. A sale confirmation grants no stock correction permission. A product awaiting its initial count retains the separate uncounted state under D-E2.1.
- **D-E2.2 · Physical stock corrections.** For a counted product, calculate the change as the physical count minus the current ledger quantity, or accept a signed change directly. Add that change to the current quantity for the preview. With 50 packets on record, entering a count of 45 or a change of −5 gives 45 packets. Use the product’s unit and precision rules. For a product still awaiting its first count, follow D-E2.1.
- Append one linked correction movement after confirmation. Preserve the input, reason, operator and timestamp. Cancellation or a missing reason leaves the ledger unchanged. Retain the original change on retry and apply it once. Never overwrite earlier movements.
- Record an existing debt as a distinct opening-balance `BakiEntry` (D-A3.2). It increases outstanding baki without creating a sale, payment or stock movement. It contributes nothing to sales totals, demand history or purchase baskets. Correct mistakes through linked reversals.
- **D-D4.1 · Opening balance date.** Default to today in the shop’s timezone. Allow an earlier effective date and reject future dates. Use the selected date for the customer’s ledger and historical outstanding balances. Preserve the actual creation timestamp and the server receipt timestamp separately through offline saves and sync. The effective date does not set a repayment deadline.
- **D-D4.2 · Optional opening debt due date.** Allow an opening balance with or without a repayment due date. Preserve a blank due date through sync. Never infer a deadline from the effective date, creation time or age of the debt. Any unpaid amount remains outstanding. Only a debt with an explicit due date can become overdue under D-D6.2.
- **D-D4.3 · One active opening balance.** Enforce one unreversed opening entry per shop and customer ID. A different amount, effective date or due date cannot justify a second opening. Repaying the debt does not reverse its opening entry. Correct mistakes through a linked reversal and, when needed, a replacement opening. Preserve the original, its correction links and all repayments. Keep later credit separate. See §6.3 for simultaneous offline entries.
- Display a confirmed excess as a positive amount held in advance for that customer, with zero outstanding when their debt is fully paid (§5.6). The split describes one receipt. Do not deduct the advance twice.
- Client-generated globally unique immutable identifiers for offline entities; server-assigned revision for mutable Product/Customer. Deletion markers (tombstones) propagate deletes under D-F6. Their expiry has no effect on ledger retention. Device wall clock `occurred_at` is distinct from `server_received_at`; use shop timezone for business dates and server cursor for sync ordering. Device time can be wrong; flag unreasonable values without silently rewriting historical times.
- Historical ledger writes are append-only and reversals are linked. A confirmed sale, all payment allocations, line items, stock movements, cost allocations and any baki entry form one business transaction.

**D-D1.2 · Large entries.** If an otherwise valid amount or quantity is unusually large, warn the operator and require an additional explicit confirmation before saving, including offline. A warning alone does not impose a maximum. Reject invalid numbers and arithmetic overflow on both Android and the server even if the operator confirms.

**D-D1.3 · Owner-adjustable warning thresholds.** Start each shop with a monetary threshold of ৳1,00,000 and a quantity threshold of 1,000 units. The owner can change either threshold independently in shop settings. Require the extra confirmation whenever the amount reaches or exceeds the monetary threshold or the quantity reaches or exceeds the quantity threshold. Compare the quantity in the product's configured unit. For example, the default triggers at 1,000 kg for a product sold by kilogram or 1,000 pieces for one sold by piece. Use the shop's saved thresholds offline.

**D-D2.2 · Manual monetary entries.** Require a positive amount for new credit, repayments, cash income and expenses. Reject zero and negative input before saving, including offline. Explain how to enter a positive amount for the selected action. If the operator is correcting an earlier transaction, direct them to its history and the permitted correction or linked reversal action. Respect §4.2 permissions. Never silently change the sign or initiate a reversal.

The transaction type determines the signed ledger effect. For example, a ৳200 repayment reduces baki by ৳200. If received in cash it also increases the cashbook by ৳200. Validate the amount and direction for each transaction type on both Android and the server. Preserve legitimate signed ledger effects, linked reversals and the approved free-item workflow (§5.6).

**Business dates (D-G5).** Each shop can set its business-day start in its own timezone. The default is midnight (00:00). Label the business day with the local date on which it begins. Include its start and exclude the next day’s start. For a 04:00 cutoff, a Tuesday 01:00 sale belongs to Monday. A sale at exactly 04:00 belongs to Tuesday. With the midnight default, both sales belong to Tuesday.

- Group sales, cashbook movements, daily reports, dashboard totals, Ask Hisab business totals and daily demand by this business date. Use D-H3 when grouping these dates into reporting weeks. A payment made at 01:00 can contribute to Monday’s cashbook while its receipt still shows Tuesday’s actual date and time.
- Keep repayment deadlines, overdue status, repayment-time calculations, opening debt dates and expiry reminders on shop-local calendar dates. A Monday debt becomes overdue at Tuesday 00:00 if unpaid, even if Monday’s cashbook remains open until 04:00 (D-D6.2).
- Preserve the original event time and server receipt time. Use the event time in the shop timezone, independent of the phone’s display timezone or sync time. Keep the business date and applicable cutoff history so later changes cannot silently regroup completed days. Apply a changed cutoff prospectively with one effective boundary across devices. Reconcile late offline records against the rule in effect at the event time.
- Flag implausible clock readings or conflicting dates for review without altering the original timestamp. Apply D-F9 to uncertain movement order. A delay before sync alone is not evidence that a clock is wrong.

### 5.2 Cashbook invariants

- Calculate running cash as opening cash plus the cash portions of sales, cash repayments including confirmed advances and other cash income, less cash expenses, with each reversal applied once. Closing cash is the running balance at the end of the shop day. Do not count opening cash as income or a repayment as a sale.
- **Proposed implementation.** Derive automatic cashbook lines from the committed sale and payment records using their source IDs. Store opening cash and manual movements in the append-only `CashEntry` ledger. Mark automatic lines read-only. Preserve actual repayments when reversing a credit sale. Deduct a recorded cash refund once. A digital refund or retention of money as an advance leaves physical cash unchanged (§5.6).
- **D-D9.1 · Daily opening cash.** Suggest the previous business day’s closing cash for the same shop. Allow the authorized operator (§4.2) to confirm that amount or change it before confirming. A suggestion has no ledger effect. Use the confirmed amount once as the new day’s starting balance. Preserve the previous day’s closing balance. For example, a Monday close of ৳5,000 suggests ৳5,000 on Tuesday. If the operator gives a reason for the shortage and confirms ৳4,800, Tuesday starts at ৳4,800.
- **D-D9.2 · Opening cash discrepancies.** Calculate the difference as counted cash minus suggested opening cash. For every shortage or surplus, require a reason before confirmation. Examples include an owner withdrawal, a counting error or an unexplained shortage. An operator authorized to record the opening may confirm it directly. Save and sync the opening and the linked discrepancy together. When the amounts match, no reason is required.
- In the example above, record a difference of −৳200. The confirmed ৳4,800 already reflects that shortage. Keep Monday’s closing balance unchanged. The discrepancy itself has no additional effect on cash, sales, income or expenses.
- **D-D9.3 · Competing cash openings.** If offline devices submit different opening amounts for the same shop and business day, flag the conflict for the shop owner. Mark affected cash balances as provisional until the owner selects the correct opening. Permission to record opening cash does not grant authority to resolve a conflict. Preserve every submission and reason. Count the selected opening once and retain all subsequent cash movements (§6.3).

### 5.3 Profit calculations

- **Gross profit** equals net sales for the period minus the cost of the goods sold. Count the whole sale once regardless of how many payment methods it uses. Apply the same returns, reversal and date rules as the sales report. For a mistaken sale, correct revenue and its original cost in the same sales period (D-D8). Reverse the original allocation and its linked cost adjustments exactly once when undoing a sale (D-F9). Later edits to a product's purchase price must never silently reprice earlier sales.
- **Free items (D-D2.1)** reduce stock and contribute their allocated cost to cost of goods sold exactly once. They contribute zero revenue. Apply the usual missing-cost and reversal rules. For example, two packets sold at ৳20 each plus one free packet at a cost of ৳12 per packet give ৳40 revenue, ৳36 cost and ৳4 gross profit. One free packet on its own gives zero revenue, ৳12 cost and −৳12 gross profit.
- **D-E2.3 · Inventory losses.** Value the removed quantity at the product’s moving weighted average cost at removal (§5.3.1). Reduce inventory quantity and value once, preserving the original loss allocation. Keep losses separate from cost of goods sold. A write-off creates no sale or cash movement. Five expired packets at an average cost of ৳20 each reduce inventory value and estimated operating profit by ৳100. Gross profit stays unchanged.
- **Estimated operating profit** equals gross profit minus recorded operating expenses and inventory losses for the period. Exclude inventory purchases from operating expenses. Count each loss once even when it appears in both the inventory loss and profit reports. Show the estimate's dependence on expense records. Repayments of existing debts add no sales revenue regardless of method.
- **Margins** equal the corresponding profit divided by positive net sales for the same period, expressed as a percentage. Show N/A when net sales are zero or negative. Calculate product-level gross profit and gross margin using that product's sales and costs. Keep shared operating expenses at shop level.
- **Missing costs.** Purchase prices remain optional. Withhold any confirmed total or margin that depends on an unknown cost and label it incomplete. Show a separate provisional shortfall estimate only under D-E3.3. Show which items need costs and retain results for fully costed products. Apply these rules to both language versions and PDF exports.

#### 5.3.1 Moving weighted average cost

**D-A3.7 · Approved.** Calculate cost separately for each shop and product. Express quantities in the same base unit. For example, two 50 kg sacks at ৳3,000 each give 100 kg valued at ৳6,000. Selling 750 g consumes 0.750 kg costing ৳45, leaving 99.250 kg valued at ৳5,955. Opening stock starts with its recorded acquisition cost. Each restock combines the value of the stock still on hand with the cost of the incoming goods.

- After a restock, `average unit cost = (remaining inventory value + incoming purchase cost) / (remaining quantity + incoming quantity)`. At zero stock, the next costed receipt starts a new average.
- For a sale within available stock, allocate the same proportion of inventory value as the proportion of stock sold. Subtract the allocated cost and sold quantity from the remaining value and quantity. Cash, digital and credit sales use the same rule. A repayment has no effect on inventory value.
- Use integer poisha and scaled quantities. Keep the ratio exact during calculation and round to the nearest poisha with ties away from zero (D-D1.1) when allocating poisha. Never use a rounded display average as input. Selling the final units assigns all remaining value to that sale.
- Preserve the sale's allocated cost and its source movements. A restock that occurred after a sale affects subsequent sales. Undoing a sale restores its quantity and the cost assigned to that sale, including any linked D-F9 adjustments, even when a later purchase changed the average.
- If any contributing stock has unknown cost, mark the affected average and sale costs incomplete under §5.3. A later price alone cannot fill that gap. Apply D-F9 when an earlier movement arrives late.

**Late stock movements (D-F9).** When an earlier stock movement arrives after later activity, recalculate the affected shop and product from the last reliable state before that movement. Use the chronological order of confirmed business events for costing. Keep the server commit order for sync delivery (§6.3).

- **Reliable order.** If the timestamps and transaction links establish the sequence, automatically replay the affected stock movements using the exact weighted-average and rounding rules above. Reconcile affected sale costs, loss costs, remaining inventory value and profit for the original reporting periods. A catalog price edit alone never triggers this calculation.
- **Uncertain order.** If a device clock is suspect, timestamps contradict transaction links, or a tie could change the result, preserve the existing allocation and flag affected figures as pending review. Show the owner the movements and recorded times. Once the owner confirms the sequence, record that decision and recalculate. If the sequence remains uncertain, keep the review open. Clock checks are covered by D-G5. Confirming the order cannot supply a missing acquisition cost or resolve a separate stock shortage by itself.
- **Adjustment history.** Append linked differences without overwriting original entries. Use the previous effective cost, including earlier adjustments, when calculating the next difference. Preserve confirmed quantities, sale prices, payments and baki. Reconcile linked reversals against the corrected allocation so a reversed sale has no residual cost. Apply D-D8 to report dates and D-E3.3 to any provisional quantities. Show adjustments and review status only to authorized users.

**Example.** Start with 10 units at ৳100 each. A 9 AM restock adds 10 units at ৳120 each. A second phone sells one unit for ৳150 at 10 AM before receiving the restock at noon. The sale initially shows ৳100 cost and ৳50 gross profit. With reliable timestamps, the revised average is ৳2,200 ÷ 20 = ৳110. Link a ৳10 cost increase to the sale. Gross profit becomes ৳40 and the other 19 units are worth ৳2,090. Repeating sync creates no further adjustment.

**D-E3.3 · Provisional shortfall cost.** For sales exceeding recorded stock, allocate the verified cost of available units once. Estimate only the additional quantity at the last known weighted average cost for that product in that shop before the shortage. Use the original cost basis and the rounding rule in §5.1. If no reliable prior average exists, leave the affected cost and profit incomplete without an estimate.

Label the provisional cost and gross profit clearly on authorized screens and PDFs. Keep the estimate out of confirmed inventory values, cost totals, profit and margins. When the acquisition cost is verified, reconcile the original sale through a linked adjustment, preserve the calculation history and replace the provisional result once. A subsequent price change or an owner’s review of the stock conflict alone cannot verify the cost.

**Shortfall example.** Three bottles in stock at ৳30 average cost account for ৳90 of verified cost. Selling five at ৳40 each records ৳200 revenue. The extra two have an estimated cost of ৳60, giving provisional total cost of ৳150 and provisional gross profit of ৳50. Confirmed profit remains incomplete. If reconciliation verifies ৳64 for the two additional bottles, confirmed total cost is ৳154 and gross profit is ৳46.

**Worked example in BDT.** Assume all purchase costs are known.

| Event | Units left | Inventory value | Average unit cost | Cost of goods sold for this event | Gross profit for this event |
|---|---:|---:|---:|---:|---:|
| Buy 10 at ৳80 | 10 | ৳800 | ৳80 | — | — |
| Buy 10 at ৳100 | 20 | ৳1,800 | ৳90 | — | — |
| Sell 5 at ৳120 | 15 | ৳1,350 | ৳90 | ৳450 | ৳150 |
| Buy 5 at ৳110 | 20 | ৳1,900 | ৳95 | — | — |

The last purchase leaves the earlier sale's gross profit at ৳150. A full reversal of that sale now restores ৳450 of inventory value, bringing the balance to 25 units worth ৳2,350.

### 5.4 Batch expiry reminders

- **D-A3.9 · Approved.** The shop can configure its reminder days. Start with 30, 7 and 1 calendar day before expiry. An optional product schedule replaces the entire shop schedule for that product. For example, a one-day override for milk suppresses the 30-day and 7-day reminders for milk. Removing it restores the current shop schedule.
- Calculate each unresolved batch's reminder dates on the device using the shop's local calendar. Treat repeated day values as one reminder. Recalculate after an offline restart or a change to the expiry date or applicable schedule. Shop-wide changes leave custom product schedules intact.
- **Proposed handling of missed dates.** If a batch is entered after a reminder date, show its current status immediately in the list and schedule only reminders due today or later. Do not send a backlog of old reminders. Suppress future alerts when the batch is resolved.
- An alert means the recorded date needs attention. The shopkeeper must check whether any units of that batch remain. Sales reduce product-level stock without selecting a batch. A sale cannot automatically resolve a batch reminder.
- Resolving an alert changes only its status. It cannot deduct stock, record an expense or change moving weighted average cost. First-expired, first-out (FEFO) allocation is outside v1.

### 5.5 Customer repayment insights

**Customer identity (D-G2).** Generate the unique ID on the device at creation and preserve it through edits, restart and synchronization. Bind sales, debts, allocations, payments, advances and history to the selected ID in the current shop. Names, nicknames, phone numbers and notes may be missing where optional or shared by several people. Never use them to merge records automatically. If two devices create same-name customers offline, preserve both IDs and their separate ledgers. Editing a name or phone number never moves transactions between customers.

Use only the selected customer's ledger in the authenticated shop. Calculate the figures locally, apply linked reversals once and refresh after synchronization. Show when the figures were calculated and whether changes are pending. Never combine customers by name or phone number across shops.

| Measure | Interpretation |
|---|---|
| Total credit received | Sum manual credits and the unpaid portion of each sale through its linked baki entry. Exclude all amounts paid at checkout. Display any opening debt separately so a carried balance cannot look like new credit. |
| Total repaid | Count only amounts applied to debt. Exclude the portion held as an advance (D-D5). |
| Last payment date | Show the shop-local date of the latest valid payment. If it is reversed, use the preceding valid payment. Show “No payments recorded” when none remain. |
| Average repayment time | Show the amount-weighted average in days and the number of eligible repayment allocations, including partial repayments (D-D10.1, D-D10.3). |
| Overdue frequency | Show the count of debts that missed their deadlines, the count of debts whose deadlines have passed and the resulting percentage (D-D10.2). |

**D-D10.1 · Amount-weighted average repayment time.** For each eligible repayment allocation, count the shop-local calendar days from the debt date to the repayment date. A same-day repayment takes zero days. Multiply the amount applied in poisha by those days. Sum these products across eligible allocations for this customer and divide by the total poisha applied in those allocations. Keep the calculation exact until display.

**D-D10.3 · Eligible repayment history.** Include each confirmed allocation from §5.6 once, as soon as it is applied to a debt. Include paid installments even when that debt is still open. Later payments add only their own allocations. If a payment covers several debts, use each debt’s own start date and its portion of that payment. Exclude unapplied advances, reversed allocations and amounts still unpaid. When the denominator is zero, show N/A with the reason.

For example, Rahim repays ৳200 of a ৳1,000 debt after 5 days and ৳800 after 20 days. His weighted average is (200 × 5 + 800 × 20) ÷ 1,000 = 17 days across two allocations.

In a separate example, Rahim settles a ৳600 debt after 10 days and repays ৳400 of a second ৳1,000 debt after 5 days. His average is (600 × 10 + 400 × 5) ÷ (600 + 400) = 8 days. The remaining ৳600 stays outstanding and contributes no weight until repaid.

**D-D10.2 · Overdue frequency.** For the selected customer in the current shop, count each valid debt once if its due date is earlier than today in the shop’s timezone. This is the denominator. Exclude reversed debts, debts due today or later, and all debts without a due date, including undated opening balances. If no deadlines have passed, show N/A with the reason.

For the numerator, count each of those debts that had any unpaid amount when its due date ended. Use the valid allocations through that date. An installment paid on time only covers the amount allocated. A debt settled late and a debt still overdue each count once, regardless of the number of installments. A later settlement clears the outstanding amount while preserving the missed deadline in this measure. Recalculate after linked corrections.

For example, six debts settled on time, two settled late and two still overdue give 4 of 10, or 40%. Settling one of those two remaining debts today leaves the frequency at 40% and reduces the number currently overdue to one.

**D-D6.2 · Overdue cutoff.** Use the calendar date in the shop’s timezone. For each debt with a due date, count only the unpaid portion as overdue when the local date is later than the due date. Apply this rule at the start of the next calendar day, including offline. Exclude debts with no due date, fully settled debts and reversed debts. A ৳1,000 debt due 20 December with ৳300 repaid that day contributes ৳0 overdue on 20 December and ৳700 overdue from 21 December until another payment or correction changes it.

Use the confirmed allocations in the ledger, repayment insights, reports and Ask Hisab (D-D6.1). Apply the same cutoff to each debt in every view. Distinguish a historical late payment from money still overdue today. Show unavailable measures as N/A with a reason when there is no eligible history. Keep these insights off customer receipts and out of research exports.

### 5.6 Payment records

- A payment method identifies how the customer paid. Baki identifies what the customer still owes. A digital payment at checkout contributes to the amount paid. A digital repayment reduces the selected customer’s baki and updates repayment insights. Neither digital amount enters the physical cashbook or creates a wallet balance.
- Store the method as a stable code independent of display language. Keep any external transaction reference separate from internal sale, reversal and sync IDs. A missing reference must never block confirmation. Never use a provider reference as the sync deduplication key.
- Commit and sync payment details atomically with the sale or repayment. A linked reversal offsets the original method once. Exclude external payment references from research exports and logs.
- **D-D6.1 · Repayment allocation.** Apply the portion repaying debt to the selected customer's open debts in the same shop. Start with the earliest due date, then proceed through later dates before undated debts. Allow the operator to select a different open debt first, including one without a due date. Apply any remainder in the default order. Show the proposed allocations before confirmation.
- Cap each allocation at the unpaid amount on that debt. Their sum must equal the amount applied to debt. Exclude any confirmed advance (§5.6, D-D5). Save and sync the debt IDs and allocated amounts atomically with the payment. Preserve the confirmed allocation through restarts and sync retries. Reverse the original allocations when reversing a repayment. Keep conflicting offline allocations for owner review under D-F5. Do not silently move a payment to another debt.
- **D-D7 · Reversing a repaid credit sale.** Cancel the unpaid portion and account for the full amount of later repayments still allocated to that sale. Require one confirmed outcome for that amount. Record an actual refund with its method, or keep the money as an advance for the same customer in the same shop. A recorded digital refund follows UC17. Retaining an advance creates no new receipt. Preserve allocations to other debts and any pre-existing advance. Keep the reversal of original checkout payments separate from the treatment of later repayments.
- Save the reversal and selected outcome as one atomic group with the original references. Sync retries must never repeat a refund, credit an advance twice or restore stock twice. Preserve each original payment and its allocation history.
- **D-D5 · Confirmed customer advances.** For an excess repayment, require the warning and confirmation in UC04c. Apply only the outstanding amount to debt. Record the remainder as an advance for that customer in that shop. The two portions must equal the amount actually received. Save and sync them together under one payment identity. Count the full receipt once in its payment method. Neither portion creates sales revenue. Show advances separately and never subtract one customer's advance from another customer's outstanding debt.
- Keep the positive checkout allocation rules in D-D3. D-D5 covers repayments. D-D11 covers cash tendered and change at checkout. If the excess becomes apparent only when offline repayments meet at sync, preserve the records and resolve under D-F5 without assuming the operator confirmed an advance.
- **D-E4.1 · Customer returns.** Validate positive return quantities against the original sale lines, accounting for earlier confirmed returns. Use the stable sale line ID, original unit, conversion and recorded price (D-G3). Never substitute a later catalog price. Cap cumulative adjustments at the original recorded line amount. On the last eligible quantity, allocate the remaining poisha so partial returns sum exactly to the original line total. A free item carries zero monetary value. A reversed sale cannot also be returned.
- **D-E4.2 · Condition of returned goods.** For each line require nonnegative resellable and damaged quantities that sum exactly to the accepted return quantity. Apply the product’s conversion and precision rules. Both portions count toward the cumulative return limit and monetary adjustment. Increase available stock only by the resellable portion. Automatically record the damaged portion through the inventory loss workflow with damage as the reason. Link the loss to this return to prevent a second deduction from existing sellable stock.
- Reverse the cost of goods sold attributable to the returned units once. Apply the loss rule in D-E2.3 once to the damaged portion. Preserve missing-cost flags and existing permissions for loss and valuation records. The loss itself has no cash effect.
- **D-E4.3 · Return settlement.** Reduce the outstanding baki linked to the original sale by the lesser of that balance and the return amount. Leave unrelated debts and existing repayments intact. If the return is fully absorbed by the debt, create no refund or advance. Otherwise require the operator to confirm one outcome for the remainder. An advance belongs to the identified customer in this shop. The debt reduction plus the refund or advance must equal the return amount in integer poisha.
- Record an actual cash refund once as cash out. Record digital refunds under UC17 without changing physical cash. Neither reducing baki nor retaining an advance moves cash. The reduction in debt is a return adjustment and adds nothing to repayment totals.
- Save the linked return and its effects atomically. A repeated sync of the same return must apply once. Require owner review of overlapping offline returns that exceed the remaining quantity under D-F5. Retain the original transactions. Never merge individual fields of a return.
- **D-D2.1 · Free items.** Require a positive quantity, a recorded reason and explicit confirmation for a free item. Record its sale price and line total as zero. Allocate payments and baki only against the charged portion. An entirely free sale has no payment, cash movement or credit entry. Commit and sync the reason, free lines, stock movements and cost allocations with the sale. A reversal restores the original quantities and costs once.
- **D-D11 · Optional cash received.** Offer the field only when the sale includes a cash payment. When supplied, calculate change in integer poisha as cash tendered minus the cash portion allocated to this sale. Recalculate when the operator changes the tender or allocation. If tender is below the allocated cash portion, ask the operator to correct the amount or update the split before confirming. Save the optional tender with the sale for offline receipt generation.
- Apply only the allocated cash to the cashbook and payment totals. For a ৳370 sale split between ৳270 cash and ৳100 digital, ৳500 tendered gives ৳230 change. The cashbook increases by ৳270 and sales by ৳370. Change creates no advance, extra income or separate expense.
- **D-D3 · Split checkout.** For a sale, enforce `sum(checkout payments) + new baki = sale total` in integer poisha on both Android and the server. The sum of an empty payment list is zero. Each payment allocation must be positive and new baki must be nonnegative. Reconcile against the final sale total after line rounding. Never silently turn an unallocated amount into debt.
- Write exactly one linked credit entry for the unpaid portion when it is positive. A fully paid sale creates no credit entry. Checkout payments are separate from subsequent repayments. Aggregate payments by sale before joining to line items so that multiple payment rows cannot multiply quantities, revenue or cost.

## 6. Offline synchronization and backend protocol

### 6.1 Required algorithm

**Shared write path (D-F1).** Whether online or offline, save each ordinary business operation and its outbox entry together on the device. Send queued operations through the same `POST /sync/push` endpoint. This includes product and customer edits, sales, returns, stock movements, baki, payments, cashbook entries and their corrections. Online saves can trigger sync immediately. They still use the queue.

A batch may contain several operations. Keep each operation’s linked effects together through validation, server commit, acknowledgment and pull. For example, a split sale travels with its lines, payments, stock movements and any linked baki. The server must never accept part of the sale or process its effects again as independent writes. Separate routes remain for reads, authentication, account and device administration, and the restricted owner review flow in §6.4.

On reconnection, automatically revalidate the operator's authorization before sending pending work. Renew the offline period under §4.4 only when the server confirms access. Background revalidation and sync cannot unlock a profile awaiting local authentication after expiry. If a password reset, session expiry or voluntary sign-out ended the session, pause ordinary sync for that profile until fresh sign-in (§§4.1.11–4.1.13). Keep its queue and retry identifiers intact. Another operator's sign-in cannot authorize those records. When suspension or revocation applies, route affected transactions through §6.4. An owner decision authorizes only the specific transactions reviewed.

Keep a split sale and all its effects together in the local commit, server transaction and pull response. Deduplicate the entire operation on retry. If any allocation fails validation, never apply a subset. Preserve a locally confirmed sale for explicit reconciliation if the server rejects it.

Sync batch expiry records, manual resolutions, shop reminder settings and product overrides through the shop outbox. Apply revision checks to settings changes. Recalculate reminders locally after sync. A duplicate sync must neither reopen a resolved alert nor duplicate an incoming stock movement or reminder.

Apply the same outbox, deduplication and recovery rules to manual cashbook entries and their reversals. Under the proposed design in §5.2, automatic receipts travel only with the originating sale or payment. Sync retries, receipt exports and restoring a backup must never create a second cash movement.

```text
BEGIN local database transaction
  check the active operator’s access and capture operator_id for this operation
  if confirming a draft:
    verify the active shop and operator match the request
    if the operation ID already committed for that shop and operator, return the existing result without writes
    require a live draft matching the operation ID, shop, operator and expected revision
  validate business operation and construct globally unique IDs, retaining the draft operation ID when present
  append all financial and stock effects / update mutable records
  insert persistent outbox event(s) for the same atomic business operation
  delete the matching draft, if present, in this same Room transaction (D-H8)
COMMIT
show Saved on device

When network is available:
  check access and separate transactions that require owner review under §6.4
  after authentication, check the shop recovery generation and device cursor before ordinary push or pull (D-F8, D-F6)
  if the generation is stale, preserve queued work and follow the coordinated restore procedure in §10.3
  if deletion history is missing, complete a full resync and reconcile pending work first
  send eligible operations to POST /sync/push in dependency-aware order
  server verifies session, shop, original operator, permission for the operation and event payload
  check the event ID and operation details together within the authorized shop (D-F2)
  return the original result for an identical retry
  reject changed content under an accepted ID and persist the conflict for owner review
  apply a new valid operation and record its ID and effects atomically
  persist the new operation’s acknowledgement and change-log cursor in that same transaction
  client marks acknowledged only after valid response is durably recorded
  pull changes after last cursor; apply locally and advance cursor atomically
  acknowledge the durable cursor to the server for this shop and device
  retry temporary failures automatically with capped exponential backoff
  on the fifth consecutive temporary failure notify the user and continue retrying
```

An event envelope contains event_id, operator_id, entity_type, entity_id, operation, payload, base_revision for mutable updates/deletes, and client timestamp. The server derives shop_id from the authenticated session for the selected shop, checks the queued shop matches it and verifies the original operator’s authority for that shop. Keep queues, cursors, device permissions and recovery generations isolated by shop even under the same owner account. Supplied identifiers alone grant no access. Apply §4.3 when the active profile has changed. Apply D-F2 in §6.3 when an accepted event ID appears again. A server crash after commit but before ACK must be recoverable. Local pending events survive application/phone restart. Preserve unsent local edits and their base values during pull, then reconcile them under D-F4.

**Temporary sync failures (D-F3).** While work remains eligible, retry temporary failures such as timeouts automatically with increasing delays up to a maximum delay. There is no fixed attempt limit. Count one failure per failed sync attempt for the affected queue, regardless of how many records it contains. Waiting offline, waiting for a dependency or waiting for sign-in does not count as a failed attempt. Keep the count across restarts. Notify the user on the fifth consecutive temporary failure and keep the warning visible without repeating it on each retry. A successful sync of the affected work clears the warning and resets the count.

**Retry now** requests another attempt as soon as connectivity and authorization allow. Reuse the pending work and original IDs. Coordinate manual and scheduled attempts so repeated taps cannot run overlapping syncs. A manual attempt follows the same counting and recovery rules. Apply the existing access, conflict, validation and review rules separately. Permanent rejections do not enter the temporary retry loop.

Keep prerequisites ahead of dependent operations. For example, if a new customer is pending, hold a credit sale for that customer while independent sales continue. Resume from durable acknowledgments and the last committed pull cursor. Apply whole operation groups in commit order, saving each page and its cursor together. A late commit must remain reachable under §6.3.

### 6.2 Endpoint contract outline

The Phase Guide names the pull route. D-F1 selects one shared push route for ordinary business operations. These are build specifications. Other route names below are proposals.

| Endpoint | Purpose |
|---|---|
| Shop registration and device enrollment (paths pending) | Register each independent shop under its owner account and authorize the device for that shop online. Distinguish a new shop request from a retry of the same registration (D-G1). |
| Owner registration and email linking (paths pending) | Require a mobile number for registration. Link an optional email to the same owner. Enable email sign-in only after verification. |
| Employee account creation and mobile linking (paths pending) | Check the owner's shop membership and authority to create employees. Enforce username uniqueness within that shop. Allow the employee to link and verify a personal mobile number. |
| `POST /auth/login` | For owners, check the password with either verified identifier and require the additional OTP step for a new device. For employees, check the individual password with either identifier route in §4.1.2 and confirm device approval for that employee. Grant shop access only after the required authentication succeeds. |
| Employee device approval (path pending) | Accept an authenticated decision from the relevant shop owner on the requesting phone or an authorized owner device. Check that both paths resolve the same employee and device request. Allow the requesting phone to retrieve its confirmed status after interruption. |
| Employee and device access management (paths pending) | Let the shop owner list authorized devices and last connections, inspect access history, suspend or reactivate employees and revoke access at each scope in §4.5. Record each confirmed change once, including after a retry. |
| Field conflict review (D-F4) | Show the shop owner the competing values for each disputed field and record the chosen value against the latest revision through the shared write path. |
| Financial conflict review (D-F5) | Show the shop owner the original transaction, all competing operations and effects already posted. Validate the decision through the shared write path and return the outcome for each operation. |
| Operation ID conflict review (paths pending) | Let the shop owner compare both versions and record the outcome under D-F2. Keep ID conflicts out of the batch approval flow in §6.4. |
| Transaction review (paths pending) | Keep submission for review separate from ordinary sync. Only the relevant shop owner can inspect the queue, approve one or several selected transactions, or reject one with a reason. Return an outcome per original operation ID and preserve the audit history (§6.4). |
| Account verification codes (paths pending) | Support SMS delivery for the approved purposes in §4.1.6. Confirm verification only after validating the code for the intended account and purpose. |
| Owner password reset (paths pending) | Offer the verified contacts in §4.1.8. Deliver a recovery code to the selected contact and accept a new password only after successful verification for that owner and purpose. Preserve existing account and shop identifiers. |
| Emergency owner recovery (paths pending) | Issue emergency codes at setup. Validate an unused code for the existing owner, verify the replacement number, and complete recovery once. Keep these checks separate from ordinary password reset and device enrollment. |
| Employee password reset (paths pending) | Accept either a verified employee recovery code or reset authorization from the relevant shop owner (§4.1.10). Let the employee set the new password. Keep reset authorization distinct from permission changes and device approval. |
| Online session renewal | Renew active, authorized sessions automatically within 90 days of password sign-in (§4.1.12). At the deadline reject both use and renewal until a fresh password sign-in. |
| Session invalidation after password recovery | On successful owner or employee password reset, invalidate all prior sessions and renewal credentials for the affected account (§4.1.11). Require a new sign-in on the recovery device too. |
| Owner device verification (path pending) | Offer eligible channels under §4.1.7. Resolve the chosen destination from verified owner records and send one code through the selected channel. Complete enrollment only after validating the OTP for that enrollment. Preserve the original shop and account on retry. |
| `GET /health` | Authenticated development check in P03, task 03.07 |
| `POST /sync/push` | Sole upload route for ordinary business writes. Accept batches of complete operations and report outcomes, duplicates and revision conflicts per operation (D-F1). |
| `GET /sync/changes?after=<cursor>` | Ordered pages with next cursor, initial snapshot and full resync for missed deletions or a superseded shop recovery generation (D-F6, D-F8) |

Proposed response categories: `APPLIED`, `ALREADY_APPLIED`, `OPERATION_ID_CONFLICT`, `REVISION_CONFLICT`, `AUTH_INVALID`, `VALIDATION_FAILED`, `SYNC_PENDING`, `FULL_RESYNC_REQUIRED`. Stable machine-readable identifiers map to equivalent Bangla/English messages. Specify paging, payload size, retry classification, protocol version, dependency handling and error response shape before coding.

### 6.3 Conflict semantics and hard problems

**Duplicate and changed operations (D-F2).** After authorization, compare the submitted operation with the accepted record for that shop and operation ID. Compare the original operator, operation type, target, base revision where applicable and all linked business details. Ignore transport differences such as batch position or retry count.

- **Same ID and same details.** Return the original outcome. A lost acknowledgment or simultaneous retry must produce only one set of effects.
- **Same ID and changed details.** Reject the entire changed submission, preserve both versions and require review by the shop owner. Keep the accepted operation intact. Record the conflict durably before responding. Repeated delivery of the same rejected version returns the existing conflict without duplicating or reopening it. Preserve any distinct changed version for review.
- **Different IDs.** Equal amounts alone do not establish duplication. Apply normal validation to each operation.

Show the submitting device that the changed version was rejected and awaits owner review. Stop automatic retries of that version. Reconcile any local effects to the accepted record once, keeping the rejected details available for review. Hold dependent work that needs the disputed details and continue unrelated sync. The owner can close the review with the original intact or initiate an authorized, linked correction with a new ID. Review never overwrites the accepted record or posts the rejected version. Record the owner, action and decision time.

For example, after a sale of ৳500 is accepted, a submission of ৳700 under the same ID leaves the accepted sale at ৳500. Both versions are available to the owner. No extra cash, stock or baki movement is posted.

**Cash openings (D-D9.3).** Detect conflicting amounts by shop and business day. A retry of the same operation has no additional effect. Keep each distinct submission and its discrepancy record. Sync order cannot decide which amount prevails. Enforce owner-only selection on the device and server, record the decision and synchronize it to all devices. Recalculate cash from the selected opening and each subsequent movement exactly once. Preserve the original history through retries and restarts.

**Customer opening balances (D-D4.3).** Check locally before saving and enforce the same rule atomically on the server. A retry of the same operation returns its original outcome. If two offline phones create distinct openings for one customer in the same shop, prevent a second active posting during sync. Preserve the conflicting record for resolution, show the conflict and reconcile both devices to a single opening effect. Keep the original operation IDs and linked repayments intact.

**Concurrent offline sales (D-E3.2).** A shortage visible at checkout follows D-E3.1. If a shortage first appears when offline devices synchronize distinct, authorized sales, commit both valid sale groups once. Preserve their original operation IDs, operators, payments, stock movements and any linked baki. Show the resulting negative balance and open a conflict for explicit review by that shop’s owner. Retries and repeated pulls must preserve the same conflict and its review status.

Record the reviewing owner, review time and affected sale references. Review alone creates no sale reversal or inventory movement. Resolve any discrepancy through the applicable linked correction, restock or physical count. Keep the actual negative balance visible until the recorded movements resolve it. The authorization rules for suspended or revoked access in §6.4 still apply.

**Shop profile sync (D-G8).** Store confirmed profile changes and their outbox operations together. Apply shop authorization on the device and server. Sync profile fields, visibility controls and logo versions within the originating shop. Use D-F4 for concurrent edits. Keep the logo available locally and include the necessary versions in the shop’s encrypted backup. A missing logo must never block recording a sale or repayment.

**Concurrent edits to products, customers and shop settings (D-F4).** Reject a stale write with REVISION_CONFLICT. Keep the pending edit and its original base values when fetching the latest accepted revision. Compare the original, local and current values for each editable field.

- If only one device changed a field, keep that change automatically. If both selected the same value, keep it once.
- If both changed the same field to different values, retain the accepted value while the owner reviews the original and both proposed values. Preserve the operators and source operations. Only the shop owner may resolve the disputed field. Record the choice and decision time and sync the result to all authorized devices.
- Apply independent changes without waiting for unrelated disputed fields. Recheck permissions and validate the combined record, including linked fields such as unit and price. If the combination would be invalid or the common base cannot be verified, preserve the pending work and surface the validation problem. Never infer a winner from timestamps.

Submit each resulting change against the latest revision with a fresh operation ID under D-F1–2. If another edit arrives first, repeat the comparison. Replaying a pull or an acknowledgment must not erase pending edits, duplicate a review or reapply an accepted change.

For example, both devices start from a price of ৳100. One changes it to ৳120. The other changes the product name and sets the price to ৳110. Apply the name change automatically and ask the owner to choose between ৳120 and ৳110, regardless of sync order.

**Selling-price changes (D-G7).** Commit the local price edit, its history entry and the outbox operation together. Preserve each confirmed change across offline edits and retries. On the server, apply the accepted price and its history atomically, deduplicating by operation ID. Keep the original operator and event time even if another profile is active when sync runs. Use accepted product revisions to order changes. A free sale line, a purchase-cost edit or a restock alone creates no selling-price change.

Under D-F4, keep disputed prices visible for resolution. Only actual changes to the accepted selling price enter its confirmed history. If the owner selects a competing price, link the original proposal and owner decision to the change from the previously accepted value. If the accepted value stays the same, retain the review record without adding another price change. Keep private reasons and operator details out of customer receipts.

**Concurrent financial transactions (D-F5).** Apply D-F2 first for repeated operation IDs. For distinct IDs, compare each complete operation against the current state of the original transaction in the same shop. Validate and commit each group atomically, including all linked effects of split or full-credit sales. Preserve each submission and its history. Field merging under D-F4 does not apply to financial transactions.

- **Equivalent reversals.** Enforce one effective reversal per original transaction even when devices submit simultaneously. Automatically mark a second reversal as already reversed only when it targets the same original, has identical business effects and there is no uncertainty about separate refunds or other real-world movements. Link both submissions to the applied reversal. Never repeat a cash, stock, cost, baki, loss or advance adjustment. Different outcomes, intervening repayments or possible separate refunds require owner review.
- **Competing repayments.** Preserve each distinct payment and its confirmed allocations. Two receipts for the same amount may both be genuine. If both fit the debt, process them normally. If the allocations exceed the amount owed or a reversal changes the debt, require owner review. For example, two ৳500 payments against ৳500 owed can settle only ৳500 of that debt. Show both receipts to the owner. Verify the money actually received and require explicit confirmation before recording any excess as an advance (D-D5). Never infer a second payment or refund from the conflict alone.
- **Conflicting returns.** Require owner review if the combined returns exceed a sale line’s remaining quantity or value, conflict with a reversal or dispute the settlement. For two returns of two units each against three sold, retain both submissions and flag the excess. Never silently trim a return or post part of its stock, loss, refund or baki effects. Apply D-E4.1–3 to the confirmed resolution.

**Owner reconciliation.** Show accepted effects separately from disputed local entries. Preserve accepted history, hold unresolved operations and their dependents, and continue unrelated sync. The owner verifies what happened and records a decision. Revalidate against current balances and quantities, applying any necessary corrections as new linked operations. Require the confirmations in §5.6. Reconcile local effects exactly once across devices. A retry must neither duplicate a review nor repeat its outcome. Access restrictions and the separate approval requirements in §6.4 still apply.

**Cost reconciliation after late sync (D-F9).** Preserve event times, server receipt times and movement references. A late arrival can change the costing sequence in §5.3.1 without changing the pull cursor order. Synchronize linked adjustments and owner decisions as durable, deduplicated changes. Recheck the source history before committing a calculation so concurrent recalculations or another delivery of the same movement cannot apply the same difference twice. Continue unrelated sync during review.

A pull cursor needs a stable order that reflects committed changes. A sequence allocated before commit can let readers miss a late-committing transaction. Synchronizing a deletion replicates it. Backups independently support recovery of an earlier state (§10.3).

**Deletion markers and full resync (D-F6).** For a deleted product or customer, keep the sync marker until every active device for that shop has acknowledged the deletion or 90 days have elapsed since the server committed it, whichever comes first. Count enrolled devices that remain authorized for the shop, including temporarily offline phones. Revoking a whole device removes it from the acknowledgment requirement. Removing one employee from a shared phone leaves other authorized profiles intact. Temporary offline access expiry alone does not revoke a device.

1. **Acknowledge durable changes.** A device acknowledges a deletion only after committing the change and its cursor together, or installing a complete snapshot covering that change. Sending a page or seeing a phone connect is insufficient. Repeated acknowledgments are harmless.
2. **Retire the marker.** When either retention condition is met, remove the marker and advance the shop’s minimum safe cursor atomically. Keep that boundary even after the marker is gone. Preserve financial history, transaction references and unsent work. The 90-day limit applies only to sync markers.
3. **Detect missed changes.** Check the device’s actual durable cursor against that boundary before accepting ordinary uploads or serving incremental changes. A device behind the boundary must perform a full resync, even if it was subsequently reauthorized. Reject stale edits to missing records. Never recreate a deleted record from a stale update.
4. **Refresh safely.** Keep the encrypted pending queue, original operation IDs, operators, base values and review records intact. Stage the current authorized shop snapshot with its matching cursor. Install both atomically, resume later changes and reconcile pending work under D-F1–5 and §6.4. Preserve transactions referencing deleted items for reconciliation. An interrupted refresh can restart without losing unsent work or posting it twice. A full resync retrieves the current state and never rolls the shop back to an earlier backup.

### 6.4 Owner review after suspension or revocation

**D-C4.4 · Individual review and selected batch approval.** Hold all locally confirmed transactions still awaiting sync within the affected scope in §4.5. Check original operation IDs and details under D-F2 first. Reconcile an identical committed transaction exactly once after a lost acknowledgment. Send changed versions of accepted IDs to conflict review, outside the approval queue. Keep unaffected profiles on the normal sync path.

1. **Collect for review.** Preserve the original records on the source device. When it reconnects, provide a restricted route to submit the affected records to the shop's review queue without restoring ordinary access, accepting new business writes or exposing shop data to the revoked profile. Records held only on an unreachable phone cannot appear on another device until recovered or transmitted. Keep this restricted submission separate from ordinary push (D-F1). Apply D-F2 to duplicate submissions and D-F3–4 to dependencies and conflicting edits.
2. **Show what is pending.** Display the operator, device, recorded timestamp, transaction details and totals, including the count and total of the selected items. A device timestamp alone cannot authorize a transaction. Distinguish locally recorded effects awaiting review from accepted shop totals. Neither a retry nor reactivation automatically approves queued items.
3. **Apply decisions.** The owner can approve or reject individually or approve selected items together. Each transaction remains a complete unit, including all split payment, stock, cost, cash and baki effects. Validate dependencies and business rules before posting. If a dependency is unresolved, keep the affected operation visible for reconciliation. Show a result for each selection and leave unselected items pending.
4. **Preserve history.** Record each decision once with the owner and decision time, retaining the original operator and operation ID. Require and retain a reason for each rejection. Preserve the rejected record and exclude its effects from accepted totals. When reconciling the local ledger, account for effects already recorded locally so approval never posts them twice and rejection leaves a traceable correction. A review decision does not lift the suspension or revocation.

**Example.** A cashier records 20 independent sales of ৳100 each offline. The owner revokes access before sync. The owner selects 15 for approval, approves two individually and rejects one with a reason. The accepted sales total ৳1,700, one rejected sale accounts for ৳100 and two pending sales account for ৳200. The review history accounts for all 20 original sales.

## 7. Bangla/Banglish intelligence: Ask Hisab

### 7.1 Scope and intent catalog

**D-A3.1 · Typed input only in v1.** Shopkeepers type questions or transaction requests in Bangla, Romanized Bangla (Banglish) or mixed Bangla–English. Ask Hisab processes the text offline. The app does not request microphone access, record audio or run speech recognition. Voice queries and spoken transaction entry are deferred beyond v1.

This is a small-domain text understanding system, not a generative chatbot. The source of truth is the local database. Use transparent matching, parameterized queries and templates. Proposed behavior: return a clarification or an unsupported-query response rather than fabricate a number.

| Intent | Example input | Expected output type |
|---|---|---|
| GET_STOCK | `coke stock koto` / `চিনি কত আছে` | Product and remaining quantity with unit, or “Stock not counted yet” |
| GET_CUSTOMER_BAKI | `rahim er baki koto` | Customer and outstanding amount |
| GET_OVERDUE | `কার কার টাকা বাকি আছে নির্ধারিত তারিখের পর` | Customers with unpaid amounts past their due date in the shop’s timezone (§5.5) |
| GET_TODAY_SALES | `ajke koto sell hoise` | Today's sales total |
| GET_PERIOD_SALES | `গত সপ্তাহে কত বিক্রি` | Resolved business dates and computed sales using the shop’s period settings (D-G5, D-H3) |
| GET_LOW_STOCK | `কোন পণ্যের স্টক কম` | Counted products meeting either low-stock condition, with reasons (§8.3, D-E5) |
| GET_PREDICTED_STOCKOUT | `kon jinis shesh hoye jabe` | Estimated stockout within 30 shop days, no stockout predicted in that period, or an explanation of missing data (D-I1) |
| GET_REORDER | `চিনি কত কিনব` | Suggested purchase with demand over the supplier lead time plus the ordering interval, safety percentage and its source, extra quantity and any minimum or pack adjustment (§8.3) |

Examples are for development only. P11 connects the first five query intents to local records and adds the three form shortcuts below. P12 connects the remaining three query intents after forecasting and replenishment are available. Resolve sales periods in the shop timezone using D-G5. Use the local calendar date for due and overdue questions. Under D-D6.1, suppose a customer owes ৳100 from Monday with no due date and ৳100 from Tuesday due Wednesday. A ৳100 repayment clears the Tuesday debt by default, leaving ৳100 outstanding with no due date. Manually selecting Monday instead leaves the Tuesday debt unpaid. Both cases leave ৳100 outstanding. Only the second shows ৳100 overdue from the start of Thursday (D-D6.2). For a newly counted product with no sales history, GET_LOW_STOCK uses the manual threshold if one is set (§8.3, D-E5).

**Reporting weeks (D-H3).** Each shop can select any weekday as the start of its reporting week. Default to Saturday. Resolve the current business date using the shop timezone and cutoff (D-G5), then find the most recent occurrence of the selected weekday on or before that date. The week begins at that business day’s start and ends just before the next week begins.

- “This week” runs from that start through the current reporting cutoff. “Last week” (গত সপ্তাহ) is the immediately preceding complete reporting week. Show the resolved date range with the total.
- Use the same rule in Ask Hisab, Home, reports and their PDFs. Use the saved shop setting offline and sync changes within that shop under D-F4. Changing the setting regroups weekly views without modifying transactions, saved PDFs or calendar-based deadlines. Keep the rolling 7-day and 28-day Product Trends comparisons in §8.5 independent of the week start.
- For a Saturday start and a 04:00 business-day cutoff, Saturday 19 December 2026 at 03:59 is still part of Friday’s business day. At 04:00 the new week begins and “last week” covers business dates 12–18 December.

**Typed transaction requests (D-H2).** Keep the eight query intents above. Recognize the following requests offline and route them to the existing screens. These examples illustrate the intended behavior for development.

| Example | Form | Suggested fields |
|---|---|---|
| `2 ta coke bikri` | New Sale | Two units of the matching Coke product. Clarify the size or unit if ambiguous. |
| `Rahim ke 500 taka baki` | Add Baki | Rahim and ৳500 of new credit. Confirm the customer selection. |
| `Karim 200 taka dise` | Receive Payment | Karim and ৳200 received. Confirm the customer, payment method and allocation. |

Check the active shop, operator and permission before showing matches or opening a form. Recognize the difference between asking how much Rahim owes and asking to add credit. If the intent is unclear, request clarification. Leave missing fields for the operator and explain unsupported requests. Never infer an identity, payment method or confirmation from ambiguous text.

Keep the proposed values editable. Sending text, selecting a match, opening the form or canceling must leave sales, stock, cash, baki and the sync outbox unchanged. Before saving, recheck the shop, operator, current permissions and all normal form validations. Apply the existing price, quantity, shortage, amount, allocation and advance rules. Only explicit confirmation in the standard form may commit the operation through its normal atomic save path. Do not carry a draft into a different shop or operator profile.

**Reply language and digits (D-H4).** Each operator can choose how Ask Hisab answers, independently of the app language. Apply these choices offline to answers, clarification prompts and unsupported-input messages. Keep the normal transaction forms in the app language.

| Reply mode | Behavior |
|---|---|
| Automatic | Follow the question’s script. Use Bangla for Bangla or mixed Bangla–Latin text and English for Latin-only text, including Banglish. Ignore digits and punctuation when identifying the script. Use the app language for clarification if neither script is present. |
| Always Bangla | Use Bangla for replies regardless of input script. |
| Always English | Use English for replies regardless of input script. |

Choose Bangla digits (০–৯) or Latin digits (0–9) separately for generated amounts, quantities and dates. For example, a Banglish query about Rahim’s balance can receive “রহিমের বাকি ৳৫০০।” or “রহিমের বাকি ৳500।” with Always Bangla. Format the same underlying value in all modes. Never rewrite digits inside stored names, product labels, IDs or references. Changing either preference leaves the input, calculations, permissions, receipt language and ledger unchanged.

### 7.2 Pipeline

```text
raw input → Unicode normalization → case normalization → digit normalization
→ tokenization → Romanized Bangla spelling normalization → alias matching
→ intent candidates → entity, quantity, amount and date extraction → permission and ambiguity checks
  question → local parameterized database query → factual result → reply mode and digit formatting (D-H4)
  transaction request → editable form → normal validation and explicit confirmation
  unclear or unsupported input → clarification or explanation
```

**Product and customer matching (D-H5).** Search offline within the active shop and the operator’s permissions. Keep the original text for display and script detection. Normalize Bangla digits for parsing, and retain size, unit and quantity distinctions. Use the following order.

1. Look for complete normalized names, nicknames and registered aliases. Prefer a specific full phrase over a shorter match inside it. Keep distinct records separate even if their names normalize to the same text.
2. Recognize common Banglish spelling variants and transliterations across Bangla and Latin scripts. Use bounded approximate matching for likely typing errors. Compare candidates by stable record ID so several spellings of the same record count once. Never merge records or save a new alias because of a guess.
3. For a question, use the record automatically only when the evidence identifies a single clear match. A lone weak suggestion is insufficient. When several matches are plausible, show only authorized identifying details and ask the user to choose or refine the name. With no reliable match, ask for a clearer name or spelling. Withhold balances, stock figures and transaction suggestions until the ambiguity is resolved.
4. For a transaction request, pass resolved suggestions through D-H2 and D-G2. Always require explicit customer selection for customer-linked actions and explicit confirmation in the standard form. Clarifying, canceling or failing to match changes no business records.

For example, “Rohim” can identify “রহিম” if the match is clear. If Rahim, Rahim Uddin and Rahima are all plausible, request clarification. If two sizes share the alias “Coke”, ask which size. Keep private notes out of replies. Use intent-specific handlers and parameterized queries. Tune matching rules on development examples only and freeze them before independent evaluation (§16.3).

### 7.3 Research baselines and robustness

**Comparative evaluation (D-H6).** Evaluate Ask Hisab on independently written Bangla, Romanized Bangla and mixed-script questions. Use the same queries, shop records, permissions, hardware and scoring rules for each configuration. Choose the release configuration using development data only. Compare the complete matcher with an exact keyword and name baseline, then with four versions of the complete matcher, each omitting one capability.

| Capability omitted | What the comparison measures |
|---|---|
| Text and digit normalization | Whether different digit forms, capitalization and spacing change understanding |
| Transliteration and Romanized spelling rules | Whether queries can find the same item or person across scripts and common spellings |
| Stored alias matching | Whether shop-specific product aliases and customer nicknames improve identification |
| Approximate matching | Whether tolerating small spelling errors resolves more queries without increasing wrong matches |

Keep permissions, identity checks and confirmation rules active in every version. Report the change in correct answers, wrong identities, clarification behavior, response time and memory usage for each comparison. Preserve negative and inconclusive results. The effects can interact, so do not add the four differences together. Follow §16.3 for independent evaluation and separate testing of unusual inputs.

## 8. Lightweight forecasting and reorder recommendations

### 8.1 Demand data

**Daily demand history (D-I2).** Build a chronological series on the device for each shop and product. Use the business date under D-G5 and the recorded unit conversions. Count each completed sale line once, regardless of how the customer paid. Keep the recorded quantity, the completeness of the records and stock availability separate. Preserve calendar dates across gaps so weekday comparisons stay aligned.

| Evidence for a completed shop day | Treatment for forecasting |
|---|---|
| Product offered and available, records complete | Use units sold. A day with no sales is a genuine zero. |
| Missing or incomplete records | Mark the day unknown. Retain any known sales without assuming the total or filling gaps with zeros. |
| Stock movements show stock reached zero or less | Set stock_out=true. Keep actual sales as a lower bound on demand. Flag possible lost sales without inventing quantities. A zero here gives no reliable estimate of demand. An uncounted opening balance alone cannot establish a stockout. |
| Product discontinued | Retain its history, stop replenishment forecasts and remove stale suggestions. Do not append artificial zeros for days when the product was no longer offered. |

**Returns and mistakes.** Track genuine customer returns separately under D-E4.1. A customer buying 10 units on Monday and returning 2 on Thursday contributes 10 units of Monday purchase demand. Apply the return’s actual stock and financial effects through UC05b. A mistaken sale reversed on Thursday instead removes its contribution from Monday. Apply a replacement sale once on its effective business date. Never create negative Thursday demand from either event.

**Late changes.** When records arrive late or out of order, reconcile by original IDs. Keep unresolved links pending. Rebuild affected days and subsequent availability from the earliest affected movement, recheck eligibility and refresh forecasts, alerts and reorder advice. Replaying the same sync must leave totals unchanged. Preserve the ledger and the information available at each historical prediction time (§16.4).

**When to show forecasts (D-I1).** For each product in each shop, use completed business days under D-G5. Require at least 14 observed days of history and sales on at least 3 distinct days in that history. Multiple sales on one day count as one selling day. The current unfinished day cannot qualify the product. Apply any stricter history requirement of the forecasting method. For these counts, use days with complete records and either confirmed availability or actual sales. Count a day with sales before a stockout as one selling day and retain its stockout flag. A missing day or a stockout day with no sales cannot satisfy either minimum.

Apply these checks offline and after sync across Home, Stock and Ask Hisab. If history is insufficient, show the counts and explain what is missing. Keep known stock and manual low-stock alerts available. Withhold demand estimates, predicted stockouts, forecast-based alerts and suggested order quantities until the requirements are met.

**Stockout outlook (D-I1).** For eligible products with counted stock, look ahead 30 shop days starting with the first day after the completed history. With history through yesterday, today is day 1. If the forecast indicates no stockout through day 30, say so without assigning a later date. This limit applies only to the stockout outlook. Use the full supplier lead time for forecast shortage alerts and the full lead time plus ordering interval for reorder demand, even when either exceeds 30 days (§8.3).

### 8.2 Forecasting methods and tuning (D-I3)

**Approved comparison.** Evaluate all eight methods below on the same chronological data. Use development data alone to tune settings. Freeze the comparison protocol before running it and keep the final 28 days separate (§16.4). Select one production default using the evidence and the rule in D-I6. The shopkeeper never has to choose a method. No winner has been established.

**Implementation settings for the experiment.** The following starting rules and finite tuning grid are engineering choices for reproducibility. The owner approved the eight methods and the tuning procedure. The numerical settings are unvalidated. Record the tested configurations and their results, including failed or unavailable forecasts. See [R08–R12](#15-external-reference-register).

Use daily sales y in the product’s base unit under D-E1.3. Keep calendar dates and the D-I2 flags. Use complete observations, retaining sales before a stockout as flagged lower bounds. Skip missing observations and stockout zeros. Never turn a gap into a quiet day. Produce nonnegative daily estimates and round to purchase packs only in §8.3.

| Method | Initialization and forecast | Settings to compare |
|---|---|---|
| Naïve | Repeat the most recent usable observation at every horizon. | Fixed |
| Moving average | Use the mean of the last w usable observations. Require a full window. | w = 7 or 14 |
| EWMA | Start with the mean of the first 7 usable observations. For each subsequent observation update level ← αy + (1−α)level. Repeat the last level. | α = 0.1, 0.3 or 0.5 |
| Seasonal naïve | For each target day repeat the most recent usable value for its weekday from the training history. Require a match for that weekday. | Period of 7 shop days |
| Croston | Smooth positive quantities z and intervals p between selling days separately. Forecast z/p per day. | Common α = 0.1 or 0.2 |
| SBA | Use the same initialization and updates as Croston. Forecast (1−α/2) × z/p. | Common α = 0.1 or 0.2 |
| TSB | Smooth positive quantities z and the probability q of a sale. Forecast q × z. | α = 0.1 or 0.2 crossed with β = 0.05 or 0.1 |
| Markov | Estimate daily transitions between demand states. Project the probabilities for each forecast day and weight the state means by those probabilities. | Fixed state rule below |

**Intermittent sales.** Number usable observations starting at 1. For the first positive quantity at position k, initialize z to that quantity, p to k and q to 1/k. On later positive observations update z ← z + α(y−z). For Croston and SBA update p ← p + α(gap−p) only on those sales, with gap measured in usable observations since the prior sale. For TSB update q ← q + β(I−q) on every subsequent usable observation, where I is 1 for a sale and 0 otherwise. Missing days and stockout zeros trigger no update.

**Daily Markov states.** At each fit, use only that training history. Split quantities into zero, positive up to the median positive quantity, and above that median. Omit empty states. Map each state to its observed mean. Count transitions only between consecutive usable calendar days. Add one to each retained cell and normalize each row to obtain P. Require at least one observed transition. Start with probability 1 on the last observed state. Advance the row vector by π ← πP per calendar day through the target date. Sum each state’s probability times its mean to recover units. Do not count transitions across gaps or apply the conflicting seasonal multipliers in Appendix D.

**Boundary cases.** Empty history or missing required inputs produce an insufficient-history result. For an observed all-zero series, test a zero estimate for methods with sufficient inputs, including the intermittent methods before their first sale. Never divide by an uninitialized interval. Apply D-I1 separately before showing live advice. Fitting a baseline for a research fixture does not qualify a product for live predictions.

### 8.3 Reorder arithmetic and examples

**Supplier lead time (D-E6.1).** The shop sets a default number of days from placing an order to receiving stock. A product can override that value. Use the product value when set, otherwise use the current shop default. Store the override separately so changing the default updates only products that inherit it. Clearing an override restores inheritance.

Use the same lead time for forecast shortage alerts and reorder calculations across Home, Stock and Ask Hisab, including offline. Show the number of days and whether it comes from the shop or the product. If both values are missing, prompt for a delivery time and leave lead-time-dependent estimates unavailable. Manual thresholds still apply. The seven days used in Hisab-Final was an unvalidated assumption.

**Ordering interval (D-E6.2).** The shop sets the usual number of days between opportunities to order. A product can override this interval independently of its supplier lead time. Changing the shop interval affects only products that inherit it. Clearing a product override restores the current shop interval.

For an order placed today, forecast demand until the next order could arrive. Add the supplier lead time and the ordering interval, then sum the daily demand forecasts over that many days. With delivery in 2 days and orders every 7 days, the next order could arrive on day 9. At 5 units per day, the reorder calculation uses 45 units of demand. The forecast check for low stock uses only 10 units expected before the first delivery.

Show both durations, their sources and the total days covered in reorder explanations, including GET_REORDER. If neither a product nor a shop interval is available, request the interval before suggesting a quantity. Low-stock alerts remain available under D-E5.

**Low-stock alerts (D-E5).** Home, Stock and Ask Hisab use the same local rule, including offline. For each counted product, compare quantities in its base unit. Show one alert per product when either condition holds. Show both reasons if both apply.

- **Manual threshold.** The shop has set a minimum for the product and stock on hand is at or below that minimum.
- **Forecast shortage.** A usable demand forecast and supplier lead time are available and stock on hand is strictly below expected sales before replenishment. Exclude the ordering interval and safety margin from this comparison.

With 10 bottles on hand, a minimum of 5 and expected sales of 15 before delivery, the forecast triggers an alert. With 5 on hand and expected sales of 5, only the manual threshold triggers it.

Evaluate each condition independently. New products with insufficient history and products without a usable lead time rely on the manual threshold. A missing threshold still allows a forecast alert. If neither check is available, show what is missing and leave the low-stock assessment unavailable. Preserve confirmed zero stock and negative balances, including any required shortage review (D-E3).

**Uncounted stock (D-E2.1).** Exclude uncounted products from low-stock alerts and stockout labels. Show that a count is needed before calculating a stockout date or a stock-based reorder quantity. Apply this consistently across Home, Stock and Ask Hisab.

**Safety percentage settings (D-G4).** Each shop can set its own default safety percentage. Use the product override when set, including 0%. Otherwise use the current shop default. Clearing an override restores inheritance. Changing a shop default affects only products without an override in that shop. Apply the same rule offline and after sync. Show the effective rate and its source in reorder explanations and GET_REORDER. Keep these settings independent of low-stock thresholds and supplier order sizes.

**Safety margin (D-E6.3).** Let D be total forecast demand over the supplier lead time plus the ordering interval. For a configured percentage p, calculate the extra quantity as D × p / 100. Apply the percentage once to the full forecast before subtracting stock. A rate of 0% adds no extra stock. If both rates are missing, request a percentage before suggesting a quantity. The 20% used in Hisab-Final is an example. HISAB has no preset numeric rate.

**Suggested order.** Calculate the shortfall as max(0, D + extra quantity − available stock). Keep fractional quantities through this calculation. Apply the product’s order rules to the resulting shortfall (D-E6.4). Explain the forecast period, rate, extra quantity, stock and any rounding separately. For example, 100 units of demand at 20% adds 20 units. With 30 units available, the shortfall is 90 units. For 14 units at the same rate with 4 available, the margin is 2.8 and the shortfall is 12.8. If orders are in whole units, rounding adds 0.2 for an order of 13.

**Supplier order sizes (D-E6.4).** For each product the shop can specify individual quantities or whole packs, plus an optional minimum order. Use the smallest allowed quantity increment for individual purchases (D-E1.2) or the exact number of base units per pack for whole-pack purchases (D-E1.3). A carton conversion alone does not require whole-carton purchases.

- If the shortfall is zero, suggest no purchase, even with a minimum order.
- For a positive shortfall, take the greater of the shortfall and the minimum order (zero if unset). Round that result up to the next permitted multiple, leaving exact multiples unchanged. Use exact arithmetic in the product’s base unit. If a required pack conversion is missing or invalid, show the shortfall and request a valid conversion before suggesting a pack count.
- Show the shortfall, any increase to meet the minimum, any further increase to complete a pack or unit, and the final quantity. For packs, show both pack count and total base units. Apply the same rules offline and in GET_REORDER. These adjustments affect only the suggested purchase. They leave sales precision, stock on hand and low-stock alerts unchanged.

For a shortage of 13 bottles, individual purchasing gives 13 bottles. With whole cartons of 12, suggest 2 cartons (24 bottles). With the same cartons and a minimum of 25 bottles, add 12 to reach the minimum and 11 to complete the third carton, giving 36 bottles.

The live app does not track outstanding supplier orders. The simulator in §8.4 schedules deliveries for research only. For positive estimated daily demand, approximate time to stockout is stock divided by that rate. If demand is zero or history is insufficient, explain why an estimate is unavailable.

### 8.4 Evaluation for decisions, not only forecast error

**Replenishment simulation (D-I5).** Evaluate the eight methods under identical conditions. Keep the next-day and seven-day accuracy results separate (§16.4). For replenishment, forecast the full supplier lead time plus ordering interval under §8.3. The simulator operates on copies of the data and never places a real order or alters a shop’s records.

**Scenarios.** Freeze the starting inventory, demand sequence, order dates, supplier lead time, delivery delays, safety percentage, minimum order and pack or unit increment for each scenario. Reuse the same inputs and random seeds across methods. Include steady, weekly, trending and intermittent demand, sudden spikes and declining sales. Repeat with on-time and delayed deliveries and with and without supplier restrictions. Compare matched runs to isolate their effects.

**Daily sequence.** Receive each delivery due that day exactly once. Serve demand from available stock and record any unmet units as lost sales. Inventory cannot go below zero. Record closing stock. On scheduled review dates, use only the sales and availability information then observable to the method. Apply §8.3 to the period beginning the next shop day, including the configured safety percentage, minimum order and rounding rules. Schedule delivery after the specified lead time and any simulated delay. Outstanding orders stay unavailable until receipt. Keep future delays and unobserved demand hidden from the method. Log unavailable advice separately.

**Service and inventory.** Report days ending with zero on hand as a count and a share of simulated days. Separately report days with unmet demand and total unmet units. Selling the last available unit can leave zero stock with no lost sale. Report average daily closing stock by product and base unit.

**Excess inventory.** After each simulated day, score its closing stock S only once the next replenishment period is fully observed. Use the same planned coverage period as §8.3, the next L + R shop days for supplier lead time L and ordering interval R. Let A be actual demand over those days and p the scenario’s safety percentage. For scoring, use the common allowance A × p / 100. Excess units = max(0, S − A − A × p / 100). For example, with 30 bottles left, actual demand of 20 bottles and a 20% allowance, 6 bottles are excess. The ordering decision itself uses forecast demand. Future actuals enter only the retrospective score.

Report the fraction of scorable days with excess and mean excess units per scorable day, including zero excess. Count incomplete or unknown future periods separately. Never borrow reserved test days to score development decisions. Use synthetic demand with known unmet quantities for controlled comparisons. For licensed public transactions, report only outcomes supported by the available fields. Do not infer unmet demand, availability or supplier conditions from missing records. Label replays with assumed inputs as sensitivity analyses. Avoid claims of measured lost sales or profit gains.

#### 8.4.1 Selecting the production default (D-I6)

**Eligibility.** Before ranking, check correctness, reliability and device performance against the benchmark requirements (§§12, 16.2 and D-K). Record measured results and reasons for exclusions. A candidate that fails cannot win. If the required checks or comparable scores are unavailable, report the missing evidence and keep selection pending. Never fill a missing score with zero or redistribute its weight.

**Weighted ranking.** Use development data only. Freeze the scoring procedure before comparing results. Rank from lowest to highest within each measure, assigning rank 1 to the best result and averaging the ranks occupied by equal results. Use the following calculation conventions for the approved weights.

| Criterion | Weight | Development measure |
|---|---|---|
| Forecast accuracy | 35% | Rank the equal-product mean MASE separately for next-day and seven-day forecasts under D-I4. Average those two ranks equally. |
| Unmet customer demand | 25% | Rank the fraction of known demand left unfilled in each matched simulation with positive total demand. |
| Stockout frequency | 20% | Rank the fraction of simulated days ending with zero stock. |
| Excess inventory | 20% | Rank mean excess units per scorable day within each matched product and scenario under D-I5. |

For inventory measures, compare the same simulated products, scenarios and dates. Average ranks across scenarios for each product and then equally across products. Report exclusions and coverage. Keep zero-demand scenarios in the applicable inventory measures. Retain the separate accuracy schedules, MAE, sales-volume weighting, excess frequency and public-data sensitivity results for reporting. They carry no additional selection weight.

Multiply each rank by its weight and add the four contributions. The lowest total wins. Use the procedure first to select one eligible configuration within each method, then recompute ranks among the eligible method finalists. Keep full precision until display. Break an exact tie by lower unmet demand fraction averaged over the same products and scenarios, then lower measured peak memory during forecasting, then faster median execution on the same reference device and workload. If all measures match, use the first entry in a stable candidate ID order fixed before testing and record the unresolved performance tie.

For example, ranks of (1, 1, 3, 2) and (2, 2, 1, 1) in table order both score 1.60. If their unmet demand fractions are 3% and 5% respectively, the first wins. These are illustrative inputs. Record the chosen method, configuration, scores and tie-break before opening the final 28 days. Test results cannot change this selection.

### 8.5 Shop-specific product trends

Use the current shop's completed sales from §8.1, with the same handling of corrections. Calculate trends locally and refresh after sync. This feature requires no location data, shared market dataset or sales from other shops.

**Comparison periods (D-A3.12, D-I7).** Compare 7 completed shop days against the preceding 7, or 28 against the preceding 28. Require history spanning both periods for the product, at least 14 or 56 days respectively. Count genuine in-stock days with no sales. Do not pad the history of a newly introduced product. These comparisons describe recorded sales and use their own eligibility rules, independent of forecast eligibility.

**Selling speed (D-I7).** Within the shop, compare recent units sold per day across eligible products over the same period. Convert quantities to a common unit using recorded D-E1.3 conversions. For example, compare grams with kilograms after conversion. Keep pieces separate from kilograms and exclude products lacking a reliable conversion from that group. Count each distinct product once. Require at least four eligible products including the selected product. Label the top 25% fast-selling, the middle 50% normal-selling and the bottom 25% slow-selling.

For a reproducible treatment of ties, use the midpoint of each tied group in ascending order. Let B be the number selling less, T the number at the same speed including the product and N the eligible group size. Use (B + T/2) / N. Values below 0.25 are slow, above 0.75 fast and all others normal. Equal sales rates receive the same label. Exact boundaries stay in the middle group, so the groups can differ in size.

**Direction (D-I7).** Compare the product with itself, even if fewer than four products qualify for speed labels. For positive earlier sales, calculate 100 × (recent − earlier) / earlier using consistent units. Use the unrounded change for classification. A rise of at least 15% is rising, a fall of at least 15% is declining and changes strictly between −15% and +15% are stable. If the earlier quantity was zero, show the absolute change in units and omit the percentage and percentage-based label. For example, a product selling 80 bottles after 100 declined by 20%. It can still be fast-selling if its recent sales are in the top quarter.

**Availability (D-I7).** Keep both date ranges, actual quantities and units visible. Apply the flags from §8.1 before ranking. Withhold a speed label when the recent period has missing records or stockouts that prevent fair comparison. Exclude that product from the speed group before checking the four-product minimum. Check both periods for direction. An affected earlier period alone can prevent a direction label while leaving recent speed comparable. Explain the gap and recompute after corrections or late sync.

**Date convention for the rebuild.** Use completed shop days so an unfinished day cannot depress recent sales. Apply the shop timezone and day boundary from D-G5. For example, when the current shop day is 14 December 2026, the inclusive ranges are as follows.

| Selection | Earlier period | Recent period |
|---|---|---|
| 7 days | 30 November–6 December 2026 | 7–13 December 2026 |
| 28 days | 19 October–15 November 2026 | 16 November–13 December 2026 |

## 9. Complementary item recommendations

**Eligible purchases (D-J1).** Build the history locally for the active shop. For each suggestion, use sales already completed in the current shop day and the preceding 89 shop days under D-G5. Exclude the open cart and drafts. At the next shop-day boundary, drop the oldest day even when the phone is offline. Use the original sale’s business date when a late sync arrives.

- Count one basket per distinct completed sale ID, whether paid in cash, digitally, on credit or by a split. Later repayments create no baskets. Collapse repeated lines and multiple quantities to one occurrence per product ID before counting distinct products.
- Include sales with 1–30 distinct products. A single-product sale contributes to the basket total and the product count but creates no pair. Count each unordered pair at most once per eligible sale.
- Exclude a sale with 31 or more distinct products from the basket total, every individual product count and every pair count. Apply this rule to recommendation history only. It leaves checkout, sales history, inventory, accounting and demand forecasting unchanged.
- Exclude both a reversal and the original sale it cancels. Evaluate any corrected replacement once under its own sale ID. A genuine partial or full customer return is a separate event. It creates no basket and preserves the original purchase association. Reconcile late reversals, corrections and duplicate sync against the same rules.

**Counting example.** A split sale of bread, bread and butter plus a separate bread-only sale yields two baskets, two bread occurrences, one butter occurrence and one bread–butter pair. A third sale of 31 distinct products including bread and butter leaves all four counts unchanged. In the earlier Hisab-Final decision D053, oversized sales contributed to the basket and individual product counts. D-J1 replaces that rule for this build.

**Minimum evidence for a suggestion (D-J2).** For a product A in the cart and a candidate B outside it, let N be the number of eligible baskets under D-J1. Count baskets containing A, B and both as n(A), n(B) and n(A,B) respectively. All five checks must pass for the same directed pair A → B.

| Check | Inclusive minimum |
|---|---|
| Eligible baskets in this shop, N | 20 |
| Baskets containing the cart product, n(A) | 5 |
| Baskets containing both products, n(A,B) | 3 |
| Confidence, n(A,B) / n(A) | 20% |
| Lift, confidence / (n(B) / N) | 1.2 |

Evaluate each distinct cart product separately. A candidate qualifies for ranking only if at least one pair passes all five checks. Never pool evidence across failing pairs to reach a threshold. Reversing the direction changes the cart product and can change eligibility. Keep support n(A,B) / N available for reporting. The minimum pair count is the support requirement.

Use the original counts before display rounding. With positive denominators, test 5 × n(A,B) ≥ n(A) and 5 × n(A,B) × N ≥ 6 × n(A) × n(B) using overflow-safe arithmetic. Reject missing or zero denominators. Retain the qualifying counts for inspection. Recompute after corrections, expiry and late sync or use a cache that matches a fresh count.

**Bread and butter example.** Of 100 eligible baskets, 20 contain bread, 30 contain butter and 12 contain both. Support is 12%, confidence for bread → butter is 60% and lift is 2.0. Butter qualifies when bread is in the cart. If only 6 baskets contain both with the same individual counts, confidence is 30% but lift is 1.0, so the pair fails. A qualifying association describes purchase history and does not establish that a suggestion caused a sale.

**Whole-cart ranking (D-J3).** Exclude products already in the cart. Use the unweighted D-J1 counts to apply all five D-J2 checks to each distinct cart product A and candidate B. Rank only candidates with at least one qualifying pair. A recent purchase cannot rescue a pair that fails a threshold.

1. For a basket sold d shop days before the prediction, use weight 2^(−d/30). Today counts as day 0. The 30-shop-day half-life gives weights of 1 today, 0.5 at 30 days and 0.25 at 60 days. D-J1 excludes day 90 and older. Use the sale date, even when the sale arrived by late sync.
2. For each qualifying pair, divide the sum of weights of baskets containing both A and B by the sum of weights of all eligible baskets containing A. Include A-only baskets in the denominator. This is the recency-weighted confidence for A → B.
3. Sum those contributions once per distinct cart product for each candidate. Show higher scores first. The combined score can exceed 1 and must never be displayed as a purchase probability.
4. Break equal scores by the highest unweighted lift among qualifying pairs, then by the largest sum of raw shared basket counts across those pairs, then by ascending stable product ID. Use a consistent accumulation order and compare before display rounding.

**Example.** In 40 eligible baskets, 5 contain bread and butter today, 5 contain bread and jam 30 shop days ago, and 30 contain none of those products. Both pairs pass D-J2 with 50% raw confidence and lift 4. With bread in the cart, butter scores 5 / 7.5 = 2/3 and jam scores 2.5 / 7.5 = 1/3.

Recompute locally after each cart change, shop-day rollover or change to eligible history. Discard late results for an earlier cart or shop. Repeated lines and larger quantities cannot multiply a product’s contribution. Measure storage for observed pairs and verify that any pruning preserves eligible results.

**Checkout suggestions (D-J4).** For a nonempty cart, filter the D-J3 ranking before taking the first three products. Keep only active, sellable products in the current shop with confirmed stock sufficient for the offered quantity. Skip uncounted, zero or negative stock, products already in the cart and products dismissed during this sale. Fill each vacancy with the next eligible candidate. If fewer than three qualify, show only those that do. These filters apply to suggestions. Manual product entry retains the ordinary checkout rules.

- **Display.** Place a compact row above the checkout controls. Show each product’s name, selling price and applicable unit. Provide separate accessible actions to add or dismiss. Never cover the total or require interaction with the row to finish checkout.
- **Add.** Recheck the active sale, product, availability and displayed price on tap. If the offer has changed, refresh the row without adding a stale item. Otherwise add the offered quantity once to the editable cart using the ordinary product action. Ignore repeat taps on the old suggestion. Require normal sale confirmation.
- **Dismiss.** Hide that product immediately and refill from the remaining ranking. Keep its ID with the current sale through cart edits, recomputation and authenticated draft recovery (UC21). Clear dismissals when that sale is saved or discarded. A new sale starts with no dismissals.
- **Sparse evidence.** Below 20 eligible shop baskets, show one subdued explanation in the selected language, such as “Suggestions will appear after more sales.” At 20 or more, silently omit unsupported products. If no candidate qualifies, hide the row. An empty cart, a pending calculation or a failed lookup must never block input, payment or confirmation.

The classical literature [R13] motivates the approach; Hisab's study must test practical on-device utility rather than claim the association-rule algorithm is novel.

## 10. UI, security, backup and performance

### 10.1 UI

**Localized app name (D-M1).** Use the §4 names in the Android launcher resources and the corresponding in-app branding. Keep the selected shop’s name and receipt identity independent of the app name.

**HISAB visual design (D-H1).** Use Material Design 3 as the foundation for one shared Compose theme. Give HISAB a consistent identity through its colors, typography, rounded summary cards and button shapes. Use subtle elevation and pressed states for primary actions. Keep sales lines, balances and ledger rows easy to scan with aligned amounts, clear headings and visible totals. Reserve stronger emphasis for the next action, warnings and confirmation.

**First use.** Apply the same theme to registration, enrollment, shop selection and the first visit to Home. Start in Bangla and make the English switch easy to find. Show which step needs connectivity, what the user must do next and how to retry interrupted setup under §4.1. Keep the active shop visible once selected. Preserve existing enrollment and access checks.

**Accessibility.** Use high-contrast text and figures, large touch targets, labels alongside status icons and clear feedback when controls are pressed. Support enlarged text and screen-reader navigation. Check that amounts, mixed-script product names, errors and confirmation controls remain legible on small screens. Color and shadow alone cannot communicate status.

Use five primary destinations, Home, Sales, Baki, Stock and More. Home shows today's sales, total baki, low-stock summary and quick actions New Sale, Add Baki, Receive Payment, Add Stock. Use large touch targets, numeric keyboard for amounts, minimal taps, one-handed flows, recognizable labels/icons, immediate local-save confirmation, visible offline/sync status, clear reversal explanations, non-blocking recommendations. Use the historical 48 dp target as a design reference and test the revised controls on the target devices. Bangla is the default, English always available without reinstalling or losing data; use AndroidX per-app language APIs. Fonts: Noto Sans Bengali for Bangla, Merriweather for English, including mixed-script segmentation. CI must fail if any string lacks either translation. Cover loading, empty, disabled, success, error, and offline states. Check whether users understand the icons and can complete common tasks through the regular screens without using Ask Hisab.

**Checkout suggestions (D-J4).** Keep the optional row above checkout usable in Bangla and English. Give Add and Dismiss distinct touch targets and screen-reader labels that include the product name. Keep the amount due and confirmation control accessible at enlarged text sizes. Apply the eligibility and dismissal rules in §9.

**Sync warning (D-F3).** Show pending status immediately. After five consecutive temporary failures, display a warning in the active language explaining that the records are saved on the device and automatic retries will continue. Include a **Retry now** button on the sync screen. Show when the app is waiting for connectivity. Keep protected details out of notifications (§4.2).

**Large-entry warning (D-D1.2–3).** Show both thresholds in shop settings and let the owner edit each separately. Show the flagged value with its currency or unit and identify the affected field or item. Let the operator edit it, cancel or explicitly confirm it. Recheck edited values. Until confirmation, leave the ledger, stock and sync queue unchanged. Apply this check to new entries before local save so background sync never repeats the prompt.

**Show Customer (D-H7).** Render UC20 from a restricted set of fields for one shop and customer. Omit staff-only content from both the visible layout and screen-reader output. Use clear credit, payment and balance labels. Keep the protected exit accessible without exposing the staff navigation.

#### 10.1.1 Receipt and report export

**Receipt profile visibility (D-G8).** Offer independent controls for shop name, business phone, address, owner display name, logo, category and footer. Apply them consistently to previews, saved PDFs and shared copies. Omit blank or hidden fields and their labels. Preserve owner-entered text in its original script. The controls apply only to profile information.

For reprints, use the original profile values. Show a field only if it was visible at confirmation and remains enabled in the latest settings available on that device. For example, hiding the phone removes it from subsequent reprints once that setting reaches the device. A later number never replaces the original on a historical receipt. Previously exported files remain unchanged.

For a sale, use its stored checkout details under D-G3. Keep the current catalog reference on the transaction detail screen. Regenerating a receipt requires no live catalog lookup. Apply the reversal label in UC10 when applicable.

Render Bangla and English text with the same script-specific fonts as the app. Generate and save PDFs locally in airplane mode. Share only on an explicit user action through the Android share sheet. Delivery depends on the chosen app and may require connectivity. Omit unrelated customer history and private notes, including customer identification notes (D-G2). If export fails or the user cancels, keep the confirmed transaction intact and allow another export without repeating the sale or payment.

For reports, use the same snapshot and filters as the reviewed screen. Include the shop, report type, selected dates, cutoff, sync status and totals in the PDF. Show the selected report's contents before sharing. Check report viewing and export permissions separately. Recheck access before generating, saving or sharing a PDF so a previously opened report cannot expose newly restricted data. Keep customer records out of research exports (§17).

### 10.2 Security and privacy requirements

| Threat | Required design / proposed verification |
|---|---|
| Unauthorized employee access | Apply §4.2 to screens, search, Ask Hisab, reports, notifications, PDFs and protected API operations. Verify that restricted information stays private across those paths. |
| Cross-shop access | Derive tenant from authenticated session; verify ownership of every referenced entity; test changing IDs in requests |
| Token theft | Protect local token/key material with Keystore; secure session lifecycle, logout/revocation policy, TLS; validate stolen/expired token cases |
| Unauthorized local access | Require individual local authentication to switch profiles and after server revalidation following offline expiry (§4.4). Protect stored data and verify that incoming operators cannot reopen restricted views. Apply §4.3.1 to personal and shared phones. A successful biometric check on a personal device must never unlock another profile. |
| Replay/duplicate | Unique processed-event IDs, atomic deduplication and payload consistency |
| Injection and malformed inputs | Parameterized SQL, validated schemas, limits, negative/overflow tests |
| Data leakage | No secrets in APK or logs, restrict exports, redact telemetry, encrypted external/cloud backup |
| Data loss | Durable ledger/outbox, migration tests, restore and crash recovery |
| Supply chain | Minimal dependencies, lockfiles, dependency review, release signing |

Map mobile review to MASVS storage, cryptography, authentication, network, platform, code, resilience and privacy categories [R16]. Backend must also be separately assessed (MASVS is not backend certification). Avoid the obsolete MASVS Level 1/2 wording as required by PRD. Use standard password hashing, never the historical custom local hash; don't store reusable plaintext passwords. Do not collect NID, facial data, global customer identity/blacklists or unnecessary contacts. Section 4.4 sets the offline time limits. Section 4.5 defines the scope of revocation. Section 6.4 governs owner review of pending work after revocation. Section 4.1.12 sets the 90-day online sign-in requirement. Section 4.1.13 covers pending work at sign-out. Section 10.3 defines the two approved methods for recovering encrypted backups. A lost phone without uploaded records or independent backup cannot be recovered by synchronization alone. No guarantee of zero loss under physical destruction is made.

**D-C7.1 · Full local database encryption.** Encrypt the entire local Room database on every personal and shared phone, including customer records, sales, inventory, ledger entries, the outbox and sync metadata. Use a device-specific database key protected by Android Keystore. Protect database journals and write-ahead logs as well. Keep this key independent of individual app PINs so that changing a PIN or switching operators preserves access to authorized data and pending work. Continue to enforce each operator's permissions.

### 10.3 Backup/restore and performance

**Database recovery (D-M3).** Enable automated encrypted backups of the managed PostgreSQL database. Record the schedule, retention, restore procedure and failures for the selected provider. Verify a restore to an isolated environment using synthetic records. Keep the daily per-shop snapshots and owner exports below in addition to database recovery. A full database restore must never be used to roll back other shops for one owner’s restore request.

**Backup operation at $0 (D-M4).** Neon Free currently offers at most six hours of instant restore history. Run scheduled encrypted database exports and the separate daily shop snapshot job from an independent server process on existing equipment so the sleeping API cannot suppress them. Store encrypted copies separately in private [Backblaze B2 storage](https://www.backblaze.com/sign-up/cloud-storage) with [free usage caps](https://help.backblaze.com/hc/en-us/articles/217931138-How-to-use-B2-data-caps-alerts). Verify storage, transfer and request limits before use. Budget space for every retained version, including 30 days of shop snapshots. Keep keys separate. Alert on missed runs. If scheduling, caps or restores cannot be verified at $0, report the gap and withhold pilot readiness.

**D-F7 · Daily backups and manual exports.** The server automatically creates one encrypted snapshot per shop each day, even when every phone is offline. Store snapshots separately from the live database in server-managed backup storage. Capture a consistent set of committed shop records so each transaction and its linked effects stay together. Record the shop, snapshot time, sync cutoff and verification status. Report a failed run and keep the last successful backup time visible. Never mark an incomplete snapshot as recoverable.

Retain each automatic backup for 30 days from creation. Expire it independently of the live records, deletion markers (§6.3) and any exported copies. The owner controls retention of files saved outside managed storage.

The verified shop owner can also export an encrypted backup to an owner-selected location. Recheck shop ownership before export. Show the snapshot time and coverage before saving. Identify any known pending local work outside that snapshot. The export does not clear the outbox or change the daily schedule. Confirm success only after the complete encrypted copy is saved. Both managed and exported backups support the two recovery methods below.

**D-C7.2 · Encrypted backup recovery.** Require a verified shop owner and online enrollment of the replacement phone in that shop (§4.1). Support both methods below for the same encrypted backup. Either method is sufficient after those checks.

| Recovery method | How the owner unlocks the backup |
|---|---|
| Server-managed recovery | The server verifies the owner's authority for this shop and enables recovery without the owner-held backup key. |
| Owner-held recovery key | The owner supplies the separate backup recovery key to unlock the backup independently of server-managed key recovery. The key cannot authorize a device or reset the account password. |

Keep backup recovery independent of the original phone's database key, app PIN and single-use emergency account codes. Verify the backup belongs to the selected shop and passes integrity checks before changing local records. Reject a different shop’s backup even when the same account owns both shops (D-G1). Use either recovery method for either restore mode under D-F8.

Store restored data in a database encrypted with the replacement device’s own key (§10.2). Report the last confirmed sync and backup coverage during recovery. A sale stored only on a lost phone cannot be promised on its replacement.

**D-F8 · Restore across devices.** Verify owner authority, shop identity and backup integrity before either operation. Preview the affected records and the backup cutoff. Keep current device authorizations and revocations in force. Record the outcome once per restore ID, including after a lost acknowledgment.

- **Selective recovery.** Restore only the deleted records the owner chooses, such as products or customers. Keep their original IDs and publish new revisions through normal sync. Recheck each selection against current data. Skip records already active and flag conflicting references for review. Preserve subsequent edits, newer transactions and linked financial history. Recovering a product never replays an old stock balance. For example, restoring 50 deleted products from yesterday preserves today’s 100 sales.
- **Full restore.** Show which newer work will leave the active shop history. Create and verify a fresh encrypted safety backup of the current committed shop state and require explicit owner confirmation. Coordinate the change on the server so no accepted write falls between the safety backup and the switch. If the state changes before the switch, refresh the preview and safety backup and obtain confirmation again. Apply the selected snapshot atomically. Cancellation, failed verification or an interrupted switch must leave a complete recoverable state.

**Device resynchronization.** Use a new shop recovery generation for each completed full restore. This identifier distinguishes the restored state from the one it replaced, even when their cursors overlap. Check it before accepting writes or serving changes. Each outdated phone must refresh from the restored shop when it reconnects, using the protected snapshot installation in §6.3. A disconnected phone need not be present at restore time.

Keep unsent operations, their original IDs and their dependencies safe during the refresh. Compare them against restored records and the pre-restore history. Reconcile operations already present once. Never replay a previously accepted transaction removed by the restore, including one awaiting an acknowledgment. Present genuinely unsent or uncertain operations for reconciliation before posting. Apply D-F1–5 and §6.4, preserve the decision history and resume unrelated work after the refresh.

**Performance checks.** Measure release APK/app bundle, installed size, cold/warm start, idle/peak RAM, local write, query, NLP, forecasting, suggestion latency and synchronization bytes. Use the four D-K2 shop sizes and the D-K3 procedure in §16.2. Check the low-end targets for small, medium and large shops. Report the extreme workload separately. Optimize only measured bottlenecks (e.g. indexes, cached pairs, shrinking assets and dependencies), then remeasure. No historic React Native performance values are revised-app results.

# Part II — External research and comparative positioning

## 11. Bangladesh retail context

UNCDF's 2018 micro-merchant landscape work and subsequent policy note identify informal micro-retailers as underserved in financial services and digital skills. Its policy note estimates more than 1.3 million micro-merchants with combined 2018 turnover of US$18.42 billion; this is a dated estimate of the studied micro-merchant segment, not an estimate of all retail shops in 2026 [R01–R02]. The historical academic report gives a different 3.5-million-shop figure; do not use it as verified or treat the two populations as equivalent without inspecting the census definitions. UNCDF's 2023 digital-transformation program report also emphasizes business and financial capability training [R03]. Hisab should therefore be evaluated alongside realistic onboarding and literacy barriers rather than assuming installation is sufficient for adoption.

A particularly relevant local study is Uddin and Alam's 2023 case study of a grocery shop in Khulna [R04]. It discusses inventory practices and the economic problems of excess stock and stockouts. This motivates grocery inventory scenarios. One case cannot establish the effectiveness of HISAB or generalize to all Bangladesh. The [published article](https://ijsab.com/wp-content/uploads/2231.pdf) identifies volume 29, issue 1, pages 1–11 on both its opening page and its closing citation. Use that record despite the publisher webpage's inconsistent suggested citation.

A more recent data article by Shahin, Swarna and Farid describes a large Bangladesh retail-network dataset, collected February 2022–October 2024, including outlet characteristics, product information and sales targets [R05]. This is useful for contextual research and possible synthetic scenario design, not a substitute for chronological completed-sale histories: sales targets are not realized daily demand, and precise location data is unnecessary for Hisab. Review licensing and privacy before use.

**Evidence boundary:** available sources substantiate a problem worth investigating, not market size today, universal connectivity problems, nationwide literacy rates, savings, improved profit, or app adoption. These claims require appropriately scoped data. The small D-L2 usability study should consider literacy and device differences. Participation must be voluntary and consent-based.

## 12. Competitive landscape: existing websites and apps

### 12.1 Method

A targeted web review on 14 December 2026 used search phrases such as `Bangladesh offline retail POS Bangla`, `Bangladesh shop accounting AI assistant Banglish stock`, `micro merchant digital ledger`, `offline POS inventory forecast`, `Bangla Romanized language benchmark`, `intermittent demand forecasting`, `market basket association rules`. Official vendor sites, help documentation, Google Play listings, institutional reports and academic publisher/index pages were prioritized. This is a narrative scoping review, not a systematic review or an installed-app benchmark. Vendor claims are self-reported; absence from a webpage does not prove absence from the product. Product features, plans and availability may change. The evidence register in Section 15 links the sources actually consulted. Historical references in Appendix D are separate and not all have been verified.

### 12.2 Direct competitors and adjacent products

| Product / evidence | Publicly documented overlap | Difference or question for Hisab |
|---|---|---|
| TallyKhata [C01–C02] | Bangla bookkeeping, sales, purchases, stock, outstanding customer/supplier amounts, reminders, backup; privacy policy describes offline work | Mature local alternative; payments/QR/credit offerings exceed Hisab's scope. Public materials reviewed do not establish the same on-device query/forecast/recommendation evaluation or failure-test protocol. |
| HishabPati [C03] | Sales, dues, products, inventory, invoices, reporting; advertises offline operation and automatic device sync across mobile, web and desktop | Very close operational competitor. Native low-resource Android focus and reproducible reliability measurements are proposed differentiators, not proven superiority. |
| Dokan: Shop & Ledger Manager [C04] | Bangla/English, offline sales, ledger and inventory, local data, PIN, backup | Local-only design avoids dependence on a server; Hisab intends shop-scoped sync and multi-device convergence. This introduces additional risk and complexity. |
| Halkhata [C05] | Bangla/English, sales, stock, dues, reports, offline billing and later sync | The reviewed homepage supports offline sales. It does not establish semantic retail questions or the precise input method. |
| Tukri [C06] | Bangla and English POS, stock, dues, offline sales and automatic sync. Some plans advertise an AI assistant. | The vendor distinguishes first opening the till online from later offline use. Test first use and returning use separately. The assistant's offline behavior remains unclear. |
| Sohoj Hishab [C07] | Android sales, stock, dues, purchases and expenses; advertised offline and sync | Close target audience. Public page describes Bangla-friendly UI with English invoices/reports; Hisab requires full bilingual user-facing coverage. |
| Point Khata [C08] | Offline local-data POS, inventory, due ledger, low-stock, Bangla/English, receipts | Similar basic workflow; distinguish through measured sync and decision support, not ledger novelty. |
| Bonik Hisab [C09] | POS/inventory/accounting, multilingual interface, offline billing/sync, an AI agent advertised to understand Bangla/Banglish/English and read sales, stock and dues | **Direct smart-assistant overlap.** Hisab cannot claim to be the first Banglish shop assistant. Whether Bonik's AI agent works entirely offline, model footprint, benchmark accuracy and algorithm transparency are not established by the reviewed FAQ. |
| SAM AI: POS, Inventory & Khata [C10] | Play listing advertises multilingual offline POS, cloud sync and an AI manager answering from shop numbers. | **Direct AI-enabled POS overlap.** Offline AI inference and reproducible benchmark methodology are not established. |
| BD Hisab and Bangla Hisab [C11–C12] | Local shop accounting, stock, sales, reports and customer/supplier records | Naming overlap and operational overlap; check independent identity and searchability before public release. |
| Hisab (separate Play listing) [C13] | Personal/shop accounting, Bangla/English voice entry, debts, backup and some AI features | Same/similar name already in use; not this KUET project. No claim to trademark availability. |
| Vyapar [C14–C15] | Indian SME billing, payments, inventory/accounting, documented offline billing/sync | International comparator; broader tax/accounting workflow, not evidence of Bangladesh-specific Banglish performance. |
| Loyverse [C16–C17] | POS, essential inventory, sales analytics; support describes offline sales/shift workflows and restrictions | Contrast the exact offline operations, especially refunds/customer management/stock; verify installed release rather than relying on documentation alone. |
| Shopify POS [C18] | Offline sales and later sync; help page describes offline restrictions for new products, customer search/creation, returns and other operations | Hisab plans those core local CRUD/correction functions; cannot claim superiority until validated. Shopify has historically documented demand forecasting in Stocky, with a transition notice [C19]. Forecasting is not new to retail software. |
| Square [C20] | Inventory sell-through reporting, sales velocity and stock levels | Illustrates mature analytics; not a direct low-end Bangla app comparison. |

### 12.3 Evidence-based feature comparison

Legend: **D** = publicly documented in materials reviewed (not independently tested); **L** = documented limited/partial scope; **Local** = explicitly local-only; **?** = not established from reviewed material, not a confirmed absence; **P** = planned/required for Hisab, not measured. `Query` means semantic business questions, not merely phonetic keyboard input. `Offline core` is not a claim that every possible feature is offline.

| Product | Sales / stock / dues | Bangla UI | Offline core or billing | Device sync | Bangla/Banglish business query | On-device forecast/reorder | Offline cart cross-sell | Public reproducible research suite |
|---|---|---|---|---|---|---|---|---|
| Hisab (this project) | P | P | P | P | P | P | P | P |
| TallyKhata | D | D | D (ledger) | ? | ? | ? | ? | ? |
| HishabPati | D | ? (not separately verified here) | D | D | ? | ? | ? | ? |
| Dokan | D | D | D | Local | ? | ? | ? | ? |
| Halkhata | D | D | D (vendor claim) | D | ? | ? | ? | ? |
| Tukri | D | D | D (sales/billing) | D | ? | ? | ? | ? |
| Sohoj Hishab | D | D | D (vendor claim) | D | ? | ? | ? | ? |
| Point Khata | D | D | D | Local | ? | ? | ? | ? |
| Bonik Hisab | D | D | D (billing) | D | D (AI agent) | ? | ? | ? |
| SAM AI | D | D | D (vendor claim) | D | L (AI manager, Banglish query support unverified) | ? | ? | ? |
| Vyapar | D (billing/stock/receivables) | ? | D (billing) | D (billing) | ? | ? | ? | ? |
| Loyverse | D (sales/stock; baki-specific ledger ?) | ? | L | D | ? | ? | ? | ? |
| Shopify POS | D (sales/stock; baki-specific ledger ?) | ? | L | D | ? | ? | ? | ? |

The comparison deliberately does not grade privacy, accessibility, pricing, uptime, feature performance or actual reliability without independent tests. A provider's marketing statement about full offline use is weaker evidence than a reproducible failure test. Hisab may also be less useful than alternatives for payments, customer SMS notifications, invoices, supplier accounts or commercial support; those are legitimate scope trade-offs.

### 12.4 Installed-app comparison protocol (D-K4)

**Approved scope.** Compare the HISAB release build with TallyKhata [C01–C02], HishabPati [C03], Halkhata [C05], Dokan [C04] and Bonik Hisab [C09]. Keep the dated documentation review in §§12.1–3. Record installed observations separately for each app. Include Bonik Hisab to check the assistant capabilities described in its public materials.

**Setup.** Use permitted test accounts and the same fictional shop, products, customers, opening stock and amounts. Record the app and version, test date, plan, device, Android build, connectivity, setup steps and permission requests. Use the same physical phone and equivalent starting conditions wherever possible. Disclose any differences and avoid direct timing comparisons across unmatched hardware or tasks. Never enter a real debt or upload personal data.

| Comparison area | Tasks and evidence |
|---|---|
| Installation and resources | Record download size and installed footprint separately where measurable. Time cold and warm launch to an interactive screen. Measure idle and peak RAM using the same tool and units. Use §16.2 timing conventions for comparable local measurements and disclose any deviations. |
| Sales, inventory and baki | Create or edit a product and customer, record cash and credit sales, receive a repayment, correct a mistake and inspect stock history. Verify resulting balances and quantities. |
| Offline work and recovery | Distinguish initial setup from returning use. Restart in airplane mode, record a transaction, interrupt connectivity and reconnect. Check persistence, duplicate effects and synchronization. Compare a second device where supported and permitted. |
| Language and usability | Repeat equivalent tasks in Bangla and English where available. Record task completion, elapsed time, taps or other required interactions, errors and assistance. |
| Queries and suggestions | Use matched Bangla and Banglish questions with known answers. Check relevant item suggestions with sufficient and sparse history. Record connectivity requirements, response time and observed results. |

**Reporting.** For each app and task, distinguish observed completion, observed failure and untested cases. State the reason for each gap, including unavailable versions, inaccessible accounts, restricted plans and features that could not be located. A missing test is not evidence that a feature is absent. Retain dated source references and sanitized evidence. Report actual repetitions and measurement conditions. Keep HISAB’s D-K3 targets and D-K2 stress tests separate from competitor observations. Use ordinary workflows and never subject third-party services to load or fault injection. Draw conclusions only for the versions, devices and tasks observed.

## 13. Related research papers and technical foundations

| Work | Relevant finding / method | Implication and limitation for Hisab |
|---|---|---|
| Kleppmann et al., 2019, Local-first software [R06] | Offline collaboration, local ownership and design trade-offs | Motivates immediate local persistence and multi-device workflows; Hisab chooses centralized revision/outbox semantics, not necessarily CRDTs. |
| Medhi, Sagar & Toyama, 2007, Text-Free User Interfaces [R07] | Participatory work on interfaces for novice and low-literate users | Use visuals, simple confirmation and user research; text-first Ask Hisab cannot be assumed accessible to non-readers. |
| Medhi et al., 2011, Designing Mobile Interfaces for Novice and Low-Literacy Users [R07a] | Comparative usability studies of text, graphical and spoken interactions | Evaluate actual shop tasks and assistance required; voice may be a future modality, not current evidence. |
| Syntetos & Boylan, 2005 [R08] | Empirical comparison of intermittent-demand methods including Croston and a correction | Mandatory simple forecast comparisons; automotive data does not establish grocery performance. |
| Syntetos & Boylan, 2001 [R09] | Bias in Croston-style estimates and correction | Include an appropriate Croston-family baseline and document assumptions. |
| Babai, Syntetos & Teunter, 2014 [R10] | Intermittent demand methods, smoothing and obsolescence; inventory implications | Evaluate obsolete/discontinued products and operational outcomes, not MAE alone. |
| Hyndman & Koehler, 2006 [R11] | MASE for scale-normalized forecast comparison | Report MAE and MASE; define undefined denominators and avoid MAPE as primary for zero-demand days. |
| Hyndman & Athanasopoulos, 2021 [R12] | Forecasting textbook, simple models and evaluation methodology | Use rolling-origin chronological evaluation and naïve baselines. |
| Agrawal, Imieliński & Swami, 1993 [R13] | Classical association-rule mining from retail baskets | Support/confidence/lift and co-occurrence are established methods; benchmark lightweight use in a low-resource app. |
| Riyadh & Kondrak, 2019 [R14] | Deromanization of mixed-script text with language identification and transliteration | Motivates handling Romanized spelling and mixed script separately; general language tasks differ from constrained retail intent parsing. |
| BanglaTLit, 2024 [R15] | 42.7k back-transliteration samples and 245.7k pretraining samples, comparative baselines | Candidate external development reference subject to license; do not replace independent retail held-out queries with generic transliteration data. |
| Bhattacharjee et al., 2022, BanglaBERT [R15a] | Bangla pretraining and NLU benchmark | Useful context for Bangla resources; model size and constrained retail tasks motivate simpler alternatives. The academic report's citation [6] misattributes this work and links it to speech recognition; it is a text NLU paper, not ASR evidence. |
| 2025 Bangla transliteration perturbation study [R15b] | Robustness under mixed-script perturbation | Test common variation and unseen spellings; no claim that its LLM results transfer directly to rules. |
| Android offline-first guidance [R17] | Local data and scheduled synchronization patterns | Supports Room/WorkManager choice; guides implementation but cannot validate correctness of this project. |
| OWASP MASVS [R16] | Mobile security verification baseline | Map controls and assess backend separately; no unsupported security certification. |
| Sculley et al., 2015 [R18] | System-level maintenance costs of ML | Favors minimal models and explicit governance, especially if optional historical MLOps features return. |
| Uddin & Alam, 2023 [R04] | Khulna grocery inventory case | Local pilot rationale; single-shop scope. |
| Shahin, Swarna & Farid, 2025/2026 [R05] | Bangladesh retail-network dataset, product and sales-target data | Context, not observed demand history or permission to expose locations. |

### 13.1 Datasets and research reuse

The required language benchmark is a purpose-built dataset of retail queries because available generic corpora do not measure end-to-end inventory/baki answering. BanglaTLit and BanglaBERT resources may inform development-only normalization/benchmark comparisons subject to their licenses and the frozen data protocol. The [UCI Online Retail dataset](https://doi.org/10.24432/C5BW33) [R19] contains 541,909 UK retail line records from 2010–2011. The source register records a CC BY 4.0 license. It is a candidate public benchmark under D-L1. Verify the specific version, license and suitability before use. Group lines by invoice, filter cancellations, omit personal identifiers and document exclusions. The dataset cannot establish Bangladeshi grocery demand, stockout history or supplier lead times. Report each licensed public dataset separately from the synthetic benchmark.

### 13.2 Literature synthesis and gap

Established research separately addresses local-first systems, accessibility, Romanized Bangla, intermittent demand and market baskets. Commercial products overlap extensively with the product concept, including some with AI and Banglish support. What remains a useful research question is whether a **specified, lightweight, local-first implementation** can jointly provide reliable transactions, accurate domain queries and helpful stock/sale suggestions on measured low-end hardware, with evidence reusable by other developers. This gap is an integration and evaluation opportunity found in the reviewed public sources, not proof of the absence of other implementations or a worldwide first.

## 14. Contribution, hypotheses and differentiation

**Proposed paper framing:** Hisab is an openly documented software artifact for investigating resource-efficient, language-aware, offline micro-retail workflows. Contributions are conditional on implementation and release:

1. A native Android/Fastify/PostgreSQL reference implementation with ledger invariants and a tested outbox protocol.
2. A reproducible retail-language benchmark spanning Bangla script, Romanized Bangla and mixed text, with independent held-out authorship and intent/entity evaluation.
3. Comparative inventory decision support and association-rule experiments, including insufficient-history handling and resource cost.
4. A low-resource device and offline failure benchmark, including data loss, duplicates and convergence.
5. Reusable documentation, source, configuration, synthetic generators, public dataset preparation scripts and a report of the D-L2 usability evaluation with its sample and limitations.

Do not claim the first offline Bengali POS, first AI/Banglish shop assistant, first forecasting system or commercial superiority. The appropriate testable claim is narrower: under specified devices, workload and failure scenarios, Hisab meets measured correctness/performance targets and provides useful decision support compared with predefined baselines. The study may produce negative results; report them transparently. If simple rules perform poorly, do not conceal it by switching to an unevaluated model.

**SoftwareX focus (D-M5).** Frame the main contribution as a reusable implementation and evaluation of offline-first retail software for low-end Android, with independently assessed Bangla and Banglish queries. In task 01.01, map each proposed claim to the closest prior work, the specific gap, the released component or dataset, and the planned comparison and metrics in §16. Record sync failure benchmarks and low-end device measurements alongside reusable scripts and fixtures. Show forecasting and cart suggestions as supporting contributions where the measured results justify them. Revise claims after evaluation and state the tested conditions and limitations.

## 15. External reference register

The supplied register contains 23 research and guidance entries and 20 commercial entries. The rebuild review followed all 52 distinct original URLs, including four in Appendix D. Evidence varies from full articles to abstracts, catalog records and vendor descriptions. Some publisher links required alternative records. Before publication, verify the sources used for each claim, reuse permissions and current submission rules.

### Research and guidance

- **R01.** UNCDF. (2018). *Micro-Merchants Landscape in Bangladesh: InfoSheet.* https://www.uncdf.org/article/3930
- **R02.** UNCDF. *Policy note on improving the micro-merchant segment in Bangladesh’s dynamic industry.* Reports 2018 study estimates. https://www.uncdf.org/article/6395/policy-note-on-improving-the-micro-merchant-segment-in-bangladeshs-dynamic-industry
- **R03.** UNCDF / United Nations in Bangladesh. (2023). *The digital transformation of small and micro-businesses in Bangladesh.* https://bangladesh.un.org/en/247139-report-digital-transformation-small-and-micro-businesses-bangladesh
- **R04.** Uddin, M. M., & Alam, M. J. (2023). *Inventory Management Techniques for Grocery Shops in Bangladesh: A Study on a Grocery Shop in Khulna City.* International Journal of Science and Business, 29(1), 1–11. [DOI](https://doi.org/10.58970/IJSB.2231) · [Publisher page](https://www.ijsab.com/volume-29-issue-1/6212)
- **R05.** Shahin, M. M. H., Swarna, J. F., & Farid, D. M. *Comprehensive retail network dataset for Bangladesh: Shop-level sales and location data.* Data in Brief. https://doi.org/10.1016/j.dib.2025.112326 ; https://www.sciencedirect.com/science/article/pii/S2352340925010418
- **R06.** Kleppmann, M., Wiggins, A., van Hardenberg, P., & McGranaghan, M. (2019). *Local-first software: You own your data, in spite of the cloud.* Onward! 2019. https://martin.kleppmann.com/2019/10/23/local-first-at-onward.html ; https://www.repository.cam.ac.uk/items/525725e6-1a1d-46ce-a5a3-d0d9b1beeee1
- **R07.** Medhi, I., Sagar, A., & Toyama, K. (2007). *Text-Free User Interfaces for Illiterate and Semiliterate Users.* Information Technologies & International Development, 4(1), 37–50. https://itidjournal.org/index.php/itid/article/view/243.html
- **R07a.** Medhi et al. (2011). *Designing Mobile Interfaces for Novice and Low-Literacy Users.* ACM Transactions on Computer-Human Interaction. https://www.microsoft.com/en-us/research/publication/designing-mobile-interfaces-for-novice-and-low-literacy-users/
- **R08.** Syntetos, A. A., & Boylan, J. E. (2005). *The accuracy of intermittent demand estimates.* International Journal of Forecasting, 21(2), 303–314. https://doi.org/10.1016/j.ijforecast.2004.10.001
- **R09.** Syntetos, A. A., & Boylan, J. E. (2001). *On the bias of intermittent demand estimates.* International Journal of Production Economics. https://www.sciencedirect.com/science/article/pii/S0925527300001432
- **R10.** Babai, M. Z., Syntetos, A., & Teunter, R. (2014). *Intermittent demand forecasting: An empirical study on accuracy and the risk of obsolescence.* International Journal of Production Economics. https://doi.org/10.1016/j.ijpe.2014.08.019
- **R11.** Hyndman, R. J., & Koehler, A. B. (2006). *Another look at measures of forecast accuracy.* International Journal of Forecasting, 22(4), 679–688. https://doi.org/10.1016/j.ijforecast.2006.03.001
- **R12.** Hyndman, R. J., & Athanasopoulos, G. (2021). *Forecasting: Principles and Practice* (3rd ed.). OTexts. https://otexts.com/fpp3/
- **R13.** Agrawal, R., Imieliński, T., & Swami, A. (1993). *Mining association rules between sets of items in large databases.* SIGMOD. https://research.ibm.com/publications/mining-association-rules-between-sets-of-items-in-large-databases
- **R14.** Riyadh, R. R., & Kondrak, G. (2019). *Joint Approach to Deromanization of Code-mixed Texts.* VarDial, 26–34. https://doi.org/10.18653/v1/W19-1403
- **R15.** *BanglaTLit: A Benchmark Dataset for Back-Transliteration of Romanized Bangla.* (2024). Findings of EMNLP. https://aclanthology.org/2024.findings-emnlp.859/
- **R15a.** Bhattacharjee, A., Hasan, T., Ahmad, W., Mubasshir, K. S., Islam, M. S., Iqbal, A., Rahman, M. S., & Shahriyar, R. (2022). *BanglaBERT: Language Model Pretraining and Benchmarks for Low-Resource Language Understanding Evaluation in Bangla.* Findings of NAACL, 1318–1327. https://doi.org/10.18653/v1/2022.findings-naacl.98
- **R15b.** *Robustness of LLMs to Transliteration Perturbations in Bangla.* (2025). BanglaLP. https://aclanthology.org/2025.banglalp-1.27/
- **R16.** OWASP. *Mobile Application Security Verification Standard (MASVS).* https://mas.owasp.org/MASVS/03-Using_the_MASVS/ ; scope/certification: https://mas.owasp.org/MASVS/04-Assessment_and_Certification/
- **R17.** Android Developers. *Build an offline-first app.* https://developer.android.com/topic/architecture/data-layer/offline-first
- **R18.** Sculley, D., et al. (2015). *Hidden Technical Debt in Machine Learning Systems.* NeurIPS. https://research.google/pubs/hidden-technical-debt-in-machine-learning-systems/
- **R19.** Chen, D. (2015). *Online Retail* [Dataset]. UCI Machine Learning Repository. https://doi.org/10.24432/C5BW33 ; https://archive.ics.uci.edu/dataset/352/online%2Bretail
- **R20.** Elsevier. *Research Elements journals — SoftwareX.* https://www.elsevier.com/researcher/author/tools-and-resources/research-elements-journals

### Competitor sources (vendor documentation / listings)

- **C01.** TallyKhata official product page: https://www.tallykhata.com/en/home-eng/
- **C02.** TallyKhata privacy policy (offline ledger description): https://www.tallykhata.com/TallyKhataPrivacyPolicy.html
- **C03.** HishabPati: https://www.hishabpati.com/en/
- **C04.** Dokan: Shop & Ledger Manager (Google Play, listing showed update 12 Oct 2026): https://play.google.com/store/apps/details?id=com.incrementsinc.dokan
- **C05.** Halkhata: https://halkhata.bd/
- **C06.** Tukri: https://tukri.bd/
- **C07.** Sohoj Hishab: https://sohojhishab.com/about
- **C08.** Point Khata (Google Play): https://play.google.com/store/apps/details?id=com.app.pointkhata
- **C09.** Bonik Hisab (including AI FAQ): https://bonikhisab.com/
- **C10.** [SAM AI: POS, Inventory & Khata](https://play.google.com/store/apps/details?id=com.hisabsathi.shop) (Google Play listing showed an update on 14 December 2026 during this review).
- **C11.** BD Hisab: https://bdhisab.com/
- **C12.** Bangla Hisab: https://www.banglahisab.com/
- **C13.** Separate Hisab application (Google Play): https://play.google.com/store/apps/details?id=com.syntex.app
- **C14.** Vyapar: https://vyaparapp.in/
- **C15.** Vyapar offline billing: https://vyaparapp.in/use-cases/offline-billing
- **C16.** Loyverse product page: https://loyverse.com/
- **C17.** Loyverse offline support: https://support.loyverse.com/en/articles/3178196-offline-use-of-loyverse-pos
- **C18.** Shopify POS offline features: https://help.shopify.com/en/manual/sell-in-person/shopify-pos/selling-offline/offline-features
- **C19.** Shopify Stocky demand forecasting documentation (historical feature / transition notice): https://help.shopify.com/en/manual/sell-in-person/shopify-pos/inventory-management/stocky/inventory-management/demand-forecasting
- **C20.** Square inventory sell-through reports: https://squareup.com/help/us/en/article/7809-sell-through-report-with-square-for-retail

### 15.1 Reference checks and limits for reuse

| References | What the evidence supports |
|---|---|
| R01–R05 | Keep the 2018 micro-merchant estimate dated. The [Bangladesh dataset paper](https://pmc.ncbi.nlm.nih.gov/articles/PMC12765268/) explicitly describes projected sales targets. It cannot supply the actual daily sales or baskets for RQ4–RQ5. |
| R06–R07a, R16–R18 | Local persistence and accessible interaction have research and engineering precedents. Verify HISAB separately through reliability, usability and security tests. A checklist cannot establish certification. |
| R08–R13 | Alternative records for [intermittent demand](https://salford-repository.worktribe.com/output/1474808), [Croston bias](https://ideas.repec.org/a/eee/proeco/v71y2001i1-3p457-466.html), [obsolescence](https://www.sciencedirect.com/science/article/pii/S0925527314002771) and [scaled errors](https://otext.robjhyndman.com/publications/another-look-at-measures-of-forecast-accuracy/) help identify the published work. Use [chronological validation](https://otexts.com/fpp3/tscv.html) and separate basket tests. A local winner requires data. |
| R14–R15b, R19 | Transliteration and text benchmarks inform input handling. The independent retail questions still need writers. UCI counts 541,909 records, with invoice numbers grouping line items. Counting rows as separate baskets would corrupt association metrics. |
| R20 | Elsevier lists SoftwareX. The [Guide for Authors](https://www.sciencedirect.com/journal/softwarex/publish/guide-for-authors) was accessible on recheck. See §22 for manuscript and repository requirements. Recheck the guide, rights and zero-fee eligibility before submission. |
| C01–C20 and Appendix D [2–4] | Vendor pages document overlapping features. They cannot establish reliability, privacy, language accuracy or resource consumption. Keep the older report's universal claims about competitors out of the working paper. |
| Appendix D [1], [5], [7–11], [20] | The census attribution for 3.5 million small shops and the exact papers cited in the remaining entries could not be substantiated as written. A [similar OCR paper](https://www.sciencedirect.com/science/article/pii/S0031320314005202) appeared in a different journal and year from [8]. Do not substitute it silently. |
| Appendix D [6], [19], [25] | Cite [BanglaBERT](https://aclanthology.org/2022.findings-naacl.98/) under Bhattacharjee et al. for text understanding only. [19] overlaps R18. [25] leads to the OWASP mobile project and does not establish that a particular guide version was used. |
| Appendix D [12–18], [21–24] | Matching publication or catalog records were located. Architecture, process, ML, social research, texture analysis and sequence labeling references provide background only. None verifies prototype results or compliance. |

# Part III — Research methodology, implementation and release

## 16. Research questions and experimental design

The five research questions are taken from PRD §5 and Research Plan. The proposed protocol details supplement, not override, frozen source requirements.

| RQ | Question | Comparison and evidence | Required metrics |
|---|---|---|---|
| RQ1 | Can retail transactions survive intermittent connectivity without confirmed loss/duplication? | Network and failure scenarios, ground-truth event trace, one/two devices | Lost, duplicated, convergence success/time, sync traffic |
| RQ2 | Can core functions run acceptably on low-end Android? | Physical phones under D-K1, separate API 26 check and D-K3 timings before and after optimization | App/install size, cold/warm start, RAM, save/query/NLP/forecast/suggestion latency, storage and network |
| RQ3 | Can lightweight methods understand common Bangla/Banglish retail queries? | Independent frozen query set, controlled comparisons and separate robustness tests by script (D-H6) | Intent and entity accuracy, wrong identities, clarifications, answer correctness, latency, memory and storage |
| RQ4 | Can lightweight forecasting provide useful stock decision support? | Separate next-day and seven-day walk-forward comparisons of all eight methods in §8.2 (D-I3, D-I4) | MAE, MASE, stockout/overstock outcomes, latency, state size |
| RQ5 | Can on-device co-purchase methods provide useful suggestions? | Compare frequency, ordinary confidence and recency-weighted confidence on the same chronological hidden baskets (D-J3) | Precision and recall at 1, 3 and 5, offline hits, coverage, latency, memory and storage (D-J5). Live acceptance unavailable under D-L1. |

### 16.1 RQ1: reliability and data integrity

**Reliability workloads (D-K2).** Use seeded synthetic records in an isolated test environment. Start from each of the four shop histories in §16.2. For each history, run separate queues of 100, 1,000 and 5,000 pending sync events. This gives 12 baseline combinations. Restore the same starting state before each run. Count queued events separately from starting sales and distinct business operations. Preserve complete linked groups when constructing a queue.

Before introducing failures, record each locally confirmed operation and its stable ID in an independent expected ledger. Compare the recovered state of the server and authorized devices against expected sales, payments, stock movements, cash, baki and balances. Verify that all linked effects of an operation commit together.

| Failure scenario | Required coverage |
|---|---|
| Connectivity | Airplane mode, unstable service, loss of connection during upload, an invalid response and a timeout after server commit. Replay requests with the original IDs. |
| App, phone and server | Stop the app before and after acknowledgment, reboot the phone, interrupt a server batch and recover after an outage. Check durable retry state and pull cursors. |
| Concurrent work | Sync two devices in both orders and concurrently. Include simultaneous last-unit sales, conflicting stock counts, stale product and customer changes, duplicate reversals, a repayment racing a reversal and a delayed pull commit. Apply the approved conflict and review rules. |
| Prolonged offline use | Queue work while authorized. Test reconnection before and after employee and owner access expires at 7 and 30 days respectively (D-C4.1–2). Preserve pending work through expiry. Also test a stale device that missed a retired deletion marker and needs a full resync (D-F6). |

Record which failures were injected for each workload and keep gaps visible. Verify the result after recovery and after any required review. The extreme workload carries the same correctness requirements as the smaller ones.

Definitions: lost confirmed transactions = locally acknowledged operations missing from expected recovered history after retry/reconciliation (legitimate explicit reversals are not loss); duplicate = extra logical effect from an already applied operation; convergence = all authorized devices and backend agree on ledger effects, quantities, balances and resolved mutable revisions after pending changes drain. Record time from restored usable connectivity to convergence; measure bytes sent/received and report retry counts. Report unresolved conflicts and pending reviews separately from successful convergence. Verify every reviewed operation against its original record and owner decision. Report documented rejections separately from accepted sales and from missing records. Primary acceptance is **0 lost confirmed transactions in the defined scenarios** and no duplicate logical effects; a zero-observed-loss test is not a universal guarantee. Report each failure trace, workload size, repetitions and build version. Recovery after physical phone loss is a separate backup question.

### 16.2 RQ2: resource measurements

**Compatibility (D-K1).** On an Android 8.0 (API 26) emulator or physical device, install the release build, launch it and switch between Bangla and English. Complete enrollment online. Disconnect, record a sale, restart offline and check that the sale survives. Reconnect and verify that the sale synchronizes once. Record the device or system image, build and outcome separately from hardware timings.

**Physical benchmarks (D-K1).** Follow the device order in §4. Use the same release build, fixtures and tasks on the selected low-end phone, a mid-range phone and a modern phone. Record the model, variant, chipset, physical RAM, memory extension setting, storage capacity and free space, Android version, build number, security patch, low-RAM flag, app version, dataset size and test conditions. Document any substitutions or unavailable runs. Never attribute another phone’s measurements to the preferred device or substitute emulator timings for a missing physical run.

**Synthetic shop histories (D-K2).** Use these four starting datasets for performance measurements and the queue tests in §16.1. Keep the generator version, seed and starting counts reproducible across builds and phones.

| Shop size | Products | Completed sales before the run |
|---|---:|---:|
| Small | 100 | 1,000 |
| Medium | 1,000 | 10,000 |
| Large | 5,000 | 50,000 |
| Extreme | 10,000 | 100,000 |

Report each tier separately, including any failed or incomplete run. The extreme tier explores capacity. These synthetic sizes establish neither typical shop volumes nor a verified capacity limit.

**Response-time targets (D-K3).** On the selected D-K1 low-end phone, check each small, medium and large D-K2 shop separately. A result meets its target when the measured P95 is at or below the limit. Report the extreme workload separately to identify capacity limits. Report the other phones for comparison. All workloads retain the §16.1 correctness requirements.

| Task | P95 limit | Timing boundaries |
|---|---:|---|
| Cold startup | 3,000 ms | Launch with no app process to the first interactive screen. Reset the process before each trial. |
| Warm startup | 1,000 ms | Relaunch with the app process resident and the activity being recreated to the first interactive screen. |
| Local transaction save | 250 ms | Final confirmation to visible acknowledgment of the complete local commit, including the outbox. Measure network sync separately. |
| Product or customer search | 150 ms | Search input change to updated results on screen. Report product and customer searches separately. |
| Ask Hisab response | 1,000 ms | Submit a supported typed query to the visible answer or required clarification. |
| Single-product forecast | 300 ms | Request to completed forecast for one eligible product, including local history preparation and fitting. Record the forecast horizon. |
| Cart suggestions | 200 ms | Cart change to updated suggestions or a resolved empty result. Checkout remains usable throughout. |

**Timing procedure.** For each release build, device, workload, task and connectivity condition, run 5 warmups followed by 30 measured trials on a reproducible fixture. Preserve the starting conditions of each trial, including the cold or warm launch state. Record warmups separately and exclude them from the statistics. Keep online and offline results separate. Record charging state, temperature, background load and the measurement tools. Preserve failed runs and timeouts with their causes. Flag an incomplete series rather than reporting a pass from fewer than 30 valid timings.

Report median, P95, interquartile range and raw observations. Use nearest-rank P95, the 29th value in 30 ascending measurements. Compare unrounded values. Record missed targets and their traces. Optimize measured bottlenecks and repeat under the same conditions, retaining both results. The repetitions apply to scripted performance tasks. Use separate fixtures for repeated timing so the single sealed language evaluation in §16.3 and other reserved evaluations remain independent.

**Resource use.** Measure download size, installed size, component storage, idle and peak RAM and network bytes separately. State the memory metric and record sync traffic in both directions. Keep release results separate from debug runs. The historical estimates of 38 MB, 90–120 MB RAM and 1.8 seconds establish no performance result for this build.

### 16.3 RQ3: independent language benchmark

**Contributors (D-L3).** Plan for three independent native Bangla-speaking writers familiar with everyday shop language and two separate reviewers. None of the five may be the rule developer. Writers must have had no exposure to the matching rules, development examples or HISAB’s answers. Check eligibility before assigning tasks, including any earlier usability sessions. The developer may supply situations in Bangla covering all eight query intents without giving example wording.

**Separate datasets.** Developer examples and templates belong in the development set. Save the generator and seed where applicable. The three writers independently compose natural questions as they would type them on a phone. Do not use templates, generated sentences, social media or private messages for the unseen set. Neither the developer nor AI may write, select, edit or access the unseen questions before final evaluation. Keep them out of shared prompts, logs and previews.

**Final quotas.** Aim for about 100 questions per writer. Each writer contributes all three language types. After deduplication and review, require at least 300 questions, at least 100 per language type and at least 20 for each of the eight query intents across the whole set. The following example meets the language quotas. Check intent coverage separately.

| Writer code | Bangla script | Romanized Bangla | Mixed | Total |
|---|---:|---:|---:|---:|
| W1 | 34 | 33 | 33 | 100 |
| W2 | 33 | 34 | 33 | 100 |
| W3 | 33 | 33 | 34 | 100 |
| Total | 100 | 100 | 100 | 300 |

Each record: `id`, `text`, `language_type`, `intent`, `entities` (surface span and normalized value), `writer` code, `set`. Classify the original input by letters before normalization. Bengali letters alone count as Bangla script, Latin letters alone as Romanized, and both as mixed. Ignore digits and punctuation for grouping. Keep inputs without letters and inputs containing other scripts in a separate robustness set outside the three language quotas. Use invented customer names, placeholder numbers and no real addresses/shop identifiers.

**Review and custody (D-L3).** One of the two reviewers also serves as the independent custodian. The custodian removes duplicates within the unseen set and checks for overlap with development text using lowercase, collapsed whitespace and Bangla digits converted to 0–9. Preserve the submitted text in retained records. Request replacements from the eligible writers if exclusions leave a shortfall, without exposing development examples.

1. The first reviewer labels the intent and all entity spans and normalized values for every retained question.
2. The second reviewer independently labels a random 20% of the final set without seeing the first labels. Round up to a whole question, with at least 60 for a set of 300. Save the sampling procedure and seed privately.
3. Calculate agreement before discussion. Report percent agreement and Cohen’s kappa for intent, documenting any undefined value. Resolve intent and entity disagreements together and log each decision. Recheck writer participation, language and intent quotas, overlap and sample coverage after any replacements.
4. At task 11.04 the custodian freezes the reviewed set and keeps the file outside the developer workspace. Only its SHA-256 digest enters the project. At task 15.04, after the six configurations are fixed, provide the file only in the private evaluation workspace at `/research/language/heldout/v1/`. Verify its digest before scoring and stop on a mismatch. Record each new version separately. Evaluation access does not grant public release permission (§17).

**Evaluation protocol (D-H6).** Before the independent set is opened, freeze the six configurations in §7.3, the scoring rules, the expected action for each test case and the device measurement procedure. Use separate development examples to tune parameters and verify the comparison code. At task 15.04 run all frozen configurations together in one final evaluation. Keep the version and digest history. If a participant withdraws, follow §17 before retaining or reporting affected results. Never select a new configuration by looking at the held-out results and retesting on the same questions.

**Robustness tests.** In addition to the minimum 300 independent queries, test misspellings, ambiguous customer names, similar product variants, unsupported requests, blank text, digits alone, punctuation and other scripts. Record whether a correct response should answer, clarify or explain that the request is unsupported. For unresolved identities require clarification without disclosing individual figures. Keep these tests outside the eight-intent accuracy denominator and report their source, sample counts and outcomes separately.

**Scoring.** Report intent accuracy as correct intents divided by all eligible questions. Measure entity precision, recall and F1 using fixed span and normalized-value rules. Measure exact amount accuracy only where an amount is required. For identity questions, report correct and incorrect record selections against the expected shop-local ID, including wrong answers given instead of clarifying. Report necessary clarifications handled correctly and unnecessary clarification requests separately. Compare answers to expected results from the same shop records. Give counts and denominators, with N/A for an empty denominator.

For each configuration and script group, report observed median and P95 response time, idle and peak memory and storage from the single frozen run. Report D-K3 timings on separate fixtures independently. Report sample counts and per-group confusion matrix; confidence intervals for proportions may use a stated binomial method, with writer-level dependence discussed. The 300-example minimum cannot establish coverage of all dialects. RQ3 evaluates the eight typed query intents only. Keep language-group labels based on the original input. Check factual results independently of output formatting and test D-H4 rendering separately. Test D-H2 separately for correct form selection, extracted values, clarification, authorization and zero unconfirmed writes. Keep those results separate from query accuracy and held-out sentence quotas.

### 16.4 RQ4: forecasting data and split

**Sales research sources (D-L1, Option B).** Use reproducible synthetic data and suitable licensed public datasets for RQ4 and RQ5. Do not recruit operating shops for sales data, collect their transaction histories or make completion depend on pilot participation. Report synthetic and public results separately. Neither establishes actual adoption or sales outcomes in Bangladeshi shops.

- **Synthetic histories.** Save the generator, version, configuration and seeds. Cover steady sales, trends, weekly seasonality, intermittent sales, Ramadan/Eid scenarios, new products and discontinued products. Generate demand and stock movements separately so stockouts, observed sales and unmet quantities can be checked against known values. Apply D-I2 to the observations visible to each method.
- **Public histories.** Verify provenance, permitted uses, dates, product identifiers, quantities and coverage before inclusion. Keep the minimum fields needed for analysis. Derive stockout flags only when supported by inventory evidence. Keep missing availability unknown and document which analyses are possible. When a source lacks required fields, report the limitation and use the synthetic scenarios for the affected checks.

At each prediction date, use only data then available. Keep the effective business date and the time each change became available for replay. Report gaps separately and exclude unknown targets from error calculations. Keep the original predictions when later corrections arrive (D-I2). The 14-day and 3-selling-day minimums in D-I1 govern live advice. Evaluate their coverage separately from forecast accuracy. The 30-day stockout outlook does not change the evaluation split. Require at least 56 days per synthetic or public series for the full forecasting comparison. Report shorter series separately for insufficient-history tests. Reserve the final 28 days before exposing development data and verify the split at task 15.01. Tune the eight methods only on earlier history using §8.2. Preserve the frozen settings throughout the final test.

**Expanding history (D-I4).** Run two separate comparisons for each shop and product. Begin development with days 1–14. At each forecast date use only the records available through the preceding shop day. Save each prediction before revealing its targets. Expand the history as observations become available. Apply the same schedule to all methods. Record missing forecasts and the reasons under §§8.1–2.

- **Next day.** Predict one shop day and advance one day.
- **Seven days.** Predict all seven daily quantities together and advance seven days. Keep each block fixed as its days unfold. Only complete blocks within a single partition qualify. A partial block at the end of development can still supply daily observations and history for the first test forecast.

Start both test schedules at the first reserved day with all permitted earlier history. During testing, update model state only from observations available before each new forecast. Never use test outcomes to tune parameters, choose a method or revise earlier forecasts. Keep reserved basket data out of development (§16.5 and task 10.12).

| Schedule for 56 complete days | Development targets | Final test targets |
|---|---|---|
| Next day | Days 15–28, one at a time (14 forecasts) | Days 29–56, one at a time (28 forecasts) |
| Seven days | Days 15–21 and 22–28 (2 blocks) | Days 29–35, 36–42, 43–49 and 50–56 (4 blocks) |

**Errors and scaling (D-I4).** Score each schedule separately. For a forecast, calculate MAE as the mean of absolute daily errors in the product’s base unit. For a complete seven-day block also report the absolute difference between the predicted and actual weekly totals. Opposite daily errors can cancel in that total. Never fill unknown targets with zeros. Report the number of usable days and omit incomplete totals. Report results both including and excluding stockout days.

Use the same scale for all methods at a given forecast date. Compute the mean absolute change between consecutive usable calendar days in the training history only (lag 1). Never bridge a gap. Divide that forecast’s daily MAE by this scale for MASE. If the scale is zero or there are no usable pairs, retain MAE, mark MASE unavailable and count those cases. Avoid percentage errors that require division by zero sales.

**Product weighting (D-I4).** Compare methods on matching forecast dates and targets, with coverage and exclusions reported separately. Within each shop and product, average the defined forecast scores for each schedule. For the primary cross-product comparison, average the resulting MASE scores with one equal vote per eligible shop-product series. Keep raw MAE in comparable units. Separately weight product scores by actual units sold on the shared scored dates within each compatible unit group. Report an unavailable weighted score when total volume is zero. Never pool unlike units or use future volume to make forecasts.

**Inventory outcomes (D-I5).** Run the matched scenarios in §8.4. Report stockouts, unmet demand, average closing inventory, excess frequency and quantity, and the separate effects of delayed deliveries and order restrictions. Report how many periods could be scored in each partition. Record latency and state size. Report with/without stockout days; acknowledge censoring and no direct observation of lost demand. Apply the eligibility checks, weighted ranks and ordered tie-breaks in §8.4.1 (D-I6) on development data. Freeze the single default before final evaluation. Preserve all methods' results and hyperparameters. No claim of real-world financial benefits from simulation only.

### 16.5 RQ5: association evaluation

**Reserved baskets (D-J5).** Use chronological synthetic baskets and suitable licensed public purchase records under D-L1. Generate known pairs, independent products, sparse histories and oversized sales. For public data, reconstruct distinct purchases from reliable transaction identifiers. Never pool baskets from different sources or stores. If store identifiers are absent, label the source as a single dataset benchmark without claiming shop-level results. Report each source separately. Apply D-J1 before reserving the most recent 20% of eligible baskets in each shop. For reproducibility, round the reserved count up to a whole basket and break timestamp ties by stable sale ID. Record exclusion counts and fix the split before exposing development data. Verify it at task 15.01. Protect the union of reserved forecasting and basket data wherever the datasets overlap. Never train on reserved co-purchases. At each prediction date, use only permitted earlier sales in the D-J1 window.

**Reproducible reveal.** Keep single-product sales in eligible history. Count reserved baskets with fewer than two distinct products separately because they cannot supply both an input and a hidden target. For each remaining basket of m distinct products, reveal the first floor(m/2) and hide the rest. Use first occurrence in the recorded cart order where reliable. Otherwise start with sorted product IDs and use a seeded shuffle. Freeze the shuffle procedure, seed and resulting reveal lists before running any method. Keep the same visible and hidden product IDs for every comparison. Do not use the completed basket to infer availability at prediction time. If public data lack stock records, report ranking-only results separately and test D-J4 stock filtering on synthetic fixtures.

**Three rankings.** Apply D-J2 thresholds to the raw counts and use the same candidate exclusions, availability evidence and tie-breaks for all three D-J3 methods. Sum shared counts for frequency, raw confidence for ordinary association scoring and confidence with a 30-shop-day half-life for recency weighting. Freeze settings before testing. Report each ranking at K = 1, 3 and 5. Five is a research cutoff only. Live checkout continues to use the recency ranking with at most three suggestions (D-J4).

**Offline measures.** For each testable basket, take up to K distinct suggestions. Let R be the number returned, H the number of hidden products and M the number returned that match a hidden product.

| Measure | Per-basket calculation |
|---|---|
| Precision@K | M / R for a nonempty list, based on the actual list length. Score an empty list as zero by convention. |
| Recall@K | M / H |
| Hit | 1 if M is positive, otherwise 0 |
| Coverage | 1 if R is positive, otherwise 0 |

Average each measure over the same testable baskets, including empty predictions as misses even when the shop has little history. Report the number of empty lists, testable baskets and exclusions. If there are no testable baskets, report the metrics as unavailable. Record median and p95 execution time, peak memory, pair-cache storage and behavior with no history under the same device and workload conditions (§16.2).

**Live acceptance (D-J5).** Under D-L1, record live shop acceptance as unavailable. Counts from scripted usability tasks, public invoices and synthetic baskets cannot establish live acceptance. For any separately authorized future live study, divide the number of distinct displayed products successfully added through a suggestion by the number of distinct products actually displayed, counting each product once per shop and sale in each total. Pool these counts across observed sales. A refresh, repeated display, draft recovery or repeat tap cannot add a second count for that sale and product. Dismissed products remain in the denominator. Manual additions and failed taps do not count as acceptances. Report both counts and mark the rate unavailable when nothing was displayed or no live observations exist. Keep simulated tasks separate. Offline hits and live acceptance do not establish incremental revenue.

### 16.6 User validation

**Small volunteer study (D-L2).** Recruit 5–10 volunteers for an exploratory usability study after the applicable institutional determination and any required approval. Obtain informed consent before each session under D-L4 (§17). Participation is voluntary and declining has no effect on access to HISAB. Owning a shop is unnecessary. Seek a range of Android experience and language preferences. Cover both Bangla and English across the study and record the interface language used for each task. A person who has seen Ask Hisab’s answers is ineligible to write unseen questions under §16.3.

**Tasks.** Use the same fictional shop, products, customers, prices and balances for each session. Reset the fixture between participants. Do not request real shop records, customer details or financial information. Prepare equivalent instructions in Bangla and English. Describe the goal without demonstrating the steps. Define the expected result and starting state for each task before testing.

| Task group | What to check |
|---|---|
| Sales, baki and repayments | Record cash and credit sales, add a debt and receive a repayment. Check the resulting stock, cash and balance against the fictional records. |
| Finding information | Look up stock and a customer balance through the regular screens and Ask Hisab. Find a reorder suggestion and explain it. |
| Cart suggestions | Add a suggestion in one example and dismiss one in another. Check that the operator controls the cart. |
| Offline use and correction | Complete a sale offline, reopen the app, correct an error and verify the result after reconnecting. |

**Observation sheet.** Use a participant code, task ID, interface language and device. Record completion without help, completion with help or incomplete. Time from the start of the task to the correct result or stopping point. Count taps and errors, describe assistance and note any obstacles. Record skipped tasks separately. Report both unaided and overall completion rates with the number of attempts. Summarize times, taps and mistakes by task and interface language. Distinguish incomplete attempts from completed timings. Report actual participation and missing observations.

**Structured feedback.** Offer the same brief questionnaire in either language. For each item, use a five-point agreement scale from 1 (strongly disagree) to 5 (strongly agree), with a separate skip choice. Report response counts per item. This is a project questionnaire with no standardized usability score.

| English | বাংলা |
|---|---|
| I could find the feature I needed. | আমার যে সুবিধাটি দরকার ছিল, সেটি খুঁজে পেয়েছি। |
| The instructions were easy to understand. | নির্দেশনাগুলো সহজে বুঝতে পেরেছি। |
| I could tell when a transaction was saved. | লেনদেনটি কখন সংরক্ষিত হয়েছে তা বুঝতে পেরেছি। |
| Overall, I was satisfied with HISAB. | সব মিলিয়ে হিসাব ব্যবহার করে আমি সন্তুষ্ট। |

Invite volunteers to describe what was difficult and what they would change. Report feedback as non-identifying themes and group-level results only. Keep individual observations, ratings and comments private (D-L5). Keep task observations separate from the independent language benchmark and D-L1 sales datasets. Scripted suggestion taps give no live acceptance estimate. Describe findings as exploratory and limit conclusions to the tasks and volunteers observed.

## 17. Dataset governance and reproducibility

**Data boundaries (D-L1).** Use synthetic and licensed public inputs for forecasting and basket research. Appendix C’s pilot sales collection procedure is superseded for this release. Keep the independent language benchmark and D-L2 usability sessions separate from the sales datasets.

**Consent and privacy (D-L4).** Before involving language writers, reviewers or usability volunteers, obtain the applicable university ethics determination and any required approval. Provide a plain Bangla consent form and an English copy. Explain the purpose, tasks, data collected, who can access them, retention, intended publications, how to withdraw and how to contact the study team. Participation is voluntary and separate from access to HISAB. Record informed consent before participation.

Use participant codes in research records. Store the consent records and any code-to-person lookup privately, encrypted and separate from the datasets and repository. Limit access to those handling consent or withdrawal. Coded records remain potentially identifiable while a lookup exists. Exclude names, real customer records, phone numbers, addresses and other identifying details from research exports. Check fictional names, scan for 01 followed by nine digits and inspect free text, filenames, screenshots and metadata for accidental disclosure.

**Separate permission to publish.** Before publicly releasing contributed material, show the contributor what would be shared, where and under what terms. Obtain a separate, explicit confirmation covering that material and record it privately. Silence, participation and an earlier agreement to research use do not grant publication permission. Withhold material if confirmation is missing, declined or withdrawn. Private analysis may continue only within the participant’s remaining consent. Check permission again if the material or proposed terms change.

**Withdrawal through publication.** Accept withdrawal before the relevant material or result is first made public, including after dataset freeze or analysis. A public repository, preprint or permanent archive can precede the paper. Explain this timing before participation and warn that copies already made public cannot be guaranteed to be recalled.

1. On withdrawal from research, stop using the contribution. Pause affected releases, locate the participant’s records by code and remove their contribution from working data, exports and pending publications. Check derived files and results. Handle private records according to the applicable institutional procedure.
2. If the affected version was frozen, retire it from use. Create a new version without the withdrawn material and compute a new digest. Never silently overwrite a frozen file. Keep a non-identifying change record with version references and the reason for replacement. The reproducibility record must not preserve withdrawn content in public files.
3. Recheck eligibility, quotas and independent review. The D-L3 custodian obtains eligible replacements if needed and keeps unseen questions sealed. Recalculate affected results and repeat affected evaluations as necessary with the original settings. Never tune on disclosed questions. If fresh independent evidence is required, obtain it or mark the claim unsupported.
4. Update tables, manifests, reports and archives awaiting release. Recheck publication permissions before sharing. Record limitations if an affected result cannot be reproduced.

**Private research data (D-L5).** Keep raw participant contributions, individual usability records, consent documents and identity lookups encrypted outside the repository. At the v1.0.0 research release, record the actual release date and schedule deletion of raw research data 12 months later. Honor earlier withdrawals under D-L4. Follow applicable institutional requirements for records that must be deleted sooner or retained longer. Document the reason and review date for any exception. Keep consent evidence separate and private throughout its required retention period.

Include private working copies, exports and research backups in the deletion plan. Record completion without copying personal information into the deletion log. The schedule concerns research files only. It does not change business records, shop backups or sync retention. Check every public artifact against the following rules before release.

| Material | Public release rule |
|---|---|
| Independently written language questions | Release only de-identified questions and annotations covered by explicit D-L4 confirmation and applicable rights. Omit unapproved material and private identity links. Describe any difference between the evaluation set and the public subset. |
| Usability study | Publish aggregate task outcomes, questionnaire summaries and non-identifying themes only. Suppress identifying small-group details. Never publish individual logs, responses, recordings, consent forms or contact information. |
| Synthetic data and software | Publish reproducible synthetic datasets, generators, random seeds, configurations, evaluation and aggregation scripts, and shareable benchmark results. |
| External datasets | Check the source terms for each version. For restricted inputs, provide permitted references, preparation scripts and clearly labeled synthetic substitutes. Keep restricted files out of the public package. |

**Software and dataset licenses (D-M2).** Retain the repository’s [MIT license](LICENSE) and existing copyright notice for original HISAB software, including the Android app, backend, generators and evaluation scripts. Keep the license text with distributed copies. Document dataset rights separately in the release package.

| Material | Release rule |
|---|---|
| Original HISAB datasets cleared for publication | Apply [Creative Commons Attribution 4.0 International](https://creativecommons.org/licenses/by/4.0/) (CC BY 4.0). Include the license link, approved attribution, source, version and change history in each dataset card. This covers original synthetic datasets and independently authored material only where the rights permit it. |
| Contributed language questions and annotations | Confirm permission to release the specific material under CC BY 4.0 using D-L4. Explain reuse, including commercial reuse, before confirmation. Use privacy-preserving attribution and omit anything without the required rights or permission. |
| External datasets, fonts, libraries and other third-party assets | Preserve their applicable licenses, attribution and notices. Verify redistribution terms separately. For restricted inputs, follow D-L5. |
| Private research and business records | Exclude them from the public package. Neither public license authorizes publishing these records. |

**Reproducibility.** Give every released dataset its own version, license, attribution, dataset card and checksums. Record which results can be reproduced from the released files. Give a partial public dataset a distinct version and digest. Never present a synthetic substitute or a reduced question set as the original independent evaluation. Keep restricted evaluation files separate from the public release, even when their working paths match the layout below.

```text
research/
  language/dev/v1/
  language/heldout/v1/
  forecasting/synthetic/v1/
  forecasting/public/v1/
  suggestions/synthetic/v1/
  suggestions/public/v1/
  sync/
  performance/device-research/
  [benchmark scripts, configurations, permitted results, aggregation scripts]
```

Each dataset folder includes permitted UTF-8 CSV or JSONL data or a documented retrieval procedure, DATASET_CARD.md (sources, dates, counts, license, gaps and applicable participant codes and ethics references) and SHA256SUMS. Results identify dataset version/hash, software tag/commit, device/environment, configuration, random seed and metric definition. Source scripts generate tables from raw results; manual spreadsheet edits must not be the only record. At task 16.03 verify rights, D-L4 publication confirmations, current withdrawal status and D-L5 release rules before applying D-M2 and assembling the public package.

## 18. Development lifecycle and milestones

**D-A4.1 · Solo development with AI assistance.** One developer owns Android, the backend, synchronization, testing, documentation and research coordination. AI can assist with implementation, review and test preparation. The developer reviews changes, runs the checks and records the evidence for each milestone.

The independent language benchmark remains separate from development. Arrange three eligible Bangla-speaking writers and two independent reviewers under D-L3 (§16.3). One reviewer safeguards the unseen set. Keep both the developer and AI from accessing its contents before final evaluation.

Research planning begins in P01. Obtain the required institutional determination and consent before involving participants. Use the D-L3 assignments for independent language preparation. Prepare D-L1 datasets and freeze chronological splits at P10. P15 covers the five experiments and the D-L2 usability study with 5–10 volunteers. Plan the SoftwareX contributions and their evidence in P01 and collect verified results throughout the build. P16 verifies the signed build, packages the public evidence and archives v1.0.0 before the final manuscript is written. Use the same evidence for any CSE 3200 report (D-M5). Publication depends on editorial review and peer review.

**D-A4.2 · No fixed deadline.** Prioritize correctness, software quality and completion of the research. Mark a milestone complete only after its applicable checks pass and the evidence is recorded. Keep failed or pending checks visible. The 56-day minimum in §16.4 is a dataset history requirement. It creates no waiting period for pilot sales.

**D-A4.3 · Fresh development roadmap.** Follow the [HISAB build roadmap](HISAB_Build_Roadmap.md) for the implementation order and acceptance checks. Its 139 tasks cover F01–F23 and map back to all 116 steps in Appendix B. The 16 stages below organize the work for one developer. They carry no completion claims. Appendix B preserves the original guide for traceability. Appendix D's eight-week sprint describes the earlier prototype.

**Combined development strategy · 19 December 2026.** Follow the [preview sequence and six owner reviews](HISAB_Build_Roadmap.md#combined-development-strategy). Allow the isolated P02 preview to overlap independent P01 preparation and server setup. Put the fictional shop on a phone early. Use its feedback to improve the design, then implement small end-to-end workflows with the approved access and offline guarantees. Run focused checks as each behavior changes and group manual feedback at the planned milestones. Keep §18.1, P14–P16 and the independent research requirements intact. Maintain the [shared handoff](docs/PROGRESS.md) across Codex and Claude Code sessions.

| Stage | Build focus | Tasks |
|---|---|---|
| P01 | Scope and research preparation | 01.01–01.07 |
| P02 | Executable foundation and interactive preview | 02.01–02.11 |
| P03 | Data contracts and access | 03.01–03.10 |
| P04 | Reliable offline writes and synchronization | 04.01–04.09 |
| P05 | Products and customers | 05.01–05.07 |
| P06 | Baki, payment methods and cashbook | 06.01–06.08 |
| P07 | Stock, costing and expiry | 07.01–07.08 |
| P08 | Checkout and linked corrections | 08.01–08.10 |
| P09 | Receipts, business reports and Home | 09.01–09.09 |
| P10 | Recovery, reliability and research dataset preparation | 10.01–10.12 |
| P11 | Typed Ask Hisab and independent language data | 11.01–11.11 |
| P12 | Trends, forecasting and replenishment | 12.01–12.11 |
| P13 | Cart suggestions | 13.01–13.05 |
| P14 | Full regression and performance | 14.01–14.07 |
| P15 | Frozen candidate and research evaluation | 15.01–15.08 |
| P16 | Signed release, archive and publication | 16.01–16.06 |

For each task, review changes, run applicable checks and retain the evidence against its ID. Record demonstrations, actual completion dates and release tags as they become available. The requirements below define the expected results. Update the roadmap and these checks together when a decision changes them.

### 18.1 Requirements-to-verification summary

| Requirement group | Verification |
|---|---|
| P02 interactive preview (02.09–02.11) | Verify bilingual navigation, a simulated partial payment and baki, cancellation, reset and offline feedback with fictional data. Check isolation from real accounts, shop storage and network services. Exclude preview code and fixtures from the signed APK. Use separate evidence for actual enrollment, financial effects, synchronization and research. |
| F01–F05 | Unit tests for quantities, money, sale totals, balances, reversal; Room integration; identical domain fixtures in backend; airplane-mode end-to-end flow |
| Large entries (D-D1.2–3) | With the other value below its threshold, test ৳99,999.99, ৳1,00,000 and ৳1,00,000.01, then 999.999, 1,000 and 1,000.001 kg. Expect a warning at and above each threshold. Repeat with both reached together. Change each setting independently as owner and repeat after restart in Bangla and English, online and offline. Verify the displayed amount or quantity and unit. Test cancel, edit and confirm. Confirm once and retry sync without a second prompt or duplicate entry. Verify that malformed input and overflow cannot be confirmed. |
| F01 and F03 conversions | Verify the two-sack example in §5.3.1 offline, after restart and after repeated sync. Check 1 litre = 1,000 ml and 1 dozen = 12 pieces. Use cartons of 24 and 12 packets for two products. Check missing factors and unrepresentable quantities are rejected. Change a pack size after a sale and verify its original receipt, quantities and cost are preserved on reversal. |
| F01 quantity precision | Verify unit-based suggestions and authorized overrides from 0 to 3 decimal places on both predefined and custom units. Test two products sharing a unit with different precision. With zero decimals accept 6 eggs and reject 6.5. With three accept 1.250 kg and 0.001 kg and reject 0.0005 kg. Verify invalid input leaves stock and sales unchanged. Check offline entry, restart, sync, server validation and exact reversal after a precision change. |
| F01 selling-price history (D-G7) | Change ৳80 to ৳90 and then ৳100 offline without intervening sales. Supply a reason for only one change. Verify two entries, both operators and times, unit and current price after restart, profile switch and repeated sync. Check canceled and unchanged edits, a free line, a purchase-cost edit, both D-F4 outcomes, read-only access, shop isolation and unchanged historical receipts. |
| F01 product units | Select a predefined unit and switch between Bangla and English. Create বস্তা offline, reuse it on two products and verify the label survives restart and language changes. Sync to another phone in the same shop twice. Check that both products reference the same unit and that another shop cannot use its ID. Verify the unit in stock, checkout, receipts and reports. |
| F02 and F03 return condition | Sell five packets at ৳40 each with a constant ৳20 unit cost. Return two, one resellable and one damaged. Verify an ৳80 adjustment, three packets still eligible, one additional sellable packet, a ৳40 reduction in cost of goods sold and one linked ৳20 damage loss. Verify no second cash or stock deduction. Test all resellable, all damaged, incomplete and excessive splits, cancellation, missing costs, offline restart and repeated sync. |
| F02, F05 and F17 return settlement | For a ৳1,000 sale with ৳800 paid, return ৳350. Verify ৳200 less baki and, in separate runs, a confirmed ৳150 cash refund, digital refund or customer advance. Only the cash refund reduces physical cash. Check returns below and equal to the outstanding balance, a fully paid sale, an unidentified customer, a free item, unrelated debts, cancellation and offline sync retries. Verify each effect occurs once, with no new repayment. |
| F02 and F15 original sale details (D-G3) | Sell Coca-Cola 250ml at ৳30, rename it Coke 250ml and raise the catalog price to ৳35. Verify history and both receipt languages retain the original name and ৳30 while the product link opens the current record. Test deactivation, deletion, offline restart, sync and restore. In separate runs return or reverse the original line at ৳30. Check repeated products with different line IDs, paid and free lines, unit changes and split checkout followed by repayment. Regeneration must not change the ledger. |
| F02 customer returns | Sell five packets at ৳40 each. Change the catalog price, then return two and verify an ৳80 adjustment. Reject a further four. Return the remaining three for ৳120 and verify a cumulative ৳200 adjustment. In separate runs test a full return, a free line, fractional quantities, cancellation, an already reversed sale and offline sync retries. Check distinct dates, operator history, original references and no duplicate effects. |
| F02 free items | Test the mixed and entirely free sales in §5.3. Check missing reasons, canceled confirmation, paid and free units of the same product, unchanged catalog price and free lines on receipts. Verify the mixed sale charges only ৳40. Verify the entirely free sale has no payment, cash or baki entry. Check offline save, restart, sync retry, recorded reason, stock, costs, missing-cost flags and reversal. |
| F02 cash received and change | For a ৳370 cash sale, test blank tender, exact tender, ৳500 tender and insufficient tender. Check no change fields for blank tender, zero change for exact tender and ৳130 change for ৳500. Repeat the split example in §5.6. Recheck after editing the allocation. Verify checkout, offline receipt, regenerated PDF, cashbook and payment totals after restart and sync retry. Check that digital-only, fully free and full-credit sales omit cash tender. |
| F02 line rounding | Use identical Kotlin and TypeScript fixtures. Check 499, 500 and 501 thousandths of a poisha, both signs and zero. Verify ৳113.125 rounds to ৳113.13 and ৳113.135 to ৳113.14. Two separate lines of ৳113.125 must total ৳226.26. Verify the receipt, payment allocations and baki reconcile to that total and a full reversal cancels every recorded poisha. |
| F03 opening stock | Create three products offline with blank, zero and positive opening counts. Verify only the blank one shows “Stock not counted yet” and receives no stock-based alert or suggested order. Check reports, Home, Stock and Ask Hisab after restart and repeated sync. Record a receipt of 3 before the first count of 10 and verify 10 on hand with the receipt preserved. |
| F03 physical corrections | Start separate runs with 50 packets. Enter a count of 45 or a change of −5. Both previews show 45 and each confirmed run adds one −5 movement with reason and operator. Repeat with count 55 or change +5 and with a physical count of zero. Test blank reasons, cancellation, permissions, fractional units, offline restart and repeated sync. Verify prior history and first-count behavior remain intact. |
| F03 concurrent offline sales | Start both phones with one counted bottle. Two authorized operators each sell one offline for ৳40 cash. Sync in either order, retry after a lost acknowledgment and restart. Both phones must show −1 bottle, two sales, ৳80 revenue, a single ৳80 net cash increase and the original operator on each sale. Verify a single conflict, deny employee sign-off and require an explicit owner review. Review alone leaves stock at −1. Confirm a physical count of zero with a reason and verify the +1 correction applies once. Repeated sync preserves the review and both sales. |
| F03 stock shortage | With one counted unit, sell one, two and five units in separate runs. Expect 0 without a shortage warning, then −1 and −4 after explicit confirmation. With three bottles, sell five across multiple lines and verify −2. Test cancellation, edits, mixed units, free items, offline restart, sync retry and reversal. Verify each confirmed sale posts once and no canceled sale changes the ledger. Check the uncounted state separately. Test concurrent sales under D-E3.2 and shortage costs under D-E3.3. |
| F05 and F12 Show Customer (D-H7) | For two customers named Rahim, choose one with ৳500 credit, a ৳200 repayment and ৳100 more credit. Verify dated entries, running balances of ৳500, ৳300 and ৳400 and final baki of ৳400. Test both languages offline, large text and screen-reader output. Check that only the selected ledger is exposed. Test an unauthorized operator, Back, shortcuts, app switching, restart, timeout, phone lock, failed or canceled unlock and revoked access. Verify shared-phone PIN and personal biometric or PIN exit. Compare ledger and outbox counts before and after viewing. |
| F05 and F17 manual amounts | Try ৳0 and −৳500 for new credit, repayments, cash income and expenses online and offline. Check that each form rejects the entry, explains the positive amount requirement and guides the operator to a permitted correction. Verify unchanged balances, history and outbox. Test server validation, restricted operators, positive entries of each type, signed ledger effects, linked reversals and the free-sale exception. |
| F05 opening date | On 16 December 2026 in the shop’s timezone, verify the default is 16 December and reject 17 December. Enter Rahim’s ৳5,000 opening debt offline with an effective date of 10 October 2026. With no other entries, verify ৳0 outstanding on 9 October and ৳5,000 on 10 October. Sync on 17 December and check both devices retain the October effective date, December creation and server receipt timestamps, and unchanged sales totals. |
| F05 opening debt due date | Enter a ৳5,000 opening debt offline with an earlier effective date and no due date. After restart, repeated sync and the passage of time, verify both devices show ৳5,000 outstanding, a blank due date and no overdue amount or overdue frequency observation. Repeat separately with an explicit due date. Verify it survives sync independently of the effective date and apply D-D6 and D-D10. |
| F04 customer selection (D-G2) | Create three customers named Rahim offline, including two with no phone. Verify separate generated IDs, optional nicknames and notes, and an explicit choice among matches. Test identical names with all optional fields blank, shared phone numbers, same-name customers created on two devices and another shop with the same owner. Post ৳500 baki and a ৳200 repayment to one ID. After edits, restart and repeated sync only that ID owes ৳300. Verify ambiguous Ask queries request selection, canceled choices change nothing and receipts omit private notes. |
| F05 duplicate openings | Create a ৳5,000 opening debt for Rahim. Block another opening for the same customer even with a different date or amount. Repeat after repayment. Test an authorized linked correction, history and later ordinary credit. Separately enter ৳5,000 on two offline phones for the same customer. Sync in both orders and retry. Verify one ৳5,000 opening effect, a visible conflict and no lost records. Check that different customers with the same name and customers in other shops remain independent. |
| F13, F16, F17 and F21 business dates (D-G5) | Set one shop to 04:00 and keep another at midnight. In the first shop record ৳100 cash sales at Tuesday 01:00, 03:59 and 04:00. Monday gains ৳200 and Tuesday gains ৳100. The midnight shop would assign all ৳300 to Tuesday. Verify an unpaid Monday debt becomes overdue at 00:00 in both shops. Check actual receipt times, daily totals, cash closing and opening, Ask, demand, exports and reversals. Repeat offline with a different phone timezone, delayed sync, a suspect clock and a later cutoff change. Confirm no gaps, duplicate entries or rewritten history. |
| F05 overdue cutoff | Set a ৳1,000 debt due 20 December 2026 and apply ৳300 on that date. Verify ৳700 outstanding throughout, ৳0 overdue just before shop-local midnight and ৳700 overdue at the start of 21 December. Repeat offline and with a device in another timezone. Check the ledger, reports and Ask Hisab agree. Verify full repayment removes the overdue amount and that undated and reversed debts contribute nothing. |
| F05 partial repayment allocation | On 16 December, apply ৳300 against ৳500 due 30 December and ৳300 due 10 December. By default the first debt retains ৳500 and the second clears. Manually select the first instead and verify ৳200 and ৳300 remain. Test a payment spanning both debts, the undated example in §7, cancellation, offline confirmation, restart, sync retry and reversal. Check the ledger, reports, repayment insights and Ask Hisab use the same allocations. |
| F02, F05 and F17 credit sale reversal | Run the two §3.2 reversal outcomes independently. Verify explicit choice, cancellation, original repayment history, restored stock and cost, ৳0 owed, and either ৳580 cash with no advance or ৳630 cash with ৳50 in advance. Repeat for a fully repaid sale, digital refund, one payment shared across debts, offline restart, duplicate attempts and sync retry on two devices. Preserve unrelated allocations and check each effect occurs once. |
| F05 excess repayment | With ৳500 owed, enter ৳700. Check warning, edit and cancel without ledger effects. Confirm offline and verify ৳0 owed, ৳500 repaid, ৳200 advance and one ৳700 receipt. Check the breakdown on screen, in reports and on the receipt. Cash increases by ৳700 once for cash and stays unchanged for digital. Verify no sales revenue, no effect on another customer and no double counting after restart and repeated sync. A payment of exactly ৳500 against ৳500 requires no excess warning. |
| F05 opening balance | Start with a new customer. Enter ৳500 owed offline, receive ৳200, then sync twice. Verify ৳300 outstanding and ৳200 collected on both devices. Sales and stock stay unchanged. Each entry appears once. |
| F06 and F12 first use | Open a fresh installation in airplane mode. Verify the setup message in both languages and no business writes. Connect, interrupt registration after server acceptance and retry. Verify exactly one shop and one completed enrollment for that device. |
| F06 and F12 draft recovery (D-H8) | Offline, interrupt a 15-product sale and a repayment edited to ৳500. Restart and verify no disclosure before authentication, to another operator or shop, or in Show Customer. Check the original selections, quantities and edited amount. Resume with changed prices, balance or permissions and check validation. Discard and restart. Verify no business effects, backup contents or outbox entries from drafts. |
| F06–F07 interruption during confirmation (D-H8) | Stop before local commit, after commit before success appears and before sync acknowledgment. A rollback leaves the saved draft recoverable. A commit leaves exactly one complete operation and no recoverable draft. Replay a delayed autosave, repeated confirmation and sync retry. Verify no draft reappears and no duplicate cash, stock or ledger effects occur. |
| F06–F07 return visit | Restart the enrolled device offline with valid access. Save a sale and a repayment. Restore connectivity and verify automatic sync without manual intervention, with each effect applied once. |
| F06 and F12 offline limits | Use a controlled clock to reproduce §4.4 for an owner and employees, including a manager. Check immediately before, at and after each limit. Confirm local unlock, restart and profile switching leave the expiry unchanged. Verify that reaching the limit preserves the outbox and original operator IDs. |
| F06 and F12 renewal | Reconnect before expiry. Verify that a successful server check automatically renews only that profile on that device. Repeat with a failed check, connectivity without server access and a revoked session. None may extend offline authorization. Recheck the password reset cases in §4.1.11. |
| F06 and F12 return after expiry | Test the 7-day employee and 30-day owner limits. Verify that local authentication alone cannot unlock an expired profile. Reconnect and revalidate, then cancel or fail the local check. Confirm that business data and actions remain locked after sync, a profile switch and restart. Authenticate locally as the correct operator and verify access with current permissions. |
| F12 PIN length | Test four-digit PINs for owners and employees, including one with a leading zero. Check setup, change, personal unlock, biometric fallback and shared-phone switching. Reject empty, three-digit, five-digit and nonnumeric inputs. Verify that extra digits cannot silently become a valid PIN. Repeat after restart. |
| F12 incorrect PINs | On personal and shared phones, test failures 4–5, 9–10 and 14–15. Check the 1-minute and 15-minute waits just before and at expiry. Verify that restart, switching profiles and biometrics cannot bypass a lock. Check that successful unlock resets the count. After 15 failures, test offline access, reconnection alone, failed sign-in and successful online sign-in. Verify profile isolation and preservation of unsent records and operator IDs. |
| F12 automatic locking | Check just before and at 30 minutes of inactivity on personal devices and 5 minutes on shared devices. Repeat with the app in the background. Confirm that operator interaction restarts the timer. Lock the phone before each timeout and verify that unlocking the phone alone does not reveal business data. Check local authentication, unsynced work and existing access restrictions after return. |
| F12 forgotten PIN | Test owners and employees on personal and shared devices. Reject offline, biometric-only, wrong-password and revoked-access attempts. Check cancellation leaves the PIN unchanged. Verify that the operator's online password allows a new four-digit PIN without additional owner approval. Test the old and new PINs, other profiles and devices, permissions, unsynced records and attribution. Repeat after 15 failed PINs and verify that online authentication is still required. |
| F12 personal unlock | Test owner and employee profiles on their respective personal devices. Verify PIN unlock offline, biometric opt-in, successful biometric unlock and fallback to PIN after failure or cancellation. Repeat without biometric support and after ordinary offline expiry and successful server revalidation. |
| F12 shared unlock | On a shared phone, use distinct test PINs for an owner and two employees. Require the selected profile’s PIN on unlock and switch. Reject the wrong PIN without exposing the previous profile. Verify biometric unlock is unavailable after switching from personal to shared use, including after restart. |
| F12 expiry exceptions | Repeat with an unreachable server, revoked access and a password reset. Verify that none can be cleared by local authentication alone. Check another authorized profile independently. Reconcile queued transactions after authorized sync and verify the original operator and exactly one effect per operation. |
| F12 revocation scope | Use two employees on two phones with an owner profile on the shared phone. Test each §4.5 action independently. Check all affected and unaffected profiles. Reactivate a suspended employee with one revoked device approval and verify that approval stays revoked. Confirm prior sales, payments and operator history remain intact. |
| F12 device list and access history | Check that the owner sees the correct shop devices and last successful connections. Connect with one profile and verify that another profile's offline period does not renew. Verify the actor, target, scope and time for each action. Retry a request after a lost response and verify one recorded change. Check that employees and other shops cannot administer access. |
| F06 and F12 offline revocation | Revoke access while the affected phone is offline. Test reconnection before expiry and expiry before reconnection. Check that the affected profile locks at the first event and cannot reopen with local authentication. Confirm that pending operations retain their original IDs and operator, and that unaffected profiles still work. |
| F07 shared push (D-F1) | Save a product edit, a split sale and a repayment both online and offline in separate runs. Verify each uses the persistent outbox and POST /sync/push. Check the split sale arrives as a complete operation. Interrupt acknowledgment and retry. Confirm one set of linked effects on both devices and no independent writes for sale components. Exercise the restricted §6.4 route separately. |
| F07 duplicate protection (D-F2) | Accept ৳500 and retry unchanged after a lost acknowledgment. Submit ৳700 under the same ID twice and verify one conflict, both versions, ৳500 accepted and no duplicate effects. Repeat with changed sale lines at the same total, simultaneous submissions, restart, restricted submission and a retry after review. Verify owner-only resolution, audit history, local reconciliation, independent sync and a separate ID for any correction. Verify two genuine equal payments with distinct IDs can both post. |
| F07 temporary failures (D-F3) | Queue 50 sales, interrupt sync four times and restart. Verify the fifth consecutive failed attempt triggers one notice. Check continued retries with increasing, capped delays and no repeat notice on attempt six. Test repeated Retry now taps during a scheduled retry, lost acknowledgment, offline waiting, sign-in required and permanent rejection. Verify 50 sales post once, success clears the warning and a new failure sequence starts at one. Test dependent and independent work, late commits and interrupted pages. |
| F07 concurrent edits (D-F4) | Run the ৳100 price example in §6.3 in both sync orders. Verify the name updates immediately and only the disputed price needs owner review. Test each owner choice, equal edits, independent fields, invalid combinations, a newer revision during review, a pull before push, restart and repeated sync. Check permissions and history. Repeat for customers and shop settings. All authorized devices must converge without losing pending edits. |
| F07 financial conflicts (D-F5) | Submit distinct operations in both sync orders and simultaneously. Reverse the same unpaid sale twice and verify one effective reversal, two traceable submissions and no unnecessary review. Test differing settlements, possible duplicate refunds, repayment versus reversal, two ৳500 repayments against ৳500 and two returns of two units against three sold. Require owner review for each conflict. Also test two valid ৳500 payments against ৳1,000. Check permissions, restart, lost acknowledgments and repeated resolution. Reconcile cash, stock, costs, losses, baki and advances once across devices. |
| F07 missed deletions (D-F6) | With two devices, acknowledge a deletion on one. Verify the marker remains through day 89 while the other is offline. Test early retirement after both commit and acknowledge. Separately expire the marker at day 90. Reconnect with an old cursor, an unsent sale and a stale product edit. Require full resync before ordinary push. Interrupt the snapshot, retry and verify no resurrection, duplicate sale or loss of pending work or financial history. Test a lost acknowledgment, shared phone, revocation and reauthorization. |
| F07 and F12 owner review | Run the §6.4 example after suspension and each revocation scope. Check the 15 selected sales total ৳1,500. Verify the final 17 approved, one rejected and two pending. Check permissions, original operators, recorded times, device, details, totals, decision history and mandatory rejection reason. Verify unrelated work syncs normally. |
| F07 review reconciliation | Retry after a lost acknowledgment, duplicate queue submission and interrupted batch approval. Include a split sale and a repayment dependent on an unresolved credit. Reconcile the sale, cash, stock, costs and baki across authorized replicas after decisions. Verify no duplicate effects, silent loss, automatic approval, restored access or partial transaction. |
| F12 independent shops (D-G1) | Create a grocery shop and a clothing shop with one owner ID. Retry registration and verify two shops, exactly one owner each. Reject a second owner for either shop. Confirm both sign-in identifiers reach the same shops. Test offline switching before and after enrollment, expired access, employees, identical names, pending sales and sync during switching. Check inventory, cash, baki, reports, exports and Ask stay separate. Reject cross-shop references and restores. Reset the owner password and verify both shops remain linked and all prior sessions end. |
| F12 owner sign-in | Register with a mobile number and no email. Verify that email alone cannot register an owner. After mobile verification, sign in on the enrolled device with the mobile number and password. Add an email and verify that it cannot identify the owner for sign-in until verified. Confirm mobile sign-in still works. After email verification, authenticate with each identifier and check the same owner ID, shop, permissions, enrollment and history. Repeat after restart. |
| F12 account SMS | Use a test delivery service to exercise owner mobile verification, optional employee number verification and owner enrollment on a new device. Check that a failed delivery leaves verification incomplete. Verify that employee sign-in without a personal number and authorized offline work still function. |
| F12 SMS exclusions | Record a sale and repayment, generate receipts and mark a debt overdue using a customer with a phone number. Verify no SMS is sent for those events. Check that entering a customer number alone cannot trigger an account code and that the app offers no promotional or transaction-by-SMS workflow. |
| F12 owner authentication | Test each verified identifier with the correct and incorrect password. On an enrolled device confirm ordinary online sign-in requires the correct password and no OTP. On a new or replacement device, verify that the password alone cannot complete enrollment. Test missing, incorrect and previously used codes, interrupted verification and a successful retry. Confirm a single enrollment, unchanged shop history and subsequent authorized offline access. |
| F12 owner OTP delivery | Use test SMS and email services. With no email or an unverified email, verify only SMS is available. With both contacts verified, test both sign-in identifiers against both delivery choices. Confirm that no message is sent before a request, the selected channel alone receives the code and an email request needs no prior SMS attempt. Reject unverified or unrelated destinations. Repeat for a replacement phone. |
| F12 owner password recovery | With no verified email, confirm SMS alone is available. With both contacts verified, test each choice separately while the other contact is unavailable. Verify only the chosen contact receives a code. After each reset, check that the old password fails and the new one works through each verified identifier. Verify the same owner, shop, permissions and transaction history. |
| F12 recovery through a verified contact (§4.1.8) | Reject unverified destinations, incorrect or reused codes and enrollment codes presented for password reset. Verify failed resets leave the current password unchanged. Complete a reset on a replacement phone and check that a separate enrollment OTP is still required. |
| F12 emergency recovery | Test saving and printing emergency codes during setup with synthetic accounts. Simulate lost access to all verified contacts. Use an emergency code, verify a replacement number and reset the password. Verify that only the replacement number works as the primary number, the account and shop history are intact, and a new phone still requires enrollment. |
| F12 emergency recovery failures | Reject invalid, wrong-account and used codes. Interrupt recovery before number verification and check that the old account details remain unchanged. Test concurrent attempts and a retry after lost confirmation. Verify only one recovery completes per code and that employees cannot view the codes. Check logs and business exports for unintended disclosure. |
| F12 employee recovery | Test a reset by SMS to the employee’s verified mobile number without owner approval. Reject an unverified number or a code for another account. Test owner-assisted recovery on a shared phone with no linked number and again with an inaccessible number. Confirm that neither assisted case requires SMS. |
| F12 employee recovery boundaries | Reject reset approval from a manager or another shop’s owner. Check that pending and denied requests leave the password unchanged. After each successful reset, verify the old password fails and the new one works with each available identifier. Verify unchanged permissions, employee ID and attributed transactions. A new device must still require approval. |
| F12 online session renewal | Simulate daily use and automatic renewal. Check immediately before, at and after 90 days from password sign-in. Reject use and renewal at the deadline, including after restart or PIN unlock. Check failed and successful password sign-in, independent sessions, pending records and original operation IDs. Cross the deadline offline with time left under §4.4, then test reconnecting before and after offline expiry. Verify earlier reset or revocation still takes precedence. |
| F06 and F12 voluntary sign-out | Test an empty queue and full sync. With 15 pending sales, repeat offline, after partial sync and after a lost acknowledgment. Verify a warning and explicit choice whenever work remains. Cancel and verify continued access. Confirm sign-out and restart. Verify another operator cannot submit those sales. Sign back in as the original operator, retry and verify exactly 15 sales with original IDs and no duplicate stock or ledger effects. Check that forced sign-out cannot be canceled. |
| F12 sign-out after password recovery | Exercise each owner and employee password recovery path with sessions on several devices. Verify canceled and failed resets leave sessions unchanged. After success, reject old sessions and renewal attempts, including on the recovery device. Require the new password. Verify other accounts on the same phone retain access. |
| F06–F07 offline reset recovery | Confirm a sale offline and reset that operator's password elsewhere. Test reconnection before offline expiry and expiry before reconnection. Verify the affected profile locks at the first applicable event and remains locked after restart. Preserve the sale and its outbox record. Sign in with the new password, retry sync and verify a single sale with the original operator, amounts and stock effects. Verify another profile's pending work remains independent. |
| F12 employee sign-in | Create an employee without a personal mobile number or email. Sign in using Shop ID, username and individual password on a shared shop phone. Obtain owner approval online and switch to the profile offline. Reject a duplicate username within the shop. Use the same username in another shop and verify separate access, histories and permissions. |
| F12 employee device approval | Test two employees on one enrolled phone and one employee on two phones. With both identifier routes, reject incorrect passwords and block business access while approval is pending or denied. Reject approval by a manager or another shop's owner. Approve one employee on one phone and verify the other employee and second phone still require approval. Restart, repeat online sign-in without another approval and verify authorized offline switching. |
| F12 in-person and remote approval | Test approval and denial through each path. Verify that both require owner authentication and online confirmation. On a single shared phone, confirm the employee cannot return to the owner's private views after handoff. With two phones, disconnect the requesting phone during remote approval and verify that access waits for server confirmation. |
| F12 approval retries | Interrupt the connection before and after the server records a decision. Retry and check the same request from both devices. Verify a single outcome, no duplicate enrollment, no change from a stale second response and no new privileges for another profile. |
| F12 optional mobile number | Verify that an unverified employee number cannot be used for sign-in. After verification, use both sign-in routes and check the same employee ID, permissions, shop and operator history after restart. Confirm that a mobile number alone never grants access to another profile. |
| F12 shared-phone access | On one enrolled phone authorize a manager and a collector online. Disconnect. Refuse an unapproved profile. Open a restricted report as the manager, begin switching and test failed and canceled authentication. Sign in locally as the collector. Verify the manager’s report, cached results and actions remain inaccessible, including through Back and after restart. |
| F06–F07 shared-phone sync | Run the cashier-to-collector example in §3.1 offline. Restart with both operations pending. Reconnect with the collector active and repeat sync. Verify exactly one sale and one repayment under their original operators on the phone, server and second device. Check separate personal histories. Verify an authorized manager’s later reversal preserves both the original and reversing operators. |
| F12 additional and replacement devices | Try to open the shop offline on an unenrolled phone, including after restoring a backup. Verify no access to business data. Enroll online, retrieve the authorized shop and verify balances, shop isolation and offline reopening. |
| F06–F07 and F14 workload coverage (D-K2) | Verify all four §16.2 starting histories against the generator manifest. Run each with 100, 1,000 and 5,000 pending events. Check all 12 baseline combinations, including 10,000 products, 100,000 prior sales and 5,000 events. Record queue sizes, operation counts, faults, timings and unresolved cases separately. |
| F06–F07 fault recovery (D-K2) | Exercise each §16.1 failure scenario in P10 and P15. Reconcile complete business groups with the independent ledger. Require zero lost confirmed transactions and zero duplicate financial or inventory effects. Verify that access expiry blocks new unauthorized work while preserving earlier pending operations. |
| F08 spelling and identity (D-H5) | Test রহিম, Rahim and Rohim pointing to one ID, then add competing names and identical nicknames. Verify a clear query resolves once and an ambiguous one reveals no balance before selection. Test a typo, a weak single suggestion, an unknown name, overlapping aliases, two Coke sizes and an explicit size. Repeat offline and across shops with restricted permissions. Confirm no automatic customer selection for transactions, no write on clarification or cancellation and no changes to stored aliases. |
| F08 reply preferences (D-H4) | Exercise all three reply modes with both digit scripts for Bangla, Banglish and mixed input. Verify the same ৳500 result in each combination. Check decimal amounts, quantities, dates, clarification and unsupported inputs. Preserve digits in product names and references. Switch app language and operator profiles, restart offline and verify independent preferences and unchanged ledger and outbox counts. |
| F08 transaction requests (D-H2) | Test all three §7.1 requests offline across the three language groups and both digit scripts. Check a balance question versus a credit request, two Coke sizes, same-name customers, missing information, unsupported actions, denied permission and a profile switch. Opening, editing and canceling each form must leave ledger, stock and outbox counts unchanged. Confirm a corrected quantity or amount and verify only the reviewed values post once across restart and sync. Test warnings, excess repayment confirmation and repeated taps. |
| F08 | Verify bilingual keys, language switching and mixed fonts. Test offline typed queries in all three language groups without microphone permission. Run the independent RQ3 text benchmark. |
| F08 and F14 comparative evaluation (D-H6) | Use development fixtures to verify that each comparison disables only the intended capability. Check identical inputs, wrong customer and product IDs, expected clarifications, unsupported inputs, language quotas and separate scoring of unusual inputs. Verify the frozen evaluation script captures per-configuration counts, accuracy, latency and memory before releasing the independent set. |
| F10 supplier lead time (D-E6.1) | Set the shop default to 3 days, milk to 1 and biscuits to 7. Rice inherits 3. Change the default to 4 and verify only rice changes. Clear the milk override and verify it inherits 4. Check days and source in alerts and reorder explanations offline and after sync. With no default, verify the biscuit override still works and rice uses manual alerts only. |
| F10 ordering interval (D-E6.2) | With 2 days for delivery, a 7-day shop interval and 5 units of daily demand, verify 45 units of demand for reordering and 10 for the forecast alert. A 1-day product interval changes reorder demand to 15 and leaves the alert unchanged. Change the shop interval to 4 days, verify the override still applies, then clear it and expect 30 units. Verify missing intervals, independent lead time overrides, displayed sources and consistent offline and synced results. |
| F10 safety percentage settings (D-G4) | With forecast demand of 100 units per product, set the shop default to 20%, milk to 5% and biscuits to 35%. Verify extra quantities of 5 for milk, 20 for rice with no override and 35 for biscuits. Change the default to 10% and check only rice changes. Set milk to 0% and verify zero extra units. Clear its override and expect 10. Test a missing shop default with and without a product override. Check the rate and source offline, in GET_REORDER and after sync. Verify a second shop under the same owner is unaffected. |
| F10 safety margin (D-E6.3) | Check the 100-unit and 14-unit examples in §8.3 offline and after sync. At 20%, doubling demand doubles the margin. Changing stock alone leaves the margin unchanged. Test 0%, missing and negative rates, zero demand, surplus stock and fractional units. Check that changing the percentage affects neither low-stock condition and that GET_REORDER explains any rounding separately. |
| F10 order sizes (D-E6.4) | Verify the 13-bottle cases in §8.3 offline and after sync, including GET_REORDER. Check an exact multiple of 24, zero shortfall with a minimum, a minimum without packs, and a 0.425 kg shortfall with 0.25 kg packs (2 packs, 0.5 kg). Test missing or invalid conversions. Confirm each explanation adds up and changing purchase rules leaves stock, alerts and sales unchanged. |
| F09 production selection (D-I6) | Reproduce the 1.60 tie in §8.4.1. With equal unmet demand, vary peak memory and then median execution time. Check stable ordering on a complete tie. Verify that a failed candidate cannot win, missing evidence cannot improve a score and changing only final-test data cannot change the selected method. Confirm 35%, 25%, 20% and 20% sum to 100%. |
| F09–F10 simulated deliveries (D-I5) | Begin with 5 units, no planned receipts and demand of 5 followed by 3. Expect two zero-stock closes, one day of unmet demand and 3 units unmet. Repeat with 4 units arriving before day 2 demand. Expect 1 unit left and no unmet demand. Delay the receipt to day 3 and check it arrives once. Run the §8.3 minimum and pack examples across all methods using the same input shortfall. |
| F09–F10 excess inventory (D-I5) | For 30 bottles left and 20 needed over the next full period at 20% safety, expect 6 excess. With 24 left, expect zero. Together the two observations give 50% excess frequency and 3 excess bottles on average. Exclude incomplete periods. Change future demand and verify earlier orders remain identical while the later score can change. Check that development never consumes reserved days. |
| F09 evaluation schedules (D-I4) | Reproduce the §16.4 schedules for 56 complete days. Check a 55-day series is flagged as insufficient for the full forecasting evaluation. For 57 days, keep day 29 out of weekly development targets and begin both tests on day 30. Change day 31 and verify the previously issued seven-day block remains unchanged. |
| F09 errors and weighting (D-I4) | With training values 2, 4, 2 and MAE 3, expect scale 2 and MASE 1.5. Check constant history and missing adjacent pairs. Daily errors of +2 and −2 with five exact forecasts give weekly total error 0 and daily MAE 4/7. Two product scores of 1 and 3 with comparable volumes of 90 and 10 give an equal-weight score of 2 and a volume-weighted score of 1.2. Check zero volume, mixed units, missing targets and unequal method coverage. |
| F09 eight methods (D-I3) | Check each §8.2 configuration on constant, weekly, irregular, all-zero, incomplete and short series. With usable sales [0, 4, 0, 0], verify Croston 2, SBA 1.9 at α = 0.1 and TSB 1.805 at β = 0.05. Check that a missing day causes no probability decay. Verify Markov row sums, no transitions across gaps and conversion back to units. |
| F09 tuning isolation (D-I3) | Verify eight methods and 16 configurations in the §8.2 grid. In a synthetic fixture, change only the reserved final 28 days. Development fits, thresholds, scores and settings must remain identical. Record unavailable predictions. Verify one production default and no operator algorithm selector. |
| F09 daily observations (D-I2) | Start with 13 observed days and 3 selling days. In separate runs add an in-stock day with zero sales, a missing day, a stockout with zero sales and a day with 4 units sold before selling out. Expect 14, 13, 13 and 14 observed days respectively. Flag the day with 4 units sold as potentially limited by stock. Check weekday alignment, uncounted opening stock and withdrawal of suggestions for discontinued products. |
| F09 corrections and sync (D-I2) | Reproduce the Monday sale and Thursday return in §8.1, then test a reversal instead. Expect Monday demand of 10 and 0 respectively. Deliver a correction before its sale and replay both twice. Verify one corrected result, no negative demand, correct availability and updated advice. Check that a historical forecast made before the correction still uses only the earlier information. |
| F09 eligibility (D-I1) | With a method requiring no additional history, withhold advice at 13 observed days with 3 selling days and at 14 with sales on only 2 days, even after multiple sales that same day. Allow it at 14 with 3 distinct selling days. Repeat with a method needing more history, an unfinished day and another shop. Check explanations, counted stock and manual alerts offline and after sync. |
| F09–F10 stockout outlook (D-I1) | With history through yesterday, test projected stockouts today, on day 30 and on day 31. Only the first two fall within the outlook. At 5 units per day, a 32-day lead time and 7-day ordering interval require 160 units for the forecast alert comparison and 195 units of reorder demand before the safety margin. Verify Home, Stock and Ask Hisab agree. |
| F09–F10 | Forecast fixtures (zero/constant/intermittent/short history), chronological validation, reorder arithmetic, insufficient-data response |
| F11 basket eligibility (D-J1) | Reproduce the §9 bread and butter counts with cash, digital, credit and split payments. Repeat lines and sync deliveries. A sale with 30 distinct items yields 435 pairs, even with an extra duplicate line. Adding a 31st distinct item excludes the entire sale, including its contribution to N and individual product counts. Verify that ledger, stock and forecast history still include the completed sale. |
| F11 history and corrections (D-J1) | At a custom shop cutoff include prior completed sales today and 89 shop days ago, excluding 90 days ago. Advance one shop day offline and verify expiry. Check another shop, an open cart, a draft, repayment, genuine return, reversal arriving before or after its sale, corrected replacement and late sync outside the window. Compare every count with a fresh recount. |
| F11 minimum evidence (D-J2) | In the order N, n(A), n(B), n(A,B), accept (20, 5, 5, 3) and (30, 15, 5, 3). The second meets 20% confidence and 1.2 lift exactly. Reduce each of the first fixture’s shop, cart or joint counts by one in separate runs and reject each. Reject (30, 16, 4, 3) for confidence and (999, 100, 250, 30) for lift even if displayed as 1.20. |
| F11 direction and isolation (D-J2) | Reproduce both §9 bread and butter outcomes. With (100, 5, 20, 3), A → B qualifies and B → A fails. Reject empty history and missing counts. Two cart products each sharing only two baskets with a candidate must not jointly qualify it. Verify the same results offline and after a recount. |
| F11 recency (D-J3) | Reproduce the §9 bread example. Frequency and ordinary confidence tie before tie-breaks. Recency ranks butter above jam. Swap purchase dates and verify only the recency ordering reverses. Check weights at 0, 30 and 60 shop days, inclusion at 89, expiry at 90 and rejection of recent pairs failing D-J2. |
| F11 whole cart (D-J3) | With qualifying weighted confidences of 0.40 from bread and 0.35 from eggs, milk scores 0.75 and outranks butter at 0.60 from bread alone. Remove eggs to reverse the order. Repeat bread lines and change quantities without increasing its contribution. Check all three tie-breaks, cart order, stale results, sync, search filters and exclusion of existing cart items. |
| F11 checkout availability (D-J4) | With bread in the cart, rank butter, milk, jam, cheese and tea in that order. With butter at zero, show milk, jam and cheese. Dismiss milk and expect jam, cheese and tea. Repeat with butter uncounted, negative, inactive or already in the cart. Check fewer than three eligible candidates. Verify names, prices, units and separate accessible controls in both languages. |
| F11 suggestion actions (D-J4) | Restore the interrupted sale as the original operator and verify that milk remains dismissed after edits, sync and restart. Verify it can return on the next sale after either save or discard. Change stock or price before tapping and verify refresh without stale addition. Tap a valid suggestion twice rapidly and verify one addition and no automatic submission. |
| F11 sparse evidence (D-J4) | At 19 eligible shop baskets, check one quiet explanation. At 20, a new product alone shows no message or suggestions. Add another item with a qualifying match and verify it can still produce a suggestion. Finish checkout offline with a slow, failed or empty lookup. |
| F11 hidden baskets (D-J5) | Reserve the latest 5 of 25 eligible baskets. Verify identical reveals for all three rankings, including a repeat run with missing item order. With bread visible and butter and milk hidden, return butter and tea. At K = 1 expect precision 1 and recall 0.5. At K = 3 and 5 expect both 0.5. Add a second testable basket with no predictions. At K = 3 expect mean precision and recall 0.25, hit rate 0.5 and coverage 0.5. Count a single-product basket separately. Check that checkout still shows at most three. |
| F11 acceptance calculation (D-J5, D-L1) | Use a synthetic fixture only. In one sale show butter twice and tea once, then dismiss tea. Resume that sale, show butter again and add it through its suggestion. Expect one acceptance in two displays after deduplication. Show butter in another sale and add it manually. Expect one acceptance in three displays overall. With zero displays report unavailable. |
| F11 | Known-pair/never-pair/new-product fixtures, cart update and dismiss, RQ5 evaluation |
| F12 template selection | In both languages, verify exactly the six templates in §4.2. Check that Custom starts with every permission off, including after selecting another template first. Enable one permission and verify that a new Custom setup still starts empty. Compare all five named templates with their approved defaults. |
| F12 permission templates | Start two employees from the same template. Change one permission for the first employee and verify the second form still shows the original selection. Confirm both and check each person's access after restart and sync. Revise the template in a test fixture and verify both saved selections remain unchanged. Cancel a third setup and verify it grants no access. Repeat the setup flow in Bangla and English. |
| F12 individual permissions | In one shop give two employees different access to an action. Check each employee and the owner offline and online. A denied action must leave business records and the outbox unchanged. Change one employee's access, refresh permissions and verify everyone else retains their access. |
| F12 action controls | Verify all §4.2 combinations online and offline. In both UI languages expand and collapse categories without changing the selections. Allow a repayment and deny its reversal. Verify the payment remains recorded exactly once and no reversal is queued. |
| F12 visibility and export | Permit stock quantities and withhold inventory value. Check stock screens, summaries and Ask Hisab. Permit report viewing alone and verify export is blocked. Then allow export, compare the PDF with the authorized view and verify that neither includes restricted amounts. |
| F12 Cashier workflow | Start with the unchanged Cashier template. Offline, look up products, selling prices and stock, add a customer, and record cash, digital, fully paid split, full-credit and partial-baki sales. Collect a repayment. Generate and share sale and repayment receipts. Verify the cashier’s own history, customer balance and automatic stock movements after sync. |
| F12 Cashier restrictions | Have a second employee add credit for the same customer. After sync, verify the cashier sees the updated balance and only their own transaction history. Test that reversals, price edits, manual stock changes, costs, profit, business reports, employee administration and shop settings remain unavailable. Verify denials offline and on the server. |
| F12 Inventory Assistant workflow | Use the standard template offline. Find a product, check its selling price, stock, movement history and low-stock alert. Receive a dated batch with its purchase cost. View and resolve the expiry alert. After restart and repeated sync, verify one receipt of stock, correct valuation for the owner and no quantity change from alert resolution. |
| F12 Inventory Assistant restrictions | Use two deliveries at different costs. Verify the second form reveals no prior cost and the assistant can see both movements without their costs after confirmation. Check that profit and valuation stay hidden. Deny product creation and edits, price changes, loss or damage entries, stock corrections, sales, baki, employee administration and shop settings. Check both local and server enforcement. |
| F12 Collector workflow | Use the standard Baki and Payment Collector template offline. Find customers with and without a phone number. Check names, balances, due dates, overdue lists and repayment insights. Receive cash and digital repayments and generate and share the receipts. After restart and repeated sync, verify both payments appear once and only the cash repayment increases physical cash. |
| F12 Collector boundaries | Have a second employee receive a payment from the same customer. Verify the payment appears in that customer's complete baki history and stays out of the first collector's own history. Verify customer creation and edits, new credit, due-date changes, opening balances, reversals, sales, stock edits, profit, business reports, employee administration and shop settings remain unavailable. Check both local and server enforcement. |
| F12 Accountant workflow | Use the Standard Accountant template in §3.2. Have other authorized staff enter the sales and repayment. Enter opening cash, manage categories and record the manual income and expense offline. Verify ৳630 closing cash. Reverse the ৳40 expense to reach ৳670, then reverse the ৳20 manual income to reach ৳650. Verify the same results after restart and repeated sync. |
| F12 Accountant reports | Verify sales, payments, customer baki, repayments, purchase costs, inventory valuation, cashbook, expenses, profit and margins against the underlying records. Open all business reports. Generate, save and share financial PDFs in both languages. Check that the reports match the authorized view. |
| F12 Accountant restrictions | Deny customer opening balances, new credit, repayments, sales and their reversals, including attempts to reverse automatic cash movements through the cashbook. Deny inventory and selling price edits, employee administration and shop settings. Verify local and server enforcement with unchanged balances and no new ledger effects. |
| F12 Manager workflow | Apply the unchanged Standard Manager template. Record paid, full-credit and split sales, issue receipts, manage customers and credit, and collect repayments. Check histories across employees. Exercise restocking, purchase cost lookup, price changes, expiry reminders, stock corrections, loss, damage, cashbook income and expenses. Verify authorized sale, credit and repayment reversals reconcile once after retry and sync. |
| F12 Manager reports | Open each operational report offline and online. Verify sales, quantities, outstanding baki and payments against the owner’s view. Check that profit, margins and inventory valuation stay hidden in summaries and details. Allow issuing a customer receipt while denying business report export, saving and sharing. |
| F12 Manager restrictions | Attempt to set opening debt during customer creation and on an existing customer. Verify both are denied while ordinary credit remains available. Deny employee permission changes, account security administration, backup management and ownership transfer. Verify local and server enforcement where applicable. |
| F12 checkout privacy | Allow checkout while restricting costs and profit. Verify the sale, stock, cost and applicable payment effects reconcile after sync. Check that the employee cannot obtain the restricted figures from the cart, history, reports, exports or other app views. Verify the owner can still reconcile profit. |
| F12 backup schedule and exports (D-F7) | Verify daily isolated shop snapshots with phones offline, a transaction in progress and a failed run. Check the latest successful time and sync cutoff. Retain an automatic copy until 30 days elapse, then expire it without affecting live data, deletion markers or an exported copy. Test owner-selected destinations, canceled and interrupted exports, employee denial and unsent sales remaining queued. Run the recovery checks below for both managed and exported copies, including an export after its managed copy expires. |
| F12 coordinated restore (D-F8) | Recover 50 deleted products and verify 100 later sales, stock movements and balances remain intact. Repeat with an already active record. Separately test full restore, cancellation, failed safety backup and a concurrent write. Verify confirmation and safety backup precede the switch. Reconnect a stale phone with a sale removed by restore, a lost acknowledgment and a genuinely unsent sale. Interrupt the refresh and retry. Verify no removed sale reappears, unsent work survives, revoked access stays blocked and authorized devices converge after reconciliation. |
| F12 encrypted backup recovery | With the original phone unavailable, enroll a replacement and restore the same test backup in two independent runs. Test server-managed recovery without the owner-held key and owner-held recovery without server-managed key recovery. Verify totals and the replacement device’s own database encryption. Reject an unenrolled phone, an employee, another shop’s owner, a wrong key, an emergency account code used as a key and a damaged backup. Keep existing records intact on failure. |
| F06, F07 and F12 database upgrades (D-G6) | Test both generated and manual Room migrations and versioned SQL scripts for PostgreSQL. Compare a fresh install with upgrades from each supported schema. Include a populated fixture with 50,000 synthetic sales, split payments, stock movements, baki and unsynced work from independent shops. Check record identities, relationships, balances, permissions, indexes and constraints. Interrupt a migration, restart and repeat. Confirm encryption remains intact and all pending operations synchronize once. A missing migration must preserve the existing database. |
| F12 local database encryption | On personal and shared test devices, save identifiable synthetic records and an unsynced transaction. Check the database, journal and write-ahead log for plaintext copies. Verify a copy cannot be opened with another device’s key. On the original device, test offline restart, PIN change, profile switching, authorized background sync and schema migration. Verify permissions, operation IDs and pending work are preserved. |
| F12 | MASVS-mapped mobile review, backend isolation tests, token/replay/injection checks, backup/restore and migration tests |
| F13 | Dashboard totals and quick actions in both languages, local updates, usability tasks |
| F08, F12 and F13 interface (D-H1) | Walk through first launch, interrupted enrollment, Home, checkout and Baki on a small phone in Bangla and English. Check the shared theme, one-handed actions, contrast, focus order, screen-reader labels and enlarged text. Verify prices, balances and confirmation controls stay visible with long mixed-script names. Distinguish pending, saved and failed states without relying on color or shadow. |
| F13 low stock (D-E5) | Compare Home, Stock and GET_LOW_STOCK offline and after sync. With minimum 5 and expected demand 15, test stock 16, 15, 10 and 5. Expect no alert, no alert, forecast only and one alert with both reasons. With no history or missing lead time, verify the manual alert at 5. Test forecast only with no threshold, neither check available, mixed units, uncounted stock, confirmed zero and negative balances. |
| F06, F08 and F14 Android compatibility (D-K1) | Verify minSdk 26 in the release artifact. Run the §16.2 API 26 launch, language, offline sale, restart and sync sequence. Confirm one sale and one set of ledger and stock effects. Keep the compatibility result separate from physical performance measurements. |
| Research demo (D-M4) | Check zero billing exposure, cold starts, interrupted enrollment, retry without duplicate writes, quota suspension and local reproduction with the hosted API unavailable. Verify fictional account isolation, no simulation in release authentication, missed backup alerts while the API sleeps and both restore paths. Record any untested live behavior. |
| F12 and F14 hosting (D-M3) | Verify environment separation, HTTPS, protected configuration and a clean self-hosted setup using the public instructions. Check that test failures cannot modify release data. Verify a managed database restore in isolation and run the separate D-F7–8 shop recovery checks. |
| F14 academic deliverables (D-M5) | Trace claims in the CSE 3200 report and SoftwareX manuscript to the tested version and evidence. Check course requirements separately from journal requirements. Flag unconfirmed credits, dates and results. Verify that student rolls and private records stay out of public artifacts. Check the version DOI and D-M4 fee confirmation before journal submission. |
| F14 distribution and support (D-M3) | Verify the signed APK, application ID, release version, signing certificate and SHA-256 checksum. Check clean installation and the supported upgrade path. Verify the downloaded GitHub Releases artifact matches the tested build. Check general and private support instructions without publishing sensitive information. |
| F14 licensing (D-M2) | Check the release includes the existing MIT notice for software and the CC BY 4.0 attribution and license link for each eligible original dataset. Verify with a mock package that unconfirmed contributions and private records are excluded, third-party notices remain intact and restricted data are replaced by permitted references and preparation scripts. |
| F08 and F14 app identity (D-M1) | Inspect the release artifact for `io.github.mayerdoacoder.hisab`. Test the English and Bangla launcher labels and in-app branding against §4. Switch languages, reopen the app and confirm the same installation, active shop and records. Verify that receipts still identify the shop. |
| F14 benchmark hardware (D-K1) | Check physical benchmark records against §4 and §16.2. If the preferred phone is unavailable, verify the fallback order and record the reason. Check that all three phone roles have actual measurements or explicit gaps. Match each result to its device, build and workload. |
| F14 timing protocol (D-K3) | Exclude 5 warmups. With 28 measured saves at 200 ms, one at 250 ms and one at 300 ms, expect median 200 ms and P95 250 ms. Change the 250 ms sample to 251 ms and verify failure. Remove a trial and verify no pass is reported. Check cold and warm launch states and visible completion for interactive tasks. |
| F14 performance reporting (D-K3) | Verify every §16.2 limit on the selected low-end phone for each of the three standard workloads. Check product and customer search independently. Report the extreme workload, comparison phones and resource use separately. Retain failures, raw timings and comparable before and after runs. |
| F14 installed comparison (D-K4) | Check the §12.4 task list for HISAB and all five comparison apps. Verify app version, plan, date, device, common fictional inputs and recorded differences. Check task outcomes, time, interactions, startup, size, RAM and recovery evidence. Label inaccessible checks with reasons and keep published claims separate. |
| F08 and F14 independent language benchmark (D-L3) | Rehearse with dummy records. Check three writer codes, all three language types per writer, 100 or more per type, 300 or more in total and 20 or more per intent. Remove a duplicate that drops a quota, then check replacement and recount. Verify independent second labels for 60 of 300 or 61 of 301, agreement before adjudication and the decision log. Check digest-only handoff and rejection of a modified file before scoring. |
| F14 retention and selective release (D-L5) | Rehearse with dummy records and a simulated v1.0.0 date. Verify the 12-month deadline, earlier withdrawal, documented institutional exceptions and deletion across private copies. Check that business data are unaffected. Inspect the staged archive for unapproved questions, individual usability records, consent documents, identity links and restricted inputs. Verify the public subset has its own digest and that scripts, seeds, licenses, source references and substitutes reproduce the claimed scope. |
| F14 consent and publication (D-L4) | Rehearse with fictional contributors. Verify both language versions, voluntary participation and private consent storage. Test a missing response, refusal to publish, explicit permission and a change in proposed terms. Confirm that private use follows consent and that the public package contains no private lookup, consent form, personal details or unapproved contributions. |
| F14 withdrawal (D-L4) | Simulate withdrawal before freeze, after freeze and after scoring but before publication. Verify removal from pending outputs and retirement of affected versions. Check replacement quotas, new digests, corrected results and release checks. Verify no tuning on disclosed examples or claim of independent evaluation without supporting evidence. |
| F14 usability study (D-L2) | Rehearse both language versions on fictional records. Verify consent and participant coding procedures, task outcomes, timing, taps, errors, assistance, questionnaire responses and qualitative notes. For 3 unaided completions, 1 assisted completion, 1 incomplete attempt and 1 skipped task, report 3/5 unaided and 4/5 overall with one skip. Keep missing ratings separate. Check that no participant names or real business records enter the report. |
| F14 sales datasets (D-L1) | Recreate synthetic inputs from saved generator settings and compare hashes and expected counts. Check public dataset versions, licenses, fields, cancellation handling, invoice grouping and exclusions. Confirm no pilot shop exports are required. Verify separate reports per source, protected chronological splits, unavailable measures and no inference of live acceptance. |
| F14 | Clean builds, frozen datasets, scripts, release archive and reproducibility checks |
| F15 shop profile (D-G8) | Edit all seven fields in one of two shops under one owner. Test cancellation, separate visibility switches, blank fields, mixed scripts, logo replacement and offline previews. Check both receipt types and languages. Change the phone and hide it. Verify a reprint exposes neither number and retains the original transaction details. Test repeated sync, concurrent edits, backup recovery and independent shop settings. Verify sign-in, recovery contacts, ownership and permissions remain unchanged. |
| F15 | Generate and save each receipt type offline in both languages. Verify mixed-script names, totals, original prices and Android sharing. In §3.2 the sale receipt shows ৳130 on credit and the payment receipt shows ৳50 received. Test cancellation, failed saves, re-export and reversal labels. Verify unchanged ledger and outbox counts after export. |
| F08, F13 and F16 reporting weeks (D-H3) | With Saturday at 04:00 as the boundary, check “last week” at 03:59 and 04:00 on 19 December 2026. Expect 5–11 and 12–18 December respectively. A sale at 04:00 enters the new week once. A second shop starting Monday reports 7–13 December as last week at the same instant. Check all seven start days, midnight and custom cutoffs, month and year transitions, offline restart, settings sync, both languages, reversals and agreement across Ask, Home, reports and PDFs. Verify rolling trends and repayment deadlines remain unchanged. |
| F16 correction dates | Record a mistaken ৳1,000 sale on 10 December and reverse it on 15 December. Verify both events, operators and timestamps in history. After correction, check 10 December alone, 15 December alone and both together. The sale contributes zero net revenue and cost to each report. Compare Home, Ask Hisab, PDF and on-screen totals after offline correction, restart and repeated sync. Confirm an actual later refund stays on its payment date. |
| F16 | Use only the stock and baki table in §3.2. Put the ৳130 credit sale on day one and the ৳50 repayment and three-bottle restock on day two. Day two alone must show ৳0 sales, ৳50 received, ৳80 outstanding and 11 cola bottles at close. Both days together must show ৳130 sales and the same closing balances. Test all four period selectors, offline export in both languages, screen/PDF agreement, saving, sharing and cancellation. |
| F17 daily opening | Close Monday at ৳5,000. On Tuesday verify the suggestion matches that shop’s close. Cancel and check that no opening was recorded. In separate runs, confirm ৳5,000 or change it to ৳4,800, give a reason and confirm. Verify Tuesday starts with the confirmed amount once, Monday still closes at ৳5,000 and income totals exclude the opening. Check permissions, offline use, restart and repeated sync. |
| F17 opening discrepancies | With ৳5,000 suggested, test counts of ৳4,800, ৳5,000 and ৳5,200. Require a reason for −৳200 and +৳200 only. Check blank reasons and cancellation leave no partial record. Confirm offline with an authorized employee. Verify the saved reason, operator and original amounts after restart and sync retries. With no other activity, closing cash equals the count and sales, income and expenses remain unchanged. |
| F17 competing openings | For the same shop and day, record ৳5,000 and ৳4,800 on two offline phones. Include a reason for the ৳200 shortage. Add a ৳300 cash sale on one phone and a ৳100 cash expense on the other. Sync in both orders. Verify a visible conflict, provisional totals and rejection of employee selection even with cashbook permissions. In separate runs, have the owner choose each opening. Expect ৳5,200 or ৳5,000 respectively on both phones after restart and retry. Verify both submissions, the discrepancy, the decision and both movements remain traceable. |
| F17 | Run the §3.2 cashbook example offline. Verify ৳630 closing cash after restart, repeated sync and pull on a second device. Reverse the ৳40 expense once and verify ৳670. Separately reverse a mistaken cash repayment and verify both cash and baki. Check backup restoration and category totals. |
| F18 | Reproduce the §3.2 profit example offline and after sync. Reconcile product gross profits to the shop total when costs are complete. Test a missing cost, zero sales, a loss, a purchase price edit, an inventory payment, an expense reversal and a sale reversal. Check the screen and PDFs in both languages. |
| F03, F16 and F18 inventory losses | In a separate run of §3.2 before reversal, write off five expired packets costing ৳20 each from an additional costed batch. Verify stock falls by five, loss is ৳100, gross profit stays ৳80, estimated operating profit changes from ৳40 to −৳60 and cash stays ৳630. Verify reasons, missing costs, authorized visibility, bilingual PDFs, offline restart and repeated sync. Check that dismissing an expiry reminder creates no loss. |
| F18 stock shortfall | Reproduce the five-bottle example in §5.3.1. Verify ৳200 revenue, ৳90 verified cost and a separate ৳60 estimate. Show ৳50 provisional gross profit and incomplete confirmed profit on screen and in both PDF languages. Repeat with no prior average and verify no estimate. Reconcile at ৳64 for the two bottles, retry sync and check ৳46 confirmed gross profit once. Test both checkout and sync shortages, reversal, access restrictions and an unrelated price edit. |
| F18 late sync (D-F9) | Run the 9 AM restock example in §5.3.1 in both delivery orders. Verify final cost ৳110, gross profit ৳40 and inventory value ৳2,090. Only the late case needs the ৳10 adjustment. Check tied or contradictory times, owner confirmation of either sequence, missing costs and a late movement affecting an inventory loss. Repeat after restart and duplicate pulls. Reverse the sale before and after reconciliation and verify 20 units worth ৳2,200 with no residual sale cost. Verify adjustment history, reporting periods, permissions and device agreement. |
| F18 costing | Run §5.3.1 on Android and the backend. Check the ৳450 sale cost, ৳150 gross profit, subsequent ৳95 average and reversal at original cost. Test unequal quantities, fractional units, missing costs, full depletion, restocking from zero and out-of-order sync. Verify that all allocated costs plus remaining inventory value equal the cost of goods received in a purchase-and-sale sequence. |
| F19 | Record two dated batches of one product and one undated restock. Check reminders offline, across shop-local calendar midnight with a non-midnight business cutoff and after restart. Resolve one alert and sync twice. Verify both devices agree, the other batch remains independent, and stock and costs are unchanged by resolution. Test both languages. |
| F19 timing | A batch expiring 31 January 2027 has default reminders on 1, 24 and 30 January. A one-day product override gives only 30 January. Change the shop schedule to 14 and 2 days. The override stays in effect until cleared, then the dates become 17 and 29 January. Test late entry, restart, duplicate sync and manual resolution. |
| F20 overdue frequency | Verify the §5.5 example gives 4 of 10 (40%) before and after a late settlement. Include multiple installments on one debt, a payment on its due date and a partial payment leaving one poisha unpaid at the deadline. Verify each debt counts once. Exclude undated, reversed, future and due-today debts. Test no eligible debts, correction of an allocation, repeated sync, offline use and the shop-local day boundary. |
| F20 partial repayment history | Verify the two-debt example in §5.5 gives 8 days with ৳600 outstanding. In one run, reverse the ৳400 installment and verify 10 days with ৳1,000 outstanding. In a separate run, settle the remaining ৳600 on day 20 of the second debt and verify 12.5 days across three allocations. Repeated sync must preserve the same result. |
| F20 repayment time | Check the §5.5 example gives 17 days from two allocations. Split the second payment into two equal payments on day 20 and verify the average stays at 17 days. Test one payment allocated across debts of different ages, same-day settlement, an unapplied advance, a reversal, no eligible allocations and repeated offline sync. Check Android and server results agree. |
| F20 | In §3.2 Rahim received ৳130 credit, repaid ৳50 and owes ৳80. Reverse the payment and verify ৳0 repaid, ৳130 outstanding and no payment date. Test partial payments across debts, missing dates, settled late debts, empty history, repeated sync and a same-name customer in a second shop. Compare both languages offline. |
| F21 | Verify the 100-to-80 example in §8.5 and test rising, stable, slow and fast sales. Cover no prior sales, new products, stockouts, different units and reversals. Verify that changing another shop's sales never changes this shop's results. Check offline operation and refresh after sync. |
| F21 direction (D-I7) | With 100 earlier units, verify 85 is declining, 86 and 114 stable and 115 rising. From 0 to 5, show +5 units without a percentage. Check history at 13, 14, 55 and 56 days. A gap or stockout that prevents a fair earlier comparison suppresses direction. |
| F21 speed (D-I7) | For recent bottle totals of 10, 20, 30 and 80, expect slow, normal, normal and fast. The 80 can also be declining from 100. For 10, 10, 20 and 20, all four are on the middle boundaries and remain normal. Check matching gram and kilogram rates, incompatible units and a recent stockout reducing four eligible products to three. With three, suppress speed labels while retaining supported direction labels. |
| F21 periods | Reproduce both §8.5 date pairs offline. For each selection, count a sale on the boundary between periods exactly once. Exclude the unfinished day. Check that both ranges advance one day at the next shop-day boundary and that switching back restores the original comparison on unchanged data. |
| F22 | Reproduce the §3.2 digital example offline and after duplicate sync. Reverse the Nagad repayment and verify ৳130 owed, ৳100 sales and ৳500 physical cash. Test every method, digital entries with and without a reference, report totals, bilingual receipts and a cash control case. |
| F23 save failure | Force local storage to fail during checkout. Verify rollback, no success message and no receipt. Retry once after recovery and verify exactly one complete sale. Separately fail PDF export after confirmation and verify the sale remains intact. |
| F23 | Reproduce the split checkout in §3.2 offline with multiple line items. Verify the receipt, sales breakdown, cashbook, baki, stock, cost and basket count after restart, duplicate push and second-device pull. Reject a one-poisha mismatch and missing credit customer. Test fully paid splits, full credit, interruption and a linked reversal before repayment. |

### 18.2 Results register (to populate only with measured evidence)

| Result | Value | Required evidence |
|---|---|---|
| Confirmed transactions lost | Not measured for revised release | Scenario traces and oracle comparison |
| Duplicate logical effects | Not measured | ID/ledger trace |
| Convergence success/time | Not measured | Two-device results |
| Release app size, RAM, startup | Not measured | Device benchmark raw logs |
| Installed-app comparison (D-K4) | Not yet tested | Per-app task records, comparable measurements, documented gaps and sanitized evidence under §12.4 |
| Intent/entity/answer accuracy | Not measured | D-L3 quota and review records, verified frozen set and outputs from the single D-H6 evaluation |
| Forecast MAE/MASE/stockout outcomes | Not measured | Chronological folds and simulator |
| Complementary precision and recall | Not measured | Separate synthetic and licensed public basket evaluations |
| Live shop acceptance | Unavailable under D-L1 | No operating-shop data collection in this evaluation |
| Security / restore | Not verified | Test report, recovery evidence |
| Usability (D-L2) | Not measured | Institutional determination, consent records kept privately, coded task logs, questionnaire responses and feedback |

Report measured values with denominators, units, repetitions, software/data versions and limitations. The older report contains prototype claims and static checks, including pending runtime manual tests; it is not evidence of revised implementation, independent replication or a passed audit. Do not copy its result values to a paper without verifying them.

## 19. Threats to validity and risk register

| Risk | Mitigation or research limitation |
|---|---|
| Market novelty overstated | Date-stamped competitor evidence; Bonik AI/SAM overlap explicitly acknowledged; no first-ever claims |
| Historical scope conflict | Apply D-A1 in §2. Keep Appendix D as historical evidence and record any approved scope changes in §21. |
| Offline multi-device inconsistency | Explicit business conflict semantics and adversarial test traces; do not silently drop operations |
| Data leakage in NLP/forecasting | Independent held-out custody, chronological splits, hashes, freeze and report any new version |
| Limited participant samples | Report language writer and usability volunteer counts separately, with recruitment, subgroup sizes and limitations. Avoid national generalizations. |
| Stockout-censored demand | Mark stockout days, separate analyses and synthetic uncensored scenarios |
| Generic public-data domain mismatch | Label synthetic and public datasets and report each separately |
| Low-history/new products | Clear unavailable response; avoid unjustified forecast/suggestion |
| Recommendations change behavior | Report offline association accuracy separately from any simulated taps. Live acceptance and causal business effects remain unmeasured under D-L1. |
| Data privacy / credit records | Minimize data, isolate shop, protect device/backup, separate research consent |
| Difficulty typing questions | Test whether volunteers can find stock and baki through the regular screens without typing a question. Record assistance needed for each route. |
| Performance portability | Exact device/build/workload, release measurements, multiple phones, no overgeneralization |
| Backup replay or stale clients | Coordinated recovery policy and end-to-end restoration test |
| Commercial readiness mistaken for pilot readiness | Document limitations, incident/support assumptions and no certification |
| Naming overlap | Check stores, trademarks and repositories for potential conflicts before launch. Verify the D-M1 application ID with the intended distribution service. Record the checks and flag any conflict for owner review. |
| Missing source documents | Retrieve approved decisions/schema/API/security/localization specs; do not infer unprovided content |

## 20. Ethical, legal, social, environmental and engineering implications

Accurate ledgers could reduce disagreements and save administrative work, but these are hypotheses pending user studies. Incorrect digital records can also harm customers and business relationships; show transparent history and reversals, never treat an app recommendation as a fact about a person's trustworthiness. The old trust-scoring algorithm could unfairly penalize delayed payments caused by hardship and is excluded from the initial scope. If reconsidered, require separate fairness, transparency, human override and legal review. No cross-shop blacklists or global identity.

Shop owners and customers should have clarity about what is stored locally, synchronized, backed up and used in research. Financial and customer data are sensitive; comply with applicable Bangladesh law, university ethics process, licensing and any future payment-related regulation. This master document does not provide verified current legal compliance advice; historical legal statements in Appendix D require a current authoritative legal review before deployment. Payment recording is not payment processing. Research consent must not be bundled into access to the app. Provide clear recovery, export and retention policy as agreed. Security claims must be tested. Accessibility may improve inclusion but a typed assistant is not equivalent to a speech interface and may require training. Potential environmental savings from paper reduction or older phone reuse are plausible, but no net environmental impact is measured; do not assert it.

Engineering complexity: cross-disciplinary requirements combine local databases, consistency and distributed systems, mobile resource constraints, language processing, statistical forecasting, basket mining, accessibility, privacy/security and reproducibility. Trade-offs include offline availability versus global consistency, responsiveness versus storage/accuracy, accessibility versus complexity, and useful data versus minimization. The historical report's detailed P1–P7 engineering analysis, patterns, prototype architecture and testing discussion are retained in Appendix D for CSE 3200 context; any claims of achieved engineering outcomes must be updated against actual evidence.

## 21. Decision register and required artifacts

**Decision review complete · 19 December 2026.** All 144 planned decisions are recorded across 81 numbered topics in 13 groups. No owner questions remain in this review. Some topics required several decisions. The five research questions in §16 require experimental evidence. Implementation, institutional approvals, academic credits and release checks have their own evidence requirements.

**Approved · D-A1 · 14 December 2026.** The owner selected Option A. Section 2 defines the native Android foundation and starting scope. Section 4 specifies the stack.

**Approved · D-A2 · 14 December 2026.** The owner selected Option A. The first deliverable is pilot-ready research software for real shops. Sections 1.2 and 18 define the evaluation and SoftwareX submission plan.

**Approved · D-A3.1 · 14 December 2026.** The owner selected Option A. Use typed input in v1 and defer speech recognition. D-H2 subsequently added typed requests that prefill forms. See §§7.1 and 18.1.

**Approved · D-A3.2 · 14 December 2026.** The owner selected Option A. Existing customer balances are entered manually. Ledger scanning and OCR are deferred beyond v1. See UC04a, §5.1 and §18.1.

**Approved · D-A3.3 · 14 December 2026.** The owner selected Option B. Include offline PDF receipts in Bangla and English for confirmed sales and baki repayments, with Android saving and sharing. Direct Bluetooth thermal printing is outside v1. See F15, UC10 and §10.1.1.

**Approved · D-A3.4 · 14 December 2026.** The owner selected Option C. Include interactive daily, weekly, monthly and custom-range business reports with offline PDF generation, saving and sharing in Bangla and English. See F16, UC11 and §10.1.1.

**Approved · D-A3.5 · 14 December 2026.** The owner selected Option B. Include one cashbook per shop with automatic cash sale and repayment entries, categorized manual income and expenses, opening cash, running balance and closing cash. See F17, UC12 and §5.2.

**Approved · D-A3.6 · 14 December 2026.** The owner selected Option C. Include gross profit, estimated operating profit after recorded operating expenses, margins and product-level profitability in v1. See F18, UC13 and §5.3.

**Approved · D-A3.7 · 14 December 2026.** The owner selected Option A. Use moving weighted average inventory costing for each product within a shop. See §5.3.1 and F18.

**Approved · D-A3.8 · 14 December 2026.** The owner selected Option B. Include optional expiry dates per batch, offline reminders, expiring and expired lists, and manual alert resolution. V1 keeps product-level stock and moving weighted average costing. See F19, UC14 and §5.4.

**Approved · D-A3.9 · 14 December 2026.** The owner selected Option C. Use configurable shop-wide reminders at 30, 7 and 1 day before expiry by default, with optional product overrides. See UC14, §5.4 and F19.

**Approved · D-A3.10 · 14 December 2026.** The owner selected Option B. Include all five factual repayment insights for the current shop and exclude trust scoring. See F20, UC15 and §5.5.

**Approved · D-A3.11 · 14 December 2026.** The owner selected Option A. Show fast-selling, slow-selling, rising and declining products using the current shop's history only. Exclude area-level comparisons. See F21, UC16 and §8.5.

**Approved · D-A3.12 · 14 December 2026.** The owner selected Option C. Product Trends offers a switch between 7-day and 28-day comparisons, each against the preceding equal period. See F21, UC16 and §8.5.

**Approved · D-A3.13 · 14 December 2026.** The owner selected Option C. Include cash, baki and manual recording of bKash, Nagad, Rocket, bank transfer and other digital payments, with an optional digital transaction reference. See F22, UC17 and §5.6.

**Approved · D-D3 · 14 December 2026.** The owner selected Option C. A single sale may combine multiple payment methods and optional partial baki. The allocations must equal the sale total and commit atomically. See UC02b, §5.6 and F23.

**Approved · D-A4.1 · 14 December 2026.** The owner selected Option A. One developer will build HISAB with AI assistance. Section 18 defines responsibilities and §16.3 covers independent research contributors.

**Approved · D-A4.2 · 14 December 2026.** The owner selected Option D. The rebuild has no fixed deadline. Section 18 defines completion by verified results and retains the research requirements.

**Approved · D-A4.3 · 14 December 2026.** The owner selected Option C. Rebuild the roadmap from scratch in dependency order with detailed tasks, verification criteria and traceability to the earlier guide. Section 18 links to the working sequence.

**Approved · D-B1 · 15 December 2026.** The owner selected Option A. Use the earlier decision log as a reference and seek individual approval for each unresolved choice. Section 2.2 maps all 56 entries to the review topics.

**Approved · D-B2 · 15 December 2026.** The owner selected Option B. Review Hisab-v2, Hisab and Hisab - Copy as additional references. Section 2.3 records the findings and routes unresolved choices to individual review.

**Approved · D-C1 · 15 December 2026.** The owner selected Option A. Require online shop registration and one-time online enrollment of each new device. Authorized daily work continues offline with automatic sync on reconnection. See §§3.1, 4.1, 6.2, 10.3 and 18.1.

**Approved · D-C2.1 · 15 December 2026.** The owner selected Option C. The shop owner retains full access and can customize each employee's permissions individually. See §§3.1, 4.2, 5, 10.2 and 18.1.

**Approved · D-C2.2 · 15 December 2026.** The owner selected Option C. Start employee setup with an editable permission template. Save the confirmed permissions independently for each employee. See §§3.1, 4.2, 5 and 18.1.

**Approved · D-C2.3 · 15 December 2026.** The owner selected Option C. Section 4.2 lists the six employee templates. Custom starts with every permission disabled. See §18.1 for setup checks.

**Approved · D-C2.4 · 15 December 2026.** The owner selected Option C. Use expandable categories with separate controls for individual actions and sensitive information. See §§3.1, 4.2, 5, 10.1 and 18.1.

**Approved · D-C2.5 · 15 December 2026.** The owner selected Option C, Full-service Cashier. Section 4.2 lists the editable defaults. Section 18.1 covers checkout, repayments, receipts, history and restricted actions.

**Approved · D-C2.6 · 15 December 2026.** The owner selected Option B, Standard Inventory Assistant. Section 4.2 lists the editable defaults. Section 18.1 tests stock receiving, cost privacy, expiry handling and restricted actions.

**Approved · D-C2.7 · 15 December 2026.** The owner selected Option B, Standard Baki and Payment Collector. Section 4.2 lists the editable defaults. Section 18.1 covers repayment entry, receipts, history, insights and restricted actions.

**Approved · D-C2.8 · 15 December 2026.** The owner selected Option B, Standard Accountant. Section 4.2 lists the editable defaults. Section 18.1 covers manual cashbook corrections, financial reports and restricted operations.

**Approved · D-C2.9 · 15 December 2026.** The owner selected Option B, Standard Manager. Section 4.2 lists the editable defaults. Section 18.1 covers operational workflows, corrections, reporting and restricted actions.

**Approved · D-C2.10 · 15 December 2026.** The owner selected Option C. Support personal phones and quick offline switching between individually authenticated shop profiles after initial online authorization. Preserve permissions, transaction attribution and pending work across switches. See §§3.1, 4.3, 5–6, 10.2 and 18.1.

**Approved · D-C3.1 · 15 December 2026.** The owner selected Option C. Require a primary mobile number for owner registration and allow an optional email address. Either verified identifier can be used for subsequent online sign-in. See §§3.1, 4.1.1, 5, 6.2 and 18.1.

**Approved · D-C3.2 · 15 December 2026.** The owner selected Option C. Employees sign in with Shop ID and a username unique within that shop. An employee may link a verified personal mobile number for alternative online sign-in. See §§3.1, 4.1.2, 4.3, 5, 6.2 and 18.1.

**Approved · D-C3.3 · 15 December 2026.** The owner selected Option C. Require a password for ordinary owner sign-in online and an additional OTP when enrolling a new device. See §§3.1, 4.1.3, 5, 6.2 and 18.1.

**Approved · D-C3.4 · 15 December 2026.** The owner selected Option B. Require each employee's individual password for online sign-in and shop owner approval for that employee's first access on each device. See §§3.1, 4.1.4, 4.3, 5, 6.2 and 18.1.

**Approved · D-C3.5 · 15 December 2026.** The owner selected Option C. Allow both in-person approval on the requesting phone and remote approval on an authorized owner device. Require owner authentication and online confirmation in both cases. See §§3.1, 4.1.5, 5, 6.2 and 18.1.

**Approved · D-C3.6 · 15 December 2026.** The owner selected Option A. Allow SMS exclusively for account security codes. Section 4.1.6 defines permitted uses and exclusions. D-C3.8 and D-C3.10 cover owner and employee password reset codes. See §§2, 3.1, 6.2 and 18.1.

**Approved · D-C3.7 · 15 December 2026.** The owner selected Option C. Before requesting a new-device OTP, choose SMS or an optional verified email. Only previously verified contacts on the owner account are eligible. See §§3.1, 4.1.7, 6.2 and 18.1.

**Approved · D-C3.8 · 15 December 2026.** The owner selected Option B. Allow the owner to reset a forgotten password using a code sent to either their verified mobile number or their verified linked email. See §§3.1, 4.1.8, 6.2 and 18.1.

**Approved · D-C3.9 · 15 December 2026.** The owner selected Option B. Issue single-use emergency recovery codes at setup. Require a valid code and verification of a replacement mobile number to recover an owner account without access to any registered contact. See §§3.1, 4.1.9, 5, 6.2 and 18.1.

**Approved · D-C3.10 · 15 December 2026.** The owner selected Option B. Allow employee password resets through verified personal mobile numbers or with shop owner authorization when the employee lacks access to a verified number. The employee sets the new password and retains permissions and history. See §§3.1, 4.1.10, 6.2 and 18.1.

**Approved · D-C3.11 · 15 December 2026.** The owner selected Option A. End all sessions for the account after a successful password reset. Preserve unsynchronized transactions and enforce sign-out on offline devices at reconnection or offline expiry, whichever comes first. See §§3.1, 4.1.11, 6 and 18.1.

**Approved · D-C4.1 · 15 December 2026.** The owner selected Option B. Allow up to 30 days offline for owners and 7 days for employees. Renew automatically after successful server revalidation. Preserve pending transactions at expiry. See §§3.1, 4.4, 5, 6.1 and 18.1.

**Approved · D-C4.2 · 15 December 2026.** The owner selected Option B. After ordinary offline expiry, require successful server revalidation followed by local authentication for that operator. Preserve pending transactions and apply password reset and revocation restrictions. See §§3.1, 4.4, 5, 6.1, 10.2 and 18.1.

**Approved · D-C4.3 · 15 December 2026.** The owner selected Option C. Support temporary suspension and reactivation, shop-wide employee revocation, removal of one employee from one device, whole-device revocation, a device list with last connections and an access audit history. See §§3.1, 4.5, 5, 6 and 18.1.

**Approved · D-C4.4 · 15 December 2026.** The owner selected Option B. Hold affected transactions in a separate owner review queue. Allow individual decisions and approval of selected transactions together. Retain original records, attribution, rejection reasons and decision history. See §§3.1, 4.5, 5, 6.4 and 18.1.

**Approved · D-C5.1 · 15 December 2026.** The owner selected Option B. Each operator uses an individual app PIN. Personal devices may also use Android biometrics with PIN fallback. Shared phones require individual PINs. See §§3.1, 4.3.1, 4.4, 10.2 and 18.1.

**Approved · D-C5.2 · 15 December 2026.** The owner selected Option A. Require exactly four digits for every operator's local app PIN on personal and shared devices. See §§3.1, 4.3.1 and 18.1.

**Approved · D-C5.3 · 15 December 2026.** The owner selected Option B. Lock the affected profile for 1 minute after 5 consecutive incorrect PINs and 15 minutes after 10. Require online reauthentication after 15. Preserve unsynced work. See §§3.1, 4.3.1 and 18.1.

**Approved · D-C5.4 · 15 December 2026.** The owner selected Option C. Lock HISAB after 30 minutes of inactivity on personal devices or 5 minutes on shared devices. Lock immediately whenever the phone locks. See §§3.1, 4.3.1 and 18.1.

**Approved · D-C5.5 · 16 December 2026.** The owner selected Option A. Verify the operator's account password online before allowing a new four-digit PIN. Preserve unsynced transactions and permissions. See §§3.1, 4.3.1 and 18.1.

**Approved · D-C6.1 · 16 December 2026.** The owner selected Option B. Automatically renew active online sessions and require a fresh password sign-in every 90 days regardless of activity. Retain existing offline limits. See §§3.1, 4.1.12, 4.4, 6, 10.2 and 18.1.

**Approved · D-C6.2 · 16 December 2026.** The owner selected Option B. Attempt sync before voluntary sign-out. If transactions remain unsynced, warn the operator and require explicit confirmation to sign out. Preserve all pending transactions and their original attribution. See §§3.1, 4.1.13, 6.1 and 18.1.

**Approved · D-C7.1 · 16 December 2026.** The owner selected Option A. Encrypt the entire local database with a device-specific key protected by Android Keystore. See §§3.1, 4, 10.2–10.3 and 18.1.

**Approved · D-C7.2 · 16 December 2026.** The owner selected Option C. After owner verification and online device enrollment, support either server-managed recovery or the separate owner-held recovery key for the same encrypted backup. See §§3.1, 10.2–10.3 and 18.1.

**Approved · D-D1.1 · 16 December 2026.** The owner selected Option A. Round each line to the nearest poisha with ties away from zero. Sum rounded lines and reverse recorded amounts exactly. See §§5.1, 5.3, 5.6 and 18.1.

**Approved · D-D1.2 · 16 December 2026.** The owner selected Option B. Warn and require additional confirmation before saving unusually large amounts or quantities. Reject invalid numbers and overflow. See §§3.1, 5.1, 10.1 and 18.1.

**Approved · D-D1.3 · 16 December 2026.** The owner selected Option D. Warn at or above ৳1,00,000 or 1,000 units by default. The owner can adjust both thresholds independently. See §§3.1, 4, 5.1, 10.1 and 18.1.

**Approved · D-D2.1 · 16 December 2026.** The owner selected Option C. Allow free items alongside charged items and entirely free sales with explicit confirmation and a recorded reason. Reduce stock and account for cost without creating revenue or baki for free items. See UC02c, UC10, §§5.3, 5.6 and 18.1.

**Approved · D-D2.2 · 16 December 2026.** The owner selected Option B. Reject zero or negative manual amounts for new credit, repayments, cash income and expenses. Guide the operator to the appropriate correction or reversal workflow. Preserve free sales and signed ledger effects. See UC04b, UC05, UC12, §§5.1–5.2 and 18.1.

**Approved · D-D4.1 · 16 December 2026.** The owner selected Option B. Default an opening balance to the shop’s current date and allow an earlier effective date. Preserve the actual creation timestamp for audit. See UC04a, §§4, 5.1 and 18.1.

**Approved · D-D4.2 · 16 December 2026.** The owner selected Option B. A repayment due date is optional for opening balances. An unpaid debt without a due date remains outstanding and cannot be classified as overdue. See UC04a, §§5.1, 5.5 and 18.1.

**Approved · D-D4.3 · 16 December 2026.** The owner selected Option A. Allow one active opening balance per customer per shop. Require a linked correction for mistakes and prevent duplicate effects across retries and devices. See UC04a, §§5.1, 6.3 and 18.1.

**Approved · D-D5 · 16 December 2026.** The owner selected Option B. Warn and require confirmation before splitting an excess repayment between the debt and a customer advance. Track the advance separately from sales and debt repaid. See UC04c, UC10, UC12, §§5.1–5.2, 5.5–5.6 and 18.1.

**Approved · D-D6.1 · 16 December 2026.** The owner selected Option C. Prioritize debts with the earliest due dates and let the operator select which debt to settle first. Preserve the confirmed allocation. See UC04b, §§5.5–5.6, 7 and 18.1.

**Approved · D-D6.2 · 16 December 2026.** The owner selected Option B. Only the remaining unpaid portion becomes overdue, starting on the calendar day after the due date in the shop’s timezone. See UC04b, §§5.5, 7 and 18.1.

**Approved · D-D7 · 16 December 2026.** The owner selected Option C. When reversing a partly or fully repaid credit sale, require explicit confirmation of either a recorded refund or a customer advance for the amount already repaid toward that sale. Preserve the payment history and prevent duplicate effects. See UC05, §§3.2, 5.2, 5.6 and 18.1.

**Approved · D-D8 · 16 December 2026.** The owner selected Option C. Show a linked correction in transaction history on the date it was made and correct historical sales on the original sale date. Preserve the original record, timestamps and operator attribution. See UC11, §§5.3 and 18.1.

**Approved · D-D9.1 · 16 December 2026.** The owner selected Option C. Suggest the shop’s previous closing cash and let an authorized operator confirm or correct it before recording the next opening. See UC12, §§4.2, 5.2 and 18.1.

**Approved · D-D9.2 · 16 December 2026.** The owner selected Option B. Record every opening cash shortage or surplus separately and require a reason. Use the confirmed count once and preserve the previous closing balance. See UC12, §§4, 5.2 and 18.1.

**Approved · D-D9.3 · 16 December 2026.** The owner selected Option B. Flag different cash openings for the same shop and day. Only the shop owner may select the correct submission. Retain both submissions and all later transactions without double-counting. See UC12, §§4, 5.2, 6.3 and 18.1.

**Approved · D-D10.1 · 16 December 2026.** The owner selected Option C. Weight each eligible repayment interval by the amount applied to that debt. See UC15, §§5.5–5.6 and 18.1.

**Approved · D-D10.2 · 17 December 2026.** The owner selected Option A. Count debts settled late and those still overdue once each, divided by all valid debts whose due dates have passed. Exclude debts without due dates. See UC15, §§5.5–5.6 and 18.1.

**Approved · D-D10.3 · 17 December 2026.** The owner selected Option B. Include all valid amounts repaid toward debt, including installments on partly unpaid debts. Exclude unpaid balances, reversed allocations and unapplied advances. See UC15, §§5.5–5.6 and 18.1.

**Approved · D-D11 · 17 December 2026.** The owner selected Option B. Make Cash received optional. When entered, calculate change automatically and show the tender and change at checkout and on the receipt. Count only the cash applied to the sale. See UC01, UC02b, UC10, §§5.6 and 18.1.

**Approved · D-E1.1 · 17 December 2026.** The owner selected Option B. Offer predefined common units and allow the shop to create and reuse custom units. See F01, §§3.1, 5 and 18.1.

**Approved · D-E1.2 · 17 December 2026.** The owner selected Option C. Suggest quantity precision based on the unit and allow authorized operators to set each product’s maximum precision from zero to three decimal places. Retain integer storage in thousandths. See F01, §§3.1, 5.1 and 18.1.

**Approved · D-E1.3 · 17 December 2026.** The owner selected Option C. Support automatic standard conversions and configurable product-specific packaging conversions across purchases, inventory and sales. See F01, §§3.1, 5.1, 5.3.1 and 18.1.

**Approved · D-E2.1 · 17 December 2026.** The owner selected Option C. Allow a blank opening quantity and show “Stock not counted yet” until the first confirmed count. Keep a confirmed zero distinct. See F03, §§3.1, 5.1, 7–8 and 18.1.

**Approved · D-E2.2 · 17 December 2026.** The owner selected Option C. Accept the physical count or a signed adjustment, preview the resulting stock and require a reason before confirmation. Preserve movement history and operator attribution. See UC03, §5.1 and §18.1.

**Approved · D-E2.3 · 17 December 2026.** The owner selected Option C. Record a reason, reduce stock, report the monetary loss and deduct it once from estimated operating profit. Flag missing costs. See UC03, UC11, UC13, §§5.3 and 18.1.

**Approved · D-E3.1 · 17 December 2026.** The owner selected Option B. Warn and require explicit confirmation before selling beyond recorded stock. Keep the full sale and display the actual negative balance until resolved. See UC01, §§5.1, 6.3 and 18.1.

**Approved · D-E3.2 · 17 December 2026.** The owner selected Option B. Keep both valid offline sales and their original operators. Display the resulting negative stock and require explicit shop owner review of the conflict. See §§3.1, 6.3 and 18.1.

**Approved · D-E3.3 · 17 December 2026.** The owner selected Option B. Estimate the shortfall using the last known weighted average cost. Label the estimate provisional and keep confirmed profit incomplete until verification. Without a prior average, omit the estimate. See UC13, §§5.3–5.3.1 and 18.1.

**Approved · D-E4.1 · 17 December 2026.** The owner selected Option C. Support dedicated full and partial customer returns linked to the original sale. Preserve the sale and calculate the adjustment for the returned quantities separately from mistake corrections. See UC05b, §§5.6 and 18.1.

**Approved · D-E4.2 · 17 December 2026.** The owner selected Option B. Classify returned quantities as resellable or damaged per line. Restore only resellable quantities and record damaged quantities automatically through the linked loss workflow. See UC05b, §§5.3, 5.6 and 18.1.

**Approved · D-E4.3 · 17 December 2026.** The owner selected Option C. Reduce the original sale’s outstanding baki first. Require explicit confirmation of either a refund or an advance for any remainder. An advance requires an identified customer. See UC05b, §§5.6 and 18.1.

**Approved · D-E5 · 17 December 2026.** The owner selected Option C. Flag a counted product if stock reaches or falls below its manual minimum or falls below forecast demand before replenishment. Uncounted products remain excluded. See §§7, 8.3 and 18.1.

**Approved · D-E6.1 · 17 December 2026.** The owner selected Option C. Use a shop-wide supplier delivery time with optional overrides for individual products. See §§5, 8.3 and 18.1.

**Approved · D-E6.2 · 17 December 2026.** The owner selected Option C. Use a shop-wide ordering interval with optional product overrides. Reorder suggestions cover supplier lead time plus the ordering interval. Forecast shortage alerts use supplier lead time alone. See §§5, 8.3 and 18.1.

**Approved · D-E6.3 · 17 December 2026.** The owner selected Option B. Calculate safety stock as a configurable percentage of forecast demand over the supplier lead time plus the ordering interval. See §§5, 8.3 and 18.1.

**Approved · D-E6.4 · 17 December 2026.** The owner selected Option C. Configure individual purchases, whole packs and optional minimum order quantities per product. Show how each rule affects the suggested purchase. See UC07, §§5, 8.3 and 18.1.

**Approved · D-F1 · 17 December 2026.** The owner selected Option A. Send all ordinary business operations through the same queued push endpoint whether saved online or offline. Preserve each operation and its linked effects as a unit. See F07, §§6.1–2 and 18.1.

**Approved · D-F2 · 17 December 2026.** The owner selected Option B. Return the original result for identical retries. Reject changed details under an accepted ID, preserve both versions and require owner review. Unrelated operations continue syncing. See §§5, 6.1–4 and 18.1.

**Approved · D-F3 · 17 December 2026.** The owner selected Option C. Continue automatic retries with increasing delays, notify the user after five consecutive temporary failures and provide Retry now. Preserve queued work, dependency order and gap-free recovery. See UC09, §§6.1, 6.3, 10.1 and 18.1.

**Approved · D-F4 · 17 December 2026.** The owner selected Option C. Automatically merge independent changes and identical edits on products, customers and shop settings. Require owner review only for fields changed to different values. See UC09, §§5, 6.3 and 18.1.

**Approved · D-F5 · 17 December 2026.** The owner selected Option C. Resolve unambiguous duplicate reversals automatically with one effective reversal. Require owner review for conflicting repayments, returns and uncertain cases. Preserve every submission. See UC09, §§5, 5.6, 6.3 and 18.1.

**Approved · D-F6 · 17 December 2026.** The owner selected Option C. Retain deletion markers until all active devices acknowledge them or 90 days pass, whichever comes first. Require a full resync for devices missing expired deletions. Preserve unsent work and financial history. See UC09, §§5, 6.1–3 and 18.1.

**Approved · D-F7 · 17 December 2026.** The owner selected Option C. Create encrypted daily backups in separate server-managed storage, retain them for 30 days and allow manual encrypted exports to a location chosen by the shop owner. Both recovery methods under D-C7.2 remain available. See F12, §§3.1, 10.3 and 18.1.

**Approved · D-F8 · 17 December 2026.** The owner selected Option C. Support selective recovery of deleted records without losing newer transactions. For full restore require a fresh safety backup, explicit confirmation and coordinated device resynchronization. Protect unsent work in both modes. See F12, §§3.1, 6.1–3, 10.3 and 18.1.

**Approved · D-F9 · 17 December 2026.** The owner selected Option C. Automatically recalculate historical weighted-average costs when the movement order is reliable. Require owner review when timing or sequence is uncertain. Preserve every adjustment. See F18, §§5.3.1, 6.3 and 18.1.

**Approved · D-G1 · 17 December 2026.** The owner selected Option B. One owner account may own several independent shops. Each shop has exactly one owner and isolated business records. See F12, §§3.1, 4.1, 4.3, 5, 6, 10.3 and 18.1.

**Approved · D-G2 · 17 December 2026.** The owner selected Option C. Generate a unique ID for every customer. Allow optional nicknames, phone numbers and identification notes. Show matching customers for explicit selection and preserve separate histories. See F04, §§3.1, 5.5, 10.1.1 and 18.1.

**Approved · D-G3 · 17 December 2026.** The owner selected Option C. Permanently preserve original checkout details and stable line references. Keep a link to the current product for reference. Use the original details in history, receipts, returns and reversals. See UC05, UC05b, UC10, §§5, 5.6, 10.1.1 and 18.1.

**Approved · D-G4 · 17 December 2026.** The owner selected Option C. Use a shop-wide default safety percentage with optional product overrides. No numeric rate was selected. See F10, §§5, 8.3 and 18.1.

**Approved · D-G5 · 17 December 2026.** The owner selected Option C. Configure the business-day start separately for each shop, defaulting to local midnight. Preserve transaction timestamps and calendar-based repayment deadlines. See UC11, UC12, §§5.1–2, 5.5, 7, 8 and 18.1.

**Approved · D-G6 · 17 December 2026.** The owner selected Option C. Generate simple Room migrations, implement complex Android migrations manually and use versioned SQL migrations for PostgreSQL. Test every upgrade and preserve records and unsynced work. See §§4, 5 and 18.1.

**Approved · D-G7 · 17 December 2026.** The owner selected Option C. Preserve a read-only history of every selling-price change with the old and new prices, date, time, operator and optional reason. See F01, UC18, §§5, 6.3 and 18.1.

**Approved · D-G8 · 18 December 2026.** The owner selected Option C. Support shop name, business phone, address, owner display name, logo, business category and an optional footer with separate receipt visibility controls. Keep authentication credentials independent. See UC10, UC19, §§5, 6.3, 10.1.1 and 18.1.

**Approved · D-H1 · 18 December 2026.** The owner selected Option C. Use Material Design 3 with HISAB branding, rounded cards, subtle tactile feedback and clear financial screens. Apply the same accessible, Bangla-first design to onboarding and daily work. See §§4, 10.1 and 18.1.

**Approved · D-H2 · 19 December 2026.** The owner selected Option C. Keep eight offline queries and prefill editable sale, credit and repayment forms from typed requests. Clarify ambiguous matches and require authorization, validation and explicit confirmation before saving. See UC06, §§7.1–2, 16.3 and 18.1.

**Approved · D-H3 · 19 December 2026.** The owner selected Option C. Each shop can configure its first weekday, defaulting to Saturday. Apply the shop’s business-day cutoff consistently to weekly sales, dashboard totals, Ask Hisab and reports. See UC11, §§5, 7.1 and 18.1.

**Approved · D-H4 · 19 December 2026.** The owner selected Option C. Let each operator choose automatic replies, always Bangla or always English and independently select Bangla or Latin digits. See UC06, §§5, 7.1–2, 16.3 and 18.1.

**Approved · D-H5 · 19 December 2026.** The owner selected Option C. Support spelling variants, transliteration and approximate matching. Resolve unambiguous questions automatically and request clarification whenever identity is uncertain. Keep the customer selection and transaction confirmation rules in D-G2 and D-H2. See UC06, §§7.2 and 18.1.

**Approved · D-H6 · 19 December 2026.** The owner selected Option C. Supplement the independent benchmark with robustness tests and controlled comparisons of normalization, transliteration, aliases and approximate matching. Measure wrong identities, clarification behavior, latency and memory. See §§7.3, 16.3 and 18.1.

**Approved · D-H7 · 19 December 2026.** The owner selected Option C. Provide a protected, large-text, read-only view of one customer’s outstanding baki, dated transactions, repayments and running balances. Require operator authentication to exit. See UC20, §§4.3.1, 10.1 and 18.1.

**Approved · D-H8 · 19 December 2026.** The owner selected Option C. Automatically save encrypted drafts on the original device for each shop and operator. After authentication, let the original operator resume or discard an unfinished transaction. Require explicit confirmation and prevent recovery from duplicating a committed operation. See UC21, §§4.3, 5, 6.1 and 18.1.

**Approved · D-I1 · 19 December 2026.** The owner selected Option C. Require at least 14 observed shop days with sales on at least 3 distinct days per product, plus any stricter method requirements. Predict stockouts up to 30 shop days ahead. Explain insufficient history, preserve manual alerts and keep the supplier-based time periods for alerts and reordering. See UC07, §§8.1, 8.3, 16.4 and 18.1.

**Approved · D-I2 · 19 December 2026.** The owner selected Option C. Distinguish genuine zeros, missing records and stockouts. Preserve real purchases separately from returns, correct mistakes on the original sale date, refresh demand and forecasts after late changes and stop replenishment forecasts for discontinued products. See UC05b, §§8.1–2, 16.4 and 18.1.

**Approved · D-I3 · 19 December 2026.** The owner selected Option C. Compare naïve, moving average, EWMA, seasonal naïve, Croston, SBA, TSB and Markov. Document initialization, predefine tuning ranges and tune only on development history. Select a single evidence-based production default without requiring a choice from shopkeepers. See §§8.2, 16.4 and 18.1.

**Approved · D-I4 · 19 December 2026.** The owner selected Option C. Evaluate next-day and seven-day forecasts separately with expanding history starting at 14 days. Protect the final 28 days from tuning. Report MAE and MASE, weight products equally for the primary comparison and show sales-volume weighting separately. See §§8.4, 16.4 and 18.1.

**Approved · D-I5 · 19 December 2026.** The owner selected Option C. Simulate daily inventory and replenishment across demand patterns, supplier delays, minimum orders and pack sizes. Compare stockouts, unmet demand, average inventory and stock beyond the next period’s actual demand plus safety allowance. Use future demand only to score past decisions. See §§8.3–4, 16.4 and 18.1.

**Approved · D-I6 · 19 December 2026.** The owner selected Option C. Require reliability and device performance first. Weight forecast accuracy 35%, unmet demand 25%, stockout frequency 20% and excess inventory 20%. Break ties by lower unmet demand, lower memory use and faster execution in that order. Choose on development data alone. See §§8.4.1, 16.4 and 18.1.

**Approved · D-I7 · 19 December 2026.** The owner selected Option C. Classify speed by the top 25%, middle 50% and bottom 25% of at least four comparable products. Classify direction independently at ±15%. Require 14 or 56 days of history, guard against misleading gaps and stockouts and show absolute changes for zero baselines. See UC16, §§8.5 and 18.1.

**Approved · D-J1 · 19 December 2026.** The owner selected Option C. Use the current shop’s last 90 days of completed sales offline. Count one basket per sale, deduplicate product IDs and exclude sales above 30 distinct products from all suggestion statistics. Exclude reversed sales and keep genuine returns separate. See UC08, §§9, 16.5 and 18.1.

**Approved · D-J2 · 19 December 2026.** The owner selected Option C. Require at least 20 eligible shop baskets, 5 containing the cart product, 3 containing both products, 20% confidence and 1.2 lift. Apply all five thresholds to the same directed pair before ranking. See UC08, §§9, 16.5 and 18.1.

**Approved · D-J3 · 19 December 2026.** The owner selected Option C. Sum recency-weighted confidence across distinct qualifying cart products with a 30-shop-day half-life. Keep the raw evidence checks. Break ties by strongest lift, total shared purchases and stable product ID. Refresh on every cart change. Compare all three rankings in RQ5. See UC08, §§9, 16.5 and 18.1.

**Approved · D-J4 · 19 December 2026.** The owner selected Option C. Show up to three confirmed in-stock products with names and selling prices. Replace unavailable or dismissed products, support single-tap add or dismissal and keep dismissals for that sale. Explain insufficient shop history quietly and omit unsupported products without interrupting checkout. See UC08, UC21, §§9, 10.1 and 18.1.

**Approved · D-J5 · 19 December 2026.** The owner selected Option C. Reserve the latest 20% of eligible baskets, reveal a reproducible subset and compare all three rankings at 1, 3 and 5. Count empty predictions as misses. Report precision, recall, hit rate, coverage, execution time and memory. Measure observed acceptance separately, counting each displayed and accepted product once per sale. Keep checkout at three suggestions. See §§16.5 and 18.1.

**Approved · D-K1 · 19 December 2026.** The owner selected Option C. Support Android 8.0 (API 26) and later. Prefer the Tecno Spark Go 2, then the Infinix Smart 10, then the Redmi A5, each in the 3 GB/64 GB variant. Compare against mid-range and modern phones. Document substitutions and run a separate API 26 compatibility check. See §§4, 16.2 and 18.1.

**Approved · D-K2 · 19 December 2026.** The owner selected Option C. Use four synthetic shop sizes through 10,000 products and 100,000 sales, with queues of 100, 1,000 and 5,000 events. Test connectivity failures, crashes, duplicate requests, concurrent changes and prolonged offline recovery. Require zero lost confirmed transactions and zero duplicate financial or inventory effects in the tested scenarios. See §§16.1–2 and 18.1.

**Approved · D-K3 · 19 December 2026.** The owner selected Option C. Use 5 excluded warmups and 30 measured runs per timing scenario. Apply the seven P95 limits in §16.2 on the low-end phone for small, medium and large shops. Report extreme workload results and resource use separately. Retain failures, optimize from traces and remeasure. See §§10, 16.2 and 18.1.

**Approved · D-K4 · 19 December 2026.** The owner selected Option C. Supplement the documentation review with installed tests of TallyKhata, HishabPati, Halkhata, Dokan and Bonik Hisab. Compare resources, retail workflows, bilingual usability, offline recovery, queries and suggestions using equivalent fictional tasks. Record access limitations and untested cases. See §§12.4 and 18.1–2.

**Approved · D-L1 · 19 December 2026.** The owner selected Option B. Use reproducible synthetic datasets and suitable licensed public data for forecasting and cart suggestions. Do not rely on real shop participation or collect pilot sales histories. Report results by source and live shop acceptance as unavailable. The pilot-ready software goal and independent language benchmark remain in scope. See §§13.1, 16.4–6, 17 and 18.

**Approved · D-L2 · 19 December 2026.** The owner selected Option B. Plan an exploratory study with 5–10 consenting volunteers using only fictional shop records after applicable institutional review. Assess Bangla and English usability, task completion and time, taps, errors, assistance, structured satisfaction ratings and qualitative feedback. See §§16.6, 17 and 18.1.

**Approved · D-L3 · 19 December 2026.** The owner selected Option B. Three independent writers contribute about 100 unseen questions each across all three language types. Two independent reviewers label the full set and a random 20% respectively, document agreement and settle disagreements. One reviewer safeguards the sealed dataset. Keep the developer and AI from accessing the questions before final evaluation. See §§16.3, 18 and 18.1.

**Approved · D-L4 · 19 December 2026.** The owner selected Option C. Provide plain Bangla and English consent materials, separate voluntary participation from app access, use participant codes and keep consent records private. Permit withdrawal through the prepublication period, including after freezing. Replace affected versions and repeat affected analyses when necessary. Require separate explicit confirmation before publishing contributed material and explain the limits of recalling public copies. See §§16.3, 16.6, 17, 18.1 and 22.

**Approved · D-L5 · 19 December 2026.** The owner selected Option C. Keep private research records encrypted outside the repository. Delete raw research data 12 months after v1.0.0 subject to applicable institutional requirements and D-L4 withdrawals. Publish explicitly approved language material, synthetic data and generators, evaluation scripts and aggregate usability results. Keep individual records and consent documents private. Document versions, licenses, restricted sources and synthetic substitutes. See §§17, 18.1 and 22.

**Approved · D-M1 · 19 December 2026.** The owner selected Option C. Use HISAB in English and হিসাব in Bangla with Android application ID `io.github.mayerdoacoder.hisab`. Verify availability before distribution. See §§4, 10.1, 18.1, 19 and 22.

**Approved · D-M2 · 19 December 2026.** The owner selected Option C. Retain MIT for original HISAB software and use CC BY 4.0 for original research datasets cleared for publication. Preserve third-party terms, verify contributor permission for the chosen license and exclude private records. See §§17, 18.1 and 22.

**Approved · D-M3 · 19 December 2026.** The owner selected Option C. Use managed API hosting and managed PostgreSQL, isolated environments, HTTPS and automated encrypted database backups. Distribute a signed APK with its checksum through GitHub Releases. Publish installation and self-hosting instructions. Use GitHub Issues for general support and a private vulnerability reporting channel. Keep the signing key private and Play Store deployment outside v1. See §§4, 10.3, 18.1 and 22.

**Approved · D-M4 · 19 December 2026.** The owner set a $0 project budget with no paid hosting period. Publish the research first. Revisit costs only if the project attracts interest and the owner explicitly approves spending. The implementation plan uses Render Free, Neon Free and capped private B2 storage for a limited demo, GitHub for public distribution and Zenodo for the citable archive. Verify availability and limits before use. See §§4, 10.3, 18.1 and 22.

**Approved · D-M5 · 19 December 2026.** The owner selected Option C. Prepare both the KUET CSE 3200 report and an independent research publication. Publish the software and reproducible research artifacts under D-M2–4. Write the final SoftwareX manuscript after evaluation and archival of v1.0.0. Keep authorship, student details, supervisor and submission dates pending until confirmed. The $0 limit remains in force. See §§1.2, 18, 18.1 and 22 and roadmap tasks 01.01 and 16.06.

Use this index to locate each approved rule and the evidence required to verify it. The approval entries above record the individual decisions. The evidence column identifies work to complete during the build, evaluation and release.

| Group | Approved decisions | Evidence and dependencies |
|---|---|---|
| D-A · Scope (§§1–4, 18) | 1. Native Android foundation approved. 2. Pilot-ready research release and SoftwareX target approved. 3. Feature decisions recorded above. 4. Solo developer with AI assistance and no fixed deadline approved. A new dependency-ordered roadmap is approved under D-A4.3. | Verify course requirements. Keep prototype achievements out of the new results. |
| D-B · Sources (§§2.1–2.3) | 1. Individual review approved (D-B1). 2. Three additional repositories reviewed as references (D-B2). | A–C matched. The new repo already has a license. Earlier README, schema, localization, security, architecture, routes and tests are available as references. A standalone approved API contract, D's original code, QA matrix and deployment playbook remain unconfirmed. |
| D-C · Accounts (§§4, 6, 10) | 1. Online registration and device enrollment approved (D-C1). 2. Individual action and visibility controls, all six editable templates and their defaults approved (D-C2.1–9). Quick offline profile switching approved (D-C2.10). 3. Owner mobile number with optional verified email approved (D-C3.1). Employee Shop ID and username with optional verified mobile number approved (D-C3.2). Owner password sign-in with OTP for new devices approved (D-C3.3). Employee password sign-in and owner approval per employee and device approved (D-C3.4). In-person and remote owner approval authorized (D-C3.5). SMS restricted to account security codes (D-C3.6). Owner choice of SMS or verified email for new-device OTPs approved (D-C3.7). Owner password reset through either verified contact approved (D-C3.8). Emergency owner recovery with a single-use code and replacement mobile verification approved (D-C3.9). Employee SMS and owner-assisted password recovery approved (D-C3.10). Sign out the affected account everywhere after a successful password reset (D-C3.11). 4. Offline limits of 30 days for owners and 7 days for employees approved (D-C4.1). Server revalidation followed by local authentication after expiry approved (D-C4.2). Comprehensive employee and device access management approved (D-C4.3). Owner review with individual decisions and selected batch approval after suspension or revocation approved (D-C4.4). 5. Individual four-digit PINs, optional personal-device biometrics, escalating restrictions for incorrect PINs and automatic locking approved (D-C5.1–4). Online account password verification for forgotten PINs approved (D-C5.5). 6. Automatic renewal with a 90-day password sign-in requirement approved (D-C6.1). Sync before voluntary sign-out and confirmation if work remains approved (D-C6.2). 7. Full local database encryption with a device-specific key protected by Android Keystore approved (D-C7.1). Server-managed recovery and a separate owner-held backup recovery key approved as alternatives after owner verification and online enrollment (D-C7.2). | Test device loss, offline expiry, shop isolation, account persistence and recovery. |
| D-D · Money, baki and cashbook (§§3, 5) | 1. Per-line rounding to the nearest poisha with ties away from zero approved (D-D1.1). Extra confirmation for unusually large amounts and quantities approved (D-D1.2). Owner-adjustable thresholds of ৳1,00,000 or 1,000 units by default approved (D-D1.3). 2. Free items and entirely free sales with confirmation and a recorded reason approved (D-D2.1). Positive manual amounts and guidance for correcting invalid entries approved (D-D2.2). 3. Split payments with optional baki approved (D-D3). 4. Today or an earlier effective date for opening balances approved (D-D4.1). Optional due dates for opening debts approved (D-D4.2). One active opening balance per customer per shop with linked corrections approved (D-D4.3). 5. Warning and confirmation before recording an excess repayment as an advance approved (D-D5). 6. Earliest due date first with manual debt selection approved (D-D6.1). Overdue status from the next shop-local calendar day for the unpaid portion approved (D-D6.2). 7. Confirmed choice of refund or customer advance for repayments on reversed credit sales approved (D-D7). 8. Correction-day history and corrected original-day sales totals approved (D-D8). 9. Previous closing cash suggested for confirmation or correction approved (D-D9.1). Separate recording of cash discrepancies with a required reason approved (D-D9.2). Owner-only resolution of competing cash openings approved (D-D9.3). 10. Amount-weighted average repayment time approved (D-D10.1). Overdue frequency including late settlements and currently overdue debts approved (D-D10.2). Inclusion of paid installments on unsettled debts approved (D-D10.3). 11. Optional cash received with automatic change at checkout and on receipts approved (D-D11). | Reconcile the §3.2 example after undoing the ৳130 sale with ৳50 already paid. Repeat with two phones. |
| D-E · Inventory (§§3, 5, 8) | 1. Predefined and custom product units approved (D-E1.1). Unit-based precision suggestions and per-product settings from 0 to 3 decimal places approved (D-E1.2). Standard and product-specific conversions approved (D-E1.3). 2. Optional opening stock with a separate uncounted state approved (D-E2.1). Physical counts and signed adjustments with a required reason approved (D-E2.2). Categorized inventory losses with a separate report and deduction from estimated operating profit approved (D-E2.3). 3. Warning and explicit confirmation for negative stock at checkout approved (D-E3.1). Preserve both offline sales and require owner review of the resulting shortage approved (D-E3.2). Provisional shortfall costing at the last known weighted average approved (D-E3.3). 4. Dedicated full and partial customer returns approved (D-E4.1). Per-line resellable and damaged quantities with automatic stock and loss entries approved (D-E4.2). Original-sale baki reduction followed by a confirmed refund or customer advance approved (D-E4.3). 5. Hybrid low-stock alerts approved (D-E5). 6. Shop-wide supplier lead time with optional product overrides approved (D-E6.1). Shop-wide ordering interval with optional product overrides approved (D-E6.2). Configurable percentage of forecast demand approved for the safety margin (D-E6.3). Per-product individual or whole-pack purchases with optional minimum quantities approved (D-E6.4). | Test simultaneous counts and sales, fractional quantities and empty history. Apply one low-stock definition across Home, Stock and Ask. |
| D-F · Sync and recovery (§§6, 10) | 1. One shared push endpoint for complete business operations approved (D-F1). 2. Identical retries have one effect. Reject changed content under an accepted ID and retain both versions for owner review (D-F2 approved). 3. Continue automatic retries with increasing delays, notice after five consecutive failures and manual retry approved (D-F3). Preserve dependencies and resume complete pages in commit order. 4. Preserve pending edits, merge independent changes and require owner resolution of disputed fields (D-F4 approved). 5. Automatic resolution of equivalent reversals and owner review of competing repayments, conflicting returns and uncertain cases approved (D-F5). 6. Deletion markers until all active devices acknowledge or 90 days elapse, with full resync for missed deletions approved (D-F6). 7. Daily encrypted backups in separate server-managed storage with 30-day retention and optional owner-selected encrypted exports approved (D-F7). 8. Selective recovery and coordinated full restore with a safety backup, confirmation and protection for unsent work approved (D-F8). 9. Automatic chronological cost reconciliation for reliable movement times, owner review of uncertain order and linked adjustments approved (D-F9). | Exercise late commits, crash before acknowledgment, duplicate effects, rejected writes and coordinated restoration on the release build. |
| D-G · Data (§§4–6) | 1. Multiple independent shops per owner account and exactly one owner per shop approved (D-G1). Transaction attribution to the confirming operator is settled by D-C2.10. 2. Unique customer IDs, optional nicknames, phone numbers and identification notes, and explicit selection among matches approved (D-G2). 3. Original sale details, stable line IDs, product references and links to corrections approved (D-G3). 4. Units and thresholds follow D-E1, D-D1.3 and D-E5. Shop-wide default safety percentage with optional product overrides approved (D-G4). 5. Configurable shop-local business-day cutoff with a midnight default and preserved event times approved (D-G5). 6. Generated simple Room migrations, manual complex changes and versioned server SQL with index and constraint checks approved (D-G6). 7. Read-only selling-price history with operator, time and optional reason approved (D-G7). 8. Editable shop profile and individual receipt visibility controls approved (D-G8). | Check each workflow against the ER diagram, local schema, server schema, API contract and shared fixtures. |
| D-H · Interface and questions (§§7, 10, 16.3) | 1. Shared Material Design 3 theme with rounded cards, subtle depth and accessible bilingual onboarding approved (D-H1). 2. Eight queries and confirmed form entry for typed sale, credit and repayment requests approved (D-H2). 3. Shop-specific reporting weeks starting on Saturday by default approved (D-H3). 4. Operator-selected reply mode and independent digit script approved (D-H4). 5. Spelling, transliteration and approximate matching with clarification for uncertainty approved (D-H5). 6. Comparative language evaluation and separate robustness tests approved (D-H6). 7. Protected customer ledger with large text and authenticated exit approved (D-H7). 8. Encrypted local drafts with authenticated resume or discard and duplicate prevention approved (D-H8). | Include a usable Ask screen, all translated answers and tests for unsupported input. Settle intents before independent authors begin. |
| D-I · Forecast and trends (§§8, 16.4) | 1. Minimum 14 observed days, 3 distinct selling days and a 30-day stockout outlook approved (D-I1). 2. Separate treatment of zero sales, gaps, stockouts, returns, corrections, late changes and discontinued products approved (D-I2). 3. Eight forecasting methods, documented initialization and development-only tuning approved (D-I3). 4. Separate daily and seven-day schedules, expanding history, MAE and MASE, equal product weighting and a separate volume-weighted view approved (D-I4). 5. Matched replenishment simulations and excess above actual coverage demand plus safety allowance approved (D-I5). 6. Weighted development ranking with unmet demand, memory and execution time as ordered tie-breaks approved (D-I6). 7. Independent speed and direction labels, quartiles, ±15% boundaries and history, unit and availability checks approved (D-I7). | Start with 14 days. Keep development forecasts entirely before the reserved final 28 days (§16.4). |
| D-J · Cart suggestions (§§9, 16.5) | 1. Shop-specific 90-day history with one basket per completed sale and full exclusion above 30 distinct products approved (D-J1). 2. Five inclusive minimums for each suggested pair approved (D-J2). 3. Whole-cart confidence with a 30-day half-life, deterministic tie-breaks and three-way evaluation approved (D-J3). 4. Up to three confirmed in-stock suggestions with single-tap actions, sale-specific dismissals and sparse-history handling approved (D-J4). 5. Hidden-basket evaluation at 1, 3 and 5, empty predictions as misses and separate live acceptance per displayed product per sale approved (D-J5). | Compare all three rankings on the same eligible baskets (D-J3). Separate offline hits from observed acceptance. |
| D-K · Benchmarks (§§4, 12, 16) | 1. Android 8.0 minimum, physical benchmark phones with documented alternatives and a separate API 26 compatibility run approved (D-K1). 2. Four synthetic shop sizes, three sync queue lengths and failure recovery tests approved (D-K2). 3. Five warmups, 30 measured trials and the low-end P95 targets in §16.2 approved (D-K3). 4. Documentation review and installed comparisons of five competitors with task and resource measurements approved (D-K4). | Record actual devices, conditions and raw measurements. Keep unavailable tests visible. |
| D-L · Research participation (§§16–17, 20) | 1. Synthetic and licensed public datasets for sales research without pilot shop data approved (D-L1). 2. Fictional shop tasks and bilingual usability measures with 5–10 volunteers approved (D-L2). 3. Three independent writers and two reviewers, random 20% second labeling and sealed custody by one reviewer approved (D-L3). 4. Bilingual consent, private records, withdrawal before publication and separate confirmation for sharing approved (D-L4). 5. Selective publication, 12-month raw research data retention after v1.0.0 and documented substitutes approved (D-L5). | Obtain institutional determination before applicable collection. Verify consent and dataset hashes. Verify public dataset licenses and reproduce synthetic fixtures. |
| D-M · Release (§§19–22) | 1. HISAB / হিসাব with Android application ID `io.github.mayerdoacoder.hisab` approved (D-M1). 2. MIT software license and CC BY 4.0 for approved original datasets, with separate third-party terms, approved (D-M2). 3. Managed hosting and PostgreSQL, private signing, GitHub Releases and public and private support channels approved (D-M3). 4. Zero spending and research-first publication approved (D-M4). 5. KUET CSE 3200 report and independent SoftwareX manuscript approved (D-M5). Confirm credits and dates before use. | Check naming, rights, current journal rules and costs. Supply real approvals, measurements, screenshots, diagrams, release identifiers and credits only when available. |

### 21.1 Dependencies before implementation

- **P02–P04** allow a fictional preview before enrollment. For the working application, establish working builds before CI, online shop registration and device enrollment before business use, and schema checks from the first Room tables. Test the local commit and outbox together before connecting business features.
- **P05–P08** establish customer selection, credit storage, payment methods, the cashbook and costed stock on both platforms before checkout. Verify linked reversals locally and through sync.
- **P10–P13** prepare synthetic and licensed public sales datasets and reserve test records before development access. Test Ask through its screen, verify translated answers and expose reorder settings. If yesterday is the last complete day, the first forecast must include today.
- **P14–P16** separate development measurements from the frozen evaluation. Independent writers supply held-out text. Freeze model settings before disclosure and verify the signed build and archive before writing the manuscript.

### 21.2 Historical inconsistencies

Appendix D has a broken passage at §3.11, repeated headings, a truncated vocabulary claim at §6.2 and conflicting Ramadan multipliers. Its §3.7.1 sequence ends in LOW. In LOW, MED, HIGH order, the five observed transitions give counts `[[0,0,0],[1,2,1],[0,1,0]]`. Adding one per cell and normalizing the LOW row gives equal probabilities of 1/3. The example cannot support a 50% MED prediction. Neither multiplier is validated.

Appendix D puts the sync queue insert inside the transaction in §3.4.2 and after commit in §3.6.1. Its §6.2 describes last-write-wins, whereas A §12 rejects stale edits. The local password hash is described as both replaced and outstanding. The §4.5 QA table lists 29 pending manual checks and four passed static checks. Keep these as historical claims. See §15.1 for citation issues.

## 22. Release and publication checklist

**Publish the research at $0 (D-M4).** Use [GitHub Pages](https://docs.github.com/en/pages/getting-started-with-github-pages/what-is-github-pages) from the public repository for a static project page with a walkthrough, reproducibility instructions, service status and links to [GitHub Releases](https://docs.github.com/en/repositories/releasing-projects-on-github/about-releases) and the archive. Readers must be able to inspect and reproduce the research even if the hosted demo stops. If release checks remain incomplete, label public work as a preview and identify missing evidence. Keep the v1.0.0 requirements below.

Follow [Zenodo’s terms](https://about.zenodo.org/terms/) and [release archiving procedure](https://help.zenodo.org/docs/vcs/archive-software/vcs-upload/). Verify that the archived version corresponds to the public tag and that all intended public artifacts are available. Check attachments separately and link any separately archived research materials. Verify the version DOI before adding it to the project page, citation file and manuscript.

[SoftwareX lists publication fees](https://doaj.org/toc/2352-7110). Check the [publisher’s waiver policy](https://www.elsevier.com/en-gb/about/policies-and-standards/pricing) for the actual author team. Submit only after confirming zero charges in writing. Otherwise keep the manuscript ready and defer submission. Public software archival and journal acceptance are separate milestones. The $0 limit also covers equipment, paid tools, domains, messaging and research services.

**Android signing and distribution (D-M3).** Keep the release signing key and its protected recovery copy private, outside the repository and public archives. Restrict signing access and keep signing credentials separate from the app’s device encryption keys. Verify the final APK signature and record its signing certificate fingerprint. Compute the SHA-256 checksum after signing. Test the exact release APK before publication.

Publish the versioned signed APK, its SHA-256 checksum, release notes and public installation instructions through GitHub Releases. Include verification steps, supported Android versions, first enrollment, available backend access, upgrade guidance, limitations and a link to the self-hosting guide. Confirm the downloaded file matches the verified build. Google Play deployment remains outside v1. The permanent research archive is a separate deliverable under D-M4.

**Support (D-M3).** Direct general questions and reproducible, non-sensitive bug reports to GitHub Issues. In SECURITY.md provide a working private channel for vulnerability reports. Verify the route before distribution. Tell users to omit customer data, shop records, tokens, credentials and private logs from public reports. Document who maintains the release, how to report service outages and how to recover or self-host if the hosted endpoint becomes unavailable. State the actual support period without promising continuous service.

Before distribution, verify both localized names and the release application ID against §4 (D-M1). Record the naming and availability checks from §19 and confirm that the signed artifact and GitHub release documentation use the approved ID.

Before release, verify the final package against §17 (D-L4–5, D-M2). Include the MIT software license, CC BY 4.0 notices for approved original datasets and separate third-party notices. Check withdrawal requests and explicit permission for contributed language material. Include only aggregate usability results. Exclude private research files, consent records and identity lookups from the repository and archive. Record the v1.0.0 release date and the corresponding raw research data deletion deadline privately.

Before claiming research-release status, all PRD §34 conditions must be satisfied: fully offline core workflows, synchronization survives defined failures, zero lost confirmed transactions in tests, evaluated Bangla/Banglish, comparative forecasting and suggestions, device benchmarking, validated security, automated tests, clean builds, reproducible scripts, versioned public source and permanent archive. Include code/license, README, architecture/data/API docs, installation/build instructions, dependencies, sample/synthetic data, benchmarks, experiment configuration, permitted results under D-L5, SECURITY.md, CONTRIBUTING.md, CHANGELOG.md, CITATION.cff, tagged release and permanent archive. Verify backup/restore on actual release build. Document unresolved limitations and pilot scope.

**Before tagging v1.0.0 (D-M5).** Check the [SoftwareX submission instructions](https://www.sciencedirect.com/journal/softwarex/publish/guide-for-authors) against the repository. The guide calls for a public GitHub link in the manuscript metadata, a `README.md` with setup and usage instructions, `LICENSE.txt` and source under `src/`. The working tree in §4 uses `android/`, `server/` and `LICENSE`. If the guide still requires this layout, prepare a reproducible submission tree from the same revision with the required paths and unchanged MIT terms. Verify source correspondence, builds and tests, and record the exact public revision alongside the archived release. Keep private data and credentials out of both.

**SoftwareX is the primary target (D-M5, owner clarification on 20 December 2026).** Plan the build and evaluation around the research gap, novelty, reusable software and measured contributions. SoftwareX pairs a short paper with an open-source distribution and emphasizes research relevance and reuse. Maintain one set of verified results with the build, dataset version and test conditions for each claim. Reuse the evidence if a course report is needed. [SoftwareX aims and scope](https://www.sciencedirect.com/journal/softwarex/about/aims-and-scope)

- **KUET CSE 3200 — System Development Project.** If the course requires a report, adapt the relevant evidence to its format and schedule. Identify unfinished work as of the course deadline.
- **SoftwareX.** After evaluation and archival of v1.0.0, use the journal’s Original Software Publication template [R20]. The reviewed guide limits the article to six figures and 4,000 words. Count the abstract, body, captions and footnotes. Exclude the title, author names, affiliations, references and metadata tables. Recheck these limits and declare applicable generative AI assistance in manuscript preparation. Lead with the research gap and what HISAB adds relative to prior work. Explain the architecture, include a worked example and show how researchers can reproduce the evaluation and reuse the software. Cover measured results, limitations, code and data availability, credits, funding, conflicts, ethics and references. Cite the verified version DOI. Apply D-M4 before submitting and track editorial outcomes separately.

**Details awaiting confirmation.** Keep student names and rolls, the supervisor’s name and designation, manuscript authors and order, contributions, affiliations and actual submission dates pending until confirmed for each deliverable. Use student rolls only in the required course materials. Confirm public credits before publishing the relevant artifact. Appendix D's two author placeholders establish no team size or authorship for this build. Record approvals, identifiers, dates and outcomes only when supported by evidence.

**Conclusion:** Hisab's value is an accessible, reliable shop workflow with lightweight local intelligence. Existing products already address many of its intended functions; a credible contribution will be established by reproducible engineering, independent language data, fair baseline comparisons, failure testing and low-end device/user evidence. This document is the complete consolidated specification and research *plan* for the four supplied sources, augmented with a scoped online literature and market review. It is not the completed empirical research or an exhaustive review of all literature.

---

# Original source archive (Appendices A–D)

The four files are embedded verbatim below so that every original requirement, formula, diagram, table, planning step, historical implementation claim and bibliographic entry is retained. The source content is not automatically ratified by its inclusion. Section numbering inside each original file is independent of this master document. Appendix D is enclosed in a longer Markdown fence to preserve the original text despite its unmatched triple-backtick delimiter. The exact embedded source bytes can be extracted between the `BEGIN ORIGINAL` and `END ORIGINAL` marker lines (excluding the outer fence for Appendix D and any separator after the original bytes).

| Appendix | Original file | SHA-256 of original bytes |
|---|---|---|
| A | `PRD.md` | `4595d852cc6815271d66603b73126b9b36dd8d258d5904025b8fce0063210f93` |
| B | `PHASE_GUIDE.md` | `03fbb201f3e06831527d5e0a99dd153e71c6c931041cfc0ce7058d0592a91581` |
| C | `RESEARCH_PLAN.md` | `b0a0b8e0ddabfb1bf4cb136932750545d4710e70661d847f489cfeaca3652abb` |
| D | `HISAB_Academic_Report_CSE3200.md` | `f3adda4cd9e1aa732ea3d4a43e787f7ee196f785524092bf4754847f1322e427` |

---

# Appendix A — PRD.md

<!-- BEGIN ORIGINAL: PRD.md -->
# Hisab — Product Requirements Document

## 1. Product Definition

**Hisab** is an offline-first, resource-efficient smart retail assistant for small দোকান and micro-retailers in Bangladesh.

The system focuses on four core areas:

1. Daily retail operations.
2. Bangla/Banglish-friendly interaction.
3. Lightweight retail decision support.
4. Reliable operation on low-end Android devices with intermittent internet access.

Hisab is intended to be:

- pilot-ready software for small retailers — usable in real shops, but not claiming the operational maturity (monitoring, disaster recovery, security audit, incident handling) of commercial production software;
- an open-source research-software artifact;
- experimentally evaluated for a SoftwareX submission.

---

# 2. Primary Product Goal

Enable small shopkeepers to reliably manage:

- sales;
- inventory;
- customer baki;
- received payments;
- future stock requirements;

without requiring:

- continuous internet;
- expensive devices;
- large AI models;
- high digital literacy.

---

# 3. Research Goal

Evaluate whether practical smart-retail functionality can be delivered under constrained deployment conditions using:

- offline-first architecture;
- resource-efficient Android implementation;
- Bangla/Banglish interaction;
- lightweight forecasting;
- transparent decision support;
- reproducible software engineering.

Every major research claim must be experimentally validated.

---

# 4. Target Users

## 4.1 Primary User

Small Bangladeshi দোকান owner/operator.

Expected characteristics:

- primarily Android user;
- may use a low-end device;
- may experience intermittent internet;
- commonly communicates in Bangla or Banglish;
- frequently performs transactions while serving customers;
- may currently use notebooks, memory, calculator apps, or simple digital tools.

## 4.2 Secondary User

Authorized shop employee.

## 4.3 Research/Reuse Audience

Hisab is also built to be reusable by:

- researchers studying micro-retail digitization in low-resource settings;
- researchers studying offline-first mobile system design;
- Bangla/Banglish NLP researchers;
- developers evaluating lightweight retail forecasting or recommendation methods.

This does not change the product itself — it means the code, data, and evaluation results are organized so someone outside this project can inspect, reuse, or build on them (see `docs/RESEARCH_PLAN.md` and the `/research` structure in `docs/PHASE_GUIDE.md`).

---

# 5. Core Research Questions

## RQ1 — Offline Reliability

Can Hisab reliably execute and synchronize retail transactions under unavailable or intermittent connectivity without losing or duplicating confirmed transactions?

## RQ2 — Resource Efficiency

Can Hisab perform its essential operations effectively on low-end Android devices with acceptable:

- application size;
- RAM consumption;
- processing latency;
- storage consumption;
- synchronization overhead?

## RQ3 — Bangla/Banglish Interaction

Can lightweight language-processing methods accurately interpret common Bangla, Romanized Bangla, and code-switched retail queries?

## RQ4 — Lightweight Inventory Intelligence

Can lightweight forecasting methods provide useful short-term demand and reorder recommendations without requiring large machine-learning models?

## RQ5 — Complementary Item Suggestion

Can lightweight, on-device co-occurrence methods produce useful and explainable "bought together" suggestions at the point of sale without requiring large machine-learning models or cloud inference?

---

# 6. Core Product Scope

The research release must include:

- product management;
- sales management;
- stock management;
- customer management;
- baki management;
- payment collection;
- full offline operation;
- reliable synchronization;
- bilingual UI (Bangla default, English always available);
- Bangla/Banglish retail querying;
- lightweight forecasting;
- reorder recommendations;
- complementary item suggestions (instant cross-sell);
- security;
- backup/recovery;
- research benchmarking.

---

# 7. Product Management

The system must support:

- adding products;
- editing products;
- searching products;
- deactivating products;
- product aliases;
- selling units;
- purchase price where required;
- selling price;
- current stock (a capability the system supports — see the note below, this is not a Product field).

Current stock is never stored as its own Product field. It is always derived from StockMovement records (see section 9 and `../DECISIONS.md` D020) — as a query, a view, or a cache that is provably kept consistent with the movements.

Minimum product information:

- product ID;
- shop ID;
- primary name;
- optional Bangla/English name;
- aliases;
- unit;
- selling price;
- optional purchase price;
- active status.

---

# 8. Sales Management

The user must be able to:

- create a sale;
- select one or more products;
- specify quantities;
- view calculated totals;
- select cash or baki;
- associate a customer for credit sales;
- see complementary item suggestions after each product is added, and add a suggested item with a single tap (see Section 17);
- confirm the transaction;
- view transaction history;
- reverse/correct mistakes.

A completed sale must generate the required stock movements.

Confirmed financial history must never be silently rewritten.

Reversing a credit sale must, in one atomic operation, reverse the Sale, its StockMovement(s), and its BakiEntry together. A reversal that restores stock without clearing the matching baki (or the reverse) is not a valid state (`../DECISIONS.md` D021).

---

# 9. Inventory Management

Inventory must use a movement-based ledger.

Required stock movement types:

- restock;
- sale;
- return;
- damage/loss;
- manual correction.

Current stock must be derivable from stock movements.

Conceptually:

```text
Current Stock = Σ StockMovement.quantity_delta
```

The system must retain stock history.

---

# 10. Customer and Baki Management

The system must support:

- customer creation;
- new baki entry;
- payment receipt;
- current outstanding balance;
- transaction history;
- optional due date;
- overdue identification;
- transaction correction/reversal.

Baki must use a ledger rather than an independently editable balance.

Conceptually:

```text
Customer Balance = Σ BakiEntry.amount_delta
```

---

# 11. Offline-First Requirements

The following must work without internet:

- product browsing/search;
- product creation/editing;
- sales;
- stock operations;
- customer management;
- baki recording;
- payment recording;
- transaction history;
- supported Ask Hisab queries;
- lightweight forecasting.

A normal transaction must never require the server to respond before it is committed locally.

---

# 12. Synchronization Requirements

When connectivity becomes available, synchronization must operate automatically.

Required properties:

- local-first writes;
- persistent sync queue;
- globally unique event IDs;
- globally unique, client-generated IDs for every syncable entity, not only sync events (`../DECISIONS.md` D018);
- retry support;
- idempotent server processing;
- duplicate prevention;
- resumable synchronization;
- remote-change retrieval;
- synchronization status;
- recovery after interruption.

A confirmed transaction must not disappear because synchronization failed.

Technical synchronization conflicts should not normally be exposed to the shopkeeper — when one must be surfaced (see below), it is shown as a simple message, not technical detail.

**Conflict policy for mutable entities.** Append-only ledger entries (Sale, StockMovement, BakiEntry) are never edited in place, so they cannot conflict with themselves. Mutable entities (Product, Customer, and any future Shop settings) can be edited on two offline devices at once and need an explicit rule: each carries a server-assigned revision and `updated_at`; a client write must include the revision it edited from; a write against a stale revision is rejected rather than silently overwritten. Full policy: `../DECISIONS.md` D017.

---

# 13. Bangla/Banglish and Bilingual UI Requirements

## 13.1 Language Scope

Hisab must support:

- Bangla UI;
- English UI;
- Bangla text;
- Romanized Bangla;
- Bangla-English code switching;
- Bangla digits;
- English digits;
- common Romanized spelling variations;
- product aliases;
- customer-name matching.

## 13.2 Bilingual UI From v1

All user-facing copy — screens, labels, buttons, dialogs, notifications, error messages, onboarding, and Ask Hisab responses — must be implemented in both Bangla and English starting from the first shipped version. Bilingual coverage is not a post-launch localization task.

- Bangla is the default display language.
- English must always be available and switchable at any time, without reinstalling the app or losing data.
- A feature is not considered complete unless every user-facing string it introduces has both a Bangla and an English version.

## 13.3 Safety and Status Outcome Codes

Outcome/status codes used in safety-relevant flows (for example: sync status, transaction validation results, security/authorization failures) must be represented internally as stable, language-neutral identifiers (e.g. `SYNC_CONFLICT`, `AUTH_INVALID`, `DUPLICATE_EVENT`).

- The underlying code must never change based on the active display language.
- Each code must map to a Bangla message and an English message that carry the same safety meaning; translation must not soften, omit, or alter safety-critical content.
- Logs, telemetry, and sync payloads must carry the language-neutral code, never the localized string.

Representative inputs:

```text
rahim er baki koto
রহিমের baki কত
coke stock koto
2 ta coke bikri
কার কার টাকা বাকি
আজকে কত বিক্রি
```

---

# 14. Lightweight Retail Query Engine

The system must provide deterministic business queries for at least:

- current product stock;
- customer baki;
- overdue customers;
- today's sales;
- sales over a defined period;
- low-stock products;
- predicted stockout;
- reorder recommendation.

Example:

```text
Input:
coke stock koto

Result:
Coca-Cola 500 ml — 8 bottles remaining.
```

The underlying database must remain the source of truth.

A cloud LLM must not be required for core operation.

---

# 15. Lightweight Forecasting

The forecasting subsystem must support short-term product-demand estimation.

Required candidate/baseline methods:

- naïve forecast;
- moving average;
- EWMA;
- seasonal naïve when appropriate;
- Croston-family method for intermittent demand.

Optional research candidate:

- Markov-based forecasting.

Large neural forecasting models are outside the required scope.

The forecasting subsystem must handle insufficient-history cases explicitly.

---

# 16. Reorder Recommendation

The reorder subsystem must consider:

- current stock;
- expected demand;
- optional lead time;
- configurable safety margin.

The recommendation must be explainable.

Example:

```text
Suggested purchase: 13 units.

Current stock: 4
Expected demand before next restock: 14
Safety margin: 3
```

---

# 17. Complementary Item Suggestions (Instant Cross-Sell)

## 17.1 Concept

When a customer buys one item, Hisab must be able to instantly suggest other items that are commonly bought together with it, so the shopkeeper can offer them before the sale is confirmed.

Example:

```text
Customer buys: Biryani

Suggested: Coca-Cola 500 ml
Also bought together: Borhani, Salad
```

## 17.2 Functional Requirements

The system must:

- track which products are purchased together within the same sale;
- compute a ranked list of complementary items for a given product (or set of products already added to the current sale);
- surface this suggestion during the New Sale flow, immediately after a product is added, before the sale is confirmed;
- allow the shopkeeper to add a suggested item to the sale with a single tap, or dismiss it;
- update suggestions as more items are added to the same sale (the suggestion basis is the current cart, not just the first item);
- work fully offline, using only data already stored on the device;
- degrade gracefully when there is insufficient co-purchase history for a product (show no suggestion rather than a low-confidence guess).

## 17.3 Method

Suggestions must be produced with a lightweight, explainable, deterministic method — no cloud LLM and no large machine-learning model is required.

Acceptable baseline approaches:

- co-occurrence counting between products across historical `SaleItem` records within the same `Sale`;
- simple association-rule scoring (e.g. support/confidence/lift) over that co-occurrence data;
- frequency-ranked "bought together" lists per product, optionally time-decayed so recent buying patterns matter more than old ones.

The underlying `Sale`/`SaleItem` records (see Section 8 and Section 24) are the source of truth; no separate mutable suggestion state may override them. An optional precomputed association cache may be maintained for performance, but it must be derivable from and kept consistent with the sale history.

## 17.4 Explainability

Every suggestion must be traceable to the data that produced it, e.g. "bought together in 62% of Biryani sales in the last 90 days." The shopkeeper-facing copy may be simpler, but the underlying reasoning must be inspectable for debugging and research evaluation.

## 17.5 Non-Goals for This Feature

Does not require:

- personalized suggestions keyed to an individual customer's purchase history;
- cross-shop or global suggestion data;
- deep-learning-based recommendation models;
- real-time server-side computation (must work offline, on-device).

---

# 18. Low-Resource Requirements

The implementation must be explicitly optimized for constrained Android devices.

The following must be measured:

- release application size;
- installed size;
- cold-start latency;
- warm-start latency;
- idle RAM;
- peak RAM;
- transaction-save latency;
- database-query latency;
- language-query latency;
- forecasting latency;
- complementary-suggestion latency;
- synchronization bandwidth.

At least one low-end Android device class must be included in evaluation. "Low-end Android device class" must be a specific, reproducible definition, not a vague label — at minimum: device model, Android version, RAM, SoC, storage, and screen characteristics if relevant. This definition, and the app's minSdk, are chosen from research into real target-user devices and then frozen (`../DECISIONS.md` D022) — not guessed. Frozen choice: Tecno Spark Go 2, 3 GB RAM + 64 GB eMMC 5.1, Unisoc T7250, Android 15, 6.67" 720 × 1600 (`../DECISIONS.md` D028).

No performance claim should be made without measurement.

---

# 19. Security Requirements

Baseline: a mobile security review mapped to OWASP MASVS categories — storage, cryptography, authentication, network, platform interaction, code, resilience, privacy. (Do not label anything "MASVS Level 1/2" — OWASP's current MASVS removed that verification-level model.)

## 19.1 Authentication

The backend always derives which shop a request belongs to from the authenticated session (the logged-in user's shop membership). It never trusts a shop_id supplied by the client in a request body or query string. This applies from the first backend endpoint, not only once full security hardening happens (`../DECISIONS.md` D015).

Required:

- secure authentication;
- secure session lifecycle;
- optional biometric/app PIN lock;
- local application locking.

## 19.2 Device Security

Required:

- Android Keystore for sensitive key/token material;
- protected application storage;
- no reusable private API secrets embedded in the application.

## 19.3 Network Security

Required:

- HTTPS;
- authenticated API requests;
- request validation;
- authorization checks.

## 19.4 Backend Security

Required:

- shop/tenant isolation;
- least-privilege access;
- rate limiting where appropriate;
- secure password hashing;
- protected administrative functionality;
- security-relevant audit logging.

## 19.5 Privacy

Do not require:

- NID;
- facial recognition;
- global customer identity;
- global customer blacklist;
- unnecessary contact-book access.

Research datasets must use synthetic or appropriately anonymized information unless ethical approval and consent permit otherwise.

---

# 20. Backup and Recovery

Backup and synchronization are different guarantees. Sync propagates every change — including an accidental deletion — to every device. A real backup must allow restoring shop data to an earlier point in time, independent of what has already synced (`../DECISIONS.md` D024).

The system must support:

- durable local storage;
- safe database migrations;
- recovery after process termination;
- recovery after interrupted synchronization;
- backup;
- restore testing — confirming a restore actually returns data to a specific prior point in time, not just that a backup file exists;
- encrypted backup where external storage/cloud storage is involved.

---

# 21. UX Requirements

Hisab must prioritize:

- speed;
- simplicity;
- one-handed operation;
- confidence;
- recoverability.

Primary navigation:

- Home
- Sales
- Baki
- Stock
- More

Home should expose:

- today's sales;
- outstanding baki;
- low-stock summary;
- quick actions.

Primary quick actions:

- New Sale
- Add Baki
- Receive Payment
- Add Stock

Required UX behaviors:

- minimal taps for common tasks;
- large touch targets;
- automatic numeric keyboard for amount entry;
- immediate local save acknowledgement;
- visible offline status;
- visible sync status;
- simple language;
- understandable error messages;
- clear transaction correction/reversal;
- non-intrusive complementary item suggestions during New Sale (single-tap add or dismiss, never blocking checkout).

## Typography

Hisab must use exactly two font families for all user-facing text:

- **Noto Sans Bengali** — all Bangla text.
- **Merriweather** — all English text.

Rules:

- No other font family may be introduced without explicit approval.
- These fonts apply globally: every screen, every UI state (loading, empty, error, disabled, success, offline), and any labels rendered on maps or other embedded/third-party views.
- When content mixes Bangla and English (e.g. a Bangla sentence containing an English product name), each script segment must render in its own correct font rather than the whole string falling back to one font.

---

# 22. Android Technical Requirements

Recommended production stack:

- Kotlin;
- Jetpack Compose;
- Room;
- WorkManager;
- DataStore;
- Android Keystore;
- OkHttp/Retrofit or equivalent;
- kotlinx.serialization;
- AndroidX per-app language support (`AppCompatDelegate`, backed by `LocaleManager` on supported Android versions) for Bangla/English switching — not a custom language-state mechanism (`../DECISIONS.md` D014);
- bundled font assets: Noto Sans Bengali (Bangla) and Merriweather (English) — no other font family without approval.

Dependencies must be kept deliberately minimal.

minSdk = 26 (Android 8.0), compileSdk = targetSdk = 36 (Android 16). Chosen from research into real target-user devices, then frozen permanently (`../DECISIONS.md` D022, D025, D028) — not picked by guesswork. `targetSdk` still rises when Google Play requires it; `minSdk` does not change.

Room database schemas are exported, versioned, and committed to the repository from the first schema onward; every schema change has a migration and a migration test in CI. Destructive migrations are never used against production user data.

---

# 23. Backend Technical Requirements

Recommended stack:

- TypeScript;
- Fastify;
- PostgreSQL.

Architecture:

**Modular monolith**

Core modules:

- auth;
- shops;
- products;
- customers;
- sales;
- inventory;
- baki;
- sync.

Microservices are not required.

---

# 24. Minimum Domain Model

Value-type conventions used throughout this model (full reasoning: `../DECISIONS.md` D019):

- **Money** fields are integers in the smallest currency unit (poisha for BDT). Never floating-point.
- **Quantity** fields are integers scaled by 1000 (3 decimal places): 0.5 kg = 500, 3 pieces = 3000. Never floating-point.
- **id** fields on every entity below (except SyncOutbox/SyncMetadata, which have their own identity fields) are globally unique and generated on the device at creation time — the same ID is used locally and on the server (`../DECISIONS.md` D018).
- Mutable entities (Product, Customer) carry `revision` and `updated_at` for conflict detection, and `deleted_at` for tombstoned deletes (`../DECISIONS.md` D017). Append-only ledger entities (Sale, SaleItem, StockMovement, BakiEntry) do not need these — they are never edited in place.
- Transaction-producing entities (Sale, StockMovement, BakiEntry) record `occurred_at` (when it actually happened, set by the device) separately from `server_received_at` (when the backend processed the sync event) (`../DECISIONS.md` D019).

## Shop

- id
- name
- currency (default `"BDT"`)
- timezone
- created_at

## User

- id
- shop_id
- role
- email
- password_hash

## Product

- id
- shop_id
- name
- aliases
- unit
- purchase_price (money)
- selling_price (money)
- active
- revision
- updated_at
- deleted_at (nullable)

## Customer

- id
- shop_id
- name
- phone_optional
- revision
- updated_at
- deleted_at (nullable)

## Sale

- id
- shop_id
- occurred_at
- server_received_at
- total (money)

## SaleItem

- sale_id
- product_id
- quantity (quantity)
- unit_price (money)

## StockMovement

- id
- product_id
- movement_type
- quantity_delta (quantity)
- source_reference
- occurred_at
- server_received_at

## BakiEntry

- id
- customer_id
- amount_delta (money)
- type
- reference
- due_date_optional
- occurred_at
- server_received_at

## SyncOutbox

- event_id
- entity_type
- entity_id
- operation
- payload
- base_revision (for updates/deletes of mutable entities; see D017)
- client_timestamp
- status
- retry_count

## SyncMetadata

- device_id
- last_server_cursor

---

# 25. Synchronization Architecture

Hisab must use an outbox-based synchronization approach.

Conceptual workflow:

```text
Business transaction
        ↓
Local database transaction
        ├── domain changes
        └── SyncOutbox event
        ↓
UI immediately updated
        ↓
WorkManager
        ↓
Backend
        ↓
Idempotent event processing
        ↓
Acknowledgement
        ↓
Local event marked synchronized
```

Remote changes should be retrieved using a server revision/cursor mechanism or an equivalently deterministic approach.

---

# 26. Testing Requirements

## Unit Testing

Required for:

- stock calculations;
- baki calculations;
- sale calculations;
- reversals;
- language normalization;
- intent parsing;
- forecasting algorithms;
- co-occurrence/association scoring for complementary item suggestions.

## Integration Testing

Required for:

- sale → stock movement;
- credit sale → baki entry;
- payment → baki update;
- local transaction → outbox;
- sync;
- server idempotency;
- sale item added → complementary suggestion updated.

## Failure Testing

Required for:

- unavailable network;
- network timeout;
- repeated request;
- application termination;
- phone restart;
- interrupted synchronization;
- database migration.

---

# 27. Research Evaluation — Offline/Sync

Test at minimum:

- full offline operation;
- unstable connectivity;
- timeout;
- duplicate upload;
- app termination;
- device restart;
- server downtime;
- interrupted synchronization;
- large queued event batches;
- two-device scenarios.

Measure:

- confirmed transactions lost;
- duplicate transactions;
- convergence success;
- convergence time;
- synchronization traffic.

Primary correctness target:

**0 lost confirmed transactions.**

---

# 28. Research Evaluation — Resource Efficiency

Benchmark at minimum:

- low-end Android: Tecno Spark Go 2, 3 GB + 64 GB, Unisoc T7250, Android 15 (`../DECISIONS.md` D022, D028);
- mid-range Android;
- reference/modern Android.

Measure:

- application size;
- installed size;
- startup latency;
- RAM;
- local-write latency;
- database-query latency;
- language-processing latency;
- forecast latency;
- complementary-suggestion latency;
- synchronization bandwidth.

---

# 29. Research Evaluation — Bangla/Banglish

Create a dedicated retail-language benchmark.

Include:

- Bangla;
- Romanized Bangla;
- mixed Bangla-English;
- spelling variants;
- Bangla digits;
- English digits;
- product names;
- customer names.

Measure:

- intent accuracy;
- entity extraction;
- amount extraction;
- product matching;
- end-to-end task success;
- latency;
- language-component storage footprint.

---

# 30. Research Evaluation — Forecasting

Evaluation must be chronological.

Use walk-forward validation.

Compare at minimum:

- naïve;
- moving average;
- EWMA;
- seasonal naïve where appropriate;
- Croston-family approach;
- optional Markov method.

Evaluate (exact metric definitions frozen in `RESEARCH_PLAN.md` before experiments run — "forecast error" alone is not specific enough):

- forecast error;
- stockout consequences;
- overstock consequences;
- computation latency;
- algorithm state/model size.

The final algorithm must be selected based on useful trade-offs rather than sophistication.

---

# 31. Research Evaluation — Complementary Item Suggestions

Use held-out evaluation: withhold a chronological slice of sale history and measure whether the co-occurrence method suggests items that were actually added in that held-out data.

Compare at minimum:

- frequency-ranked "bought together" baseline;
- association-rule scoring (support/confidence/lift);
- optional time-decayed variant.

Measure:

- suggestion precision/recall against held-out sales;
- hit rate (suggested item was accepted by the shopkeeper);
- acceptance rate in real/simulated usage;
- computation latency;
- storage footprint of the association data/cache.

The final method must be selected based on usefulness and explainability, not sophistication.

---

# 32. Research Reproducibility

The public research release must include:

- source code;
- open-source license;
- README;
- architecture documentation;
- database documentation;
- API documentation;
- installation instructions;
- build instructions;
- dependency versions;
- automated tests;
- synthetic/sample data;
- benchmark scripts;
- experiment configuration;
- experimental results;
- SECURITY.md;
- CONTRIBUTING.md;
- CHANGELOG.md;
- CITATION.cff;
- tagged release;
- permanent archived release.

---

# 33. Explicit Non-Goals

The initial SoftwareX-oriented research release does not require:

- OCR;
- handwritten OCR;
- SMS;
- USSD;
- cloud LLM chatbot;
- facial recognition;
- global customer blacklist;
- cross-shop customer reputation;
- deep-learning forecasting;
- deep-learning-based product recommendation;
- personalized/customer-specific cross-sell suggestions;
- advanced ERP;
- full accounting system;
- multi-branch enterprise management;
- payment-gateway integration;
- blockchain.

---

# 34. Research Release Definition of Done

Hisab reaches research-release status only when:

- core retail workflows work fully offline;
- synchronization survives tested failures;
- no confirmed transaction is lost in defined reliability tests;
- Bangla/Banglish processing is quantitatively evaluated;
- forecasting is compared against baselines;
- complementary item suggestions are evaluated against a co-occurrence baseline;
- resource consumption is benchmarked;
- security requirements are validated;
- automated tests pass;
- clean-machine build instructions work;
- benchmark scripts reproduce reported results;
- source code is publicly versioned;
- the release is permanently archived.
<!-- END ORIGINAL: PRD.md -->


---

# Appendix B — PHASE_GUIDE.md

<!-- BEGIN ORIGINAL: PHASE_GUIDE.md -->
# Hisab — Build Plan

This is a step-by-step checklist. Each step is small on purpose — build it, check it, then move to the next one. Don't move on until a step actually works; that's easier than debugging five steps at once later.

You don't have to follow the order exactly. If it makes sense to jump ahead or come back, that's fine — just don't skip the checks.

For each feature (Product, Sale, Baki, ...), Android and backend steps sit next to each other, so you build and check both sides together instead of one going first and the other catching up later.

Full requirements: `PRD.md`. Why things are done a certain way: `../DECISIONS.md`.

Step numbers are continuous across the whole plan (Step 1, Step 2, ...), grouped under M0–M9. A milestone (M0, M1, ...) is done when every step in it is checked off.

---

# M0 — Setup

The goal of M0 is a working skeleton on both sides, including a few things that are much cheaper to build now than to add later: Bangla-first language support, basic login, and the real sync system.

## Step 1 — Create the repo folders

```text
hisab/
├── android/
├── server/
├── research/
├── docs/            (already exists)
├── scripts/
├── .github/
├── README.md        (already exists)
├── LICENSE          (already exists)
├── CONTRIBUTING.md
└── CHANGELOG.md
```

Check: every folder exists, nothing else changed.

## Step 2 — Create empty backend module folders

```text
server/src/modules/
  auth/
  shops/
  products/
  customers/
  sales/
  inventory/
  baki/
  sync/
```

No code inside yet — just the folders. Check: the server project still builds with these empty folders in place.

## Step 3 — Set up Git, formatting, and linting

Standard config for both Android and the server. Check: running the formatter/linter locally doesn't error out.

## Step 4 — Set up CI

```text
Android compile
Android unit tests
Server compile
Server unit tests
Lint
```

Check: a CI run passes on this near-empty codebase.

## Step 5 — Write down the money/quantity/currency/time rules

Don't decide this while building a feature later — decide it now, once, and write it in `PRD.md` section 24 and `../DECISIONS.md` D019 (already done — this step is about making sure everyone building against these docs has actually read it):

- Money: integer in the smallest unit (poisha), never a decimal/float.
- Quantity: integer × 1000 (3 decimal places), never a decimal/float.
- Currency: a `currency` field, `"BDT"` for now.
- Time: `occurred_at` (when it really happened) separate from `server_received_at` (when the backend saw it); a `timezone` field on Shop.

Check: you can explain these four rules from memory before Step 6.

## Step 6 — Write down the ID and conflict rules

- Every entity that can be created offline gets its own globally unique ID, made on the device, used forever (locally and on the server) — not just sync events.
- Product and Customer (the only entities anyone edits in place) get a `revision`, `updated_at`, and `deleted_at`.

Full reasoning: `../DECISIONS.md` D017, D018. Check: you can explain why Sale/StockMovement/BakiEntry don't need a revision but Product/Customer do.

## Step 7 — Write down the layering rule

Keep it small. Three folders on Android, two on the server:

```text
Android                          Server
  ui/      screens              domain/          the same rules, same words
  domain/  the rules            modules/<name>/  routes + database for one feature
  data/    database + network
```

One shape for a concept, used end to end. If the Room entity, the JSON on the wire, and the Postgres row hold the same fields, use the same shape — no mapper. Write a mapper the day two of them actually differ, at that one boundary only.

Full reasoning: `../DECISIONS.md` D026 (which replaces D023's longer mapper chain — that was more structure than an MVP needs).

Check: you can name the three Android folders and say what goes in each, without looking.

## Step 8 — Add Bangla and English string resources

Bangla resource file is the default; English is the alternate. Full detail: `LOCALIZATION.md`. Check: a string added in Bangla only, with no English version, is visibly a problem (even if nothing enforces it yet — that's Step 10).

## Step 9 — Add language switching

Use AndroidX per-app language APIs (`AppCompatDelegate` / `LocaleManager`) — not a custom mechanism (`../DECISIONS.md` D014). Check: you can switch the app from Bangla to English and back, and it remembers the choice after restarting the app.

## Step 10 — Add the localization-completeness CI check

Fail the build if a string key exists in one language file but not the other. Check: add a string in Bangla only, on purpose, and confirm CI fails; then add the English version and confirm CI passes again.

## Step 11 — Build the login endpoint

Minimal auth: a login that issues a session token. A User is linked to a Shop. Check: logging in with valid credentials returns a token; logging in with bad credentials doesn't.

## Step 12 — Require a valid token on every endpoint, and derive shop_id from it

No endpoint should read shop_id from the request body or query string — it always comes from the token (`../DECISIONS.md` D015). Check: a request with no token is rejected; a request with a token for Shop A can't be made to act on Shop B's data by changing a parameter.

## Step 13 — Create the SyncOutbox and SyncMetadata tables

Fields: `DATA_MODEL.md`. Check: the tables exist locally on Android; nothing writes to them yet.

## Step 14 — Define the sync event shape

One envelope used for every push: event_id, entity_type, entity_id, operation, payload, base_revision (for edits/deletes), client timestamp. Check: you can describe this shape without looking it up.

## Step 15 — Build the push endpoint

Accepts a batch of events. Checks each event_id against a processed-event log so the same event is never applied twice. Check: pushing the same event twice has the same effect as pushing it once.

## Step 16 — Build the pull endpoint

```text
GET /sync/changes?after=<cursor>
```

Returns changes since the given cursor, plus a new cursor. Check: calling it with no cursor returns everything; calling it again with the returned cursor returns nothing new (until something changes).

## Step 17 — Add the conflict check

A push that edits Product or Customer with a stale `base_revision` is rejected with `REVISION_CONFLICT`, not silently applied. Check: edit the same (test) record twice with the same base revision — the second one is rejected.

## Step 18 — Research target devices and freeze minSdk

Look into what Android versions, RAM, and chipsets are common among small-shop owners in Bangladesh. Pick and write down: minSdk, and one specific low-end reference device (model, Android version, RAM, SoC, storage). Full reasoning: `../DECISIONS.md` D022. Result: `../DECISIONS.md` D028 — minSdk 26 frozen permanently; reference device Tecno Spark Go 2 (3 GB + 64 GB). Check: the choice is written down somewhere in the repo, not just remembered.

## Step 19 — Write the research data plan

Where the language dataset and forecasting dataset will come from, who writes the held-out language examples, consent, and versioning. Full detail: `RESEARCH_PLAN.md`, "Research Data Plan" section (already written — this step is confirming it before M5/M6 need it). Check: you know the answer to "who is allowed to write the held-out test sentences" without re-reading the doc.

## Step 20 — Build one Android screen that runs

Using the language system from Steps 8–10. Doesn't need to do anything yet. Check: the app installs and opens to this screen, in Bangla by default.

## Step 21 — Build one backend health-check endpoint

Behind the login from Steps 11–12. Check: calling it without a token fails; calling it with a token succeeds.

## Step 22 — Check the whole skeleton on a clean machine

Follow `README.md` on a fresh checkout. Check: both sides build and run using only the README instructions, and CI is green.

**M0 is done when Steps 1–22 all check out.**

---

# M1 — Product

The first real feature, and the first thing to actually flow through the sync system from M0.

## Step 23 — Create the Product table in Room

Fields: id, shop_id, name, aliases, unit, purchase_price, selling_price, active, revision, updated_at, deleted_at (`DATA_MODEL.md`). Check: you can insert and read back a Product in a unit test.

## Step 24 — Write local Product tests

Create, edit, search, deactivate. Check: all pass.

## Step 25 — Build the Product List screen

Check: shows products from the local database, in Bangla by default.

## Step 26 — Build the Product Add/Edit screen

Check: adding a product offline shows it in the list immediately, no waiting on the network.

## Step 27 — Build product search

Check: searching by name and by alias both work.

## Step 28 — Check the whole local Product flow in airplane mode

Add, edit, search, all with the network off. Check: nothing breaks, nothing waits.

## Step 29 — Create the Product table in Postgres

Via a migration, mapped from the domain model (not assumed identical to the Room entity — Step 7). Check: the migration runs cleanly on an empty database.

## Step 30 — Build the backend product endpoints

Create, edit, list, search. shop_id always comes from the token (Step 12), never the request. Check: a request with someone else's shop's token can't see or edit this shop's products.

## Step 31 — Set up Room schema export and a migration test in CI

Starting now, and for every schema change from here on (`PRD.md` section 22). Check: CI fails if a schema changes without a matching migration.

## Step 32 — Connect Product saves to the push endpoint from M0

Check: a product added offline appears in the SyncOutbox, and gets pushed once the network is back.

## Step 33 — Connect Product loading to the pull endpoint from M0

Check: a product created directly through the backend API shows up on the phone after a pull sync.

## Step 34 — Check a conflict on purpose

Edit the same product from two (simulated) devices offline, then let both sync. Check: the second one to arrive gets rejected with `REVISION_CONFLICT`, not silently overwritten.

**M1 is done when Steps 23–34 all check out.**

---

# M2 — Sale and Stock

## Step 35 — Write the stock functions

Plain functions, no UI or network: `restock()`, `sell()`, `returnStock()`, `damage()`, `correctStock()`, `calculateCurrentStock()`. Check: unit tests pass for each.

## Step 36 — Write the sale functions

`calculateLineTotal()`, `calculateSaleTotal()`, `completeCashSale()`, `completeCreditSale()`, `reverseSale()`. Check: unit tests pass for each.

## Step 37 — Write the same test cases for the backend

Android is Kotlin and the backend is TypeScript, so the code isn't literally shared — but the same fixture (e.g. "sale of 3 items at unit_price 50 → line total 150") should pass on both. Check: run that fixture against both implementations, same expected result.

## Step 38 — Create the Sale, SaleItem, and StockMovement tables in Room

Fields: `DATA_MODEL.md` — note `occurred_at`/`server_received_at`, not one timestamp. Check: insert/read tests pass.

## Step 39 — Build the New Sale screen — cash

Check: a cash sale, offline, saves the sale and reduces stock immediately.

## Step 40 — Build the New Sale screen — credit

Check: a credit sale, offline, saves the sale, reduces stock, and creates a baki entry (baki UI itself comes in M3, but the entry must be created correctly here).

## Step 41 — Build the Stock screen

View current stock, add stock (restock). Check: restocking updates the displayed stock immediately, offline.

## Step 42 — Build the Transaction History screen

Check: shows sales and stock movements in order.

## Step 43 — Build transaction reversal/correction

Check: reversing a cash sale restores stock correctly.

## Step 44 — Check the credit-sale reversal rule specifically

Reversing a credit sale must undo the sale, restore stock, AND clear the matching baki — all together, or not at all (`../DECISIONS.md` D021). Check: write a test where you reverse a credit sale and confirm all three changed together; there is no way to end up with stock restored but baki still owed.

## Step 45 — Create the Sale/SaleItem/StockMovement tables in Postgres

Check: migration runs cleanly.

## Step 46 — Build the backend sale and stock endpoints

Check: same shop-scoping rule as Product (Step 30).

## Step 47 — Check sale data syncs correctly

A sale made on the phone should reach the backend, and stock/history should match on both sides after sync. Check: run all four workflows below end to end, phone + backend, and check the stock ledger after each:

```text
Cash Sale:    Home → New Sale → Product → Quantity → Cash → Confirm
Credit Sale:  Home → New Sale → Product → Quantity → Customer → Baki → Confirm
Restock:      Stock → Product → Add Stock → Quantity → Confirm
Correction:   History → Transaction → Reverse/Correct → Confirm
```

**M2 is done when Steps 35–47 all check out.**

---

# M3 — Customer, Baki, Payment

## Step 48 — Write the baki functions

`addCredit()`, `receivePayment()`, `reverseEntry()`, `calculateBalance()`, `isOverdue()`. Check: unit tests pass.

## Step 49 — Write the same test cases for the backend

Check: the fixture `credit 500, payment 200, credit 100 → balance 400` passes on both Android and backend implementations.

## Step 50 — Create the Customer table in Room

With revision/updated_at/deleted_at, same as Product. Check: insert/read tests pass.

## Step 51 — Create the BakiEntry table in Room

Ledger entity, no revision needed (it's never edited in place). Check: insert/read tests pass.

## Step 52 — Build the Customer List screen

Check: shows customers, offline.

## Step 53 — Build the Customer Details screen

Check: shows a customer's current balance, calculated from BakiEntry records (never a stored number).

## Step 54 — Build the Add Baki screen

Check: adding credit offline updates the balance immediately.

## Step 55 — Build the Receive Payment screen

Check: recording a payment offline updates the balance immediately.

## Step 56 — Run the exact balance fixture on the real screens

Give a customer 500 in baki, receive 200, add 100 more credit. Check: the balance shown is exactly 400.

## Step 57 — Check a reversal

Reverse one of those entries. Check: the balance updates correctly again.

## Step 58 — Create the Customer and BakiEntry tables in Postgres, and the backend endpoints

Check: same shop-scoping rule as before; a baki entry made on the phone reaches the backend correctly.

## Step 59 — Do a UX pass

Taps needed for common tasks, touch target size, automatic numeric keyboard for amounts, confirm/reversal wording, search speed, visible offline indicator. Check: walk through Add Baki and Receive Payment start to finish and count the taps — does it feel fast?

## Step 60 — Check bilingual completeness

No screen, state (loading/empty/error/disabled/success/offline), or message is missing its Bangla or English version. Check: switch the whole app to English and walk through every M1–M3 screen; switch back to Bangla and do it again.

## Step 61 — Check fonts

Bangla text in Noto Sans Bengali, English in Merriweather, mixed-language strings render each part correctly. Check: look at a screen with a mixed string (e.g. a Bangla sentence containing an English product name) and confirm both fonts show correctly in the same line.

**M3 is done when Steps 48–61 all check out.**

---

# M4 — Harden Sync

Product, Sale, Stock, Customer, and Baki all exist now and run on the real sync system from M0. This milestone stress-tests that system — it doesn't rebuild it.

## Step 62 — Add background sync with WorkManager

Connectivity-aware, so it only tries when there's a network. Check: turning wifi on triggers a sync attempt without opening the app.

## Step 63 — Add retry with backoff

Check: a failed sync attempt retries later instead of giving up or spamming retries.

## Step 64 — Add recovery after the app is killed

Check: force-close the app mid-sync, reopen it — sync resumes correctly, nothing is lost or duplicated.

## Step 65 — Add recovery after the phone restarts

Check: same test as Step 64, but restart the phone instead.

## Step 66 — Show a simple sync status to the user

E.g. "Saved on this device — 3 changes waiting to sync." No technical detail. Status codes like `SYNC_CONFLICT`/`SYNC_PENDING` stay the same internally in both languages — only the shown message is translated, and it must mean the same thing in both (D011). Check: the message appears in Bangla and English correctly.

## Step 67 — Make sure a server crash mid-apply can't leave things half-done

The processed-event log from M0 should let a retried push resume safely. Check: simulate a crash between two events in a batch and confirm a retry doesn't double-apply the first one.

## Step 68 — Failure-test: offline and network problems

```text
offline operation, connection loss during upload, timeout after server processing, invalid response
```

Check each one individually — nothing is lost, nothing is duplicated.

## Step 69 — Failure-test: repeats and restarts

```text
duplicate request, app killed before ACK, app killed after ACK, phone restart, server outage
```

Check each one individually.

## Step 70 — Failure-test: scale

Queue 100 events, then 1,000. Check: sync still completes correctly, just slower.

## Step 71 — Failure-test: two devices

Same shop, two phones, syncing around the same time. Check: both end up with the same data.

## Step 72 — Failure-test: conflicting edits under real conditions

Two devices edit the same Product or Customer at the same time, for real (not the single scripted test from Step 34). Check: the conflict policy still holds up.

**M4 is done when Steps 62–72 all check out. This is the one milestone worth being strict about — don't move on with any of these unresolved.**

---

# M5 — Ask Hisab (Bangla/Banglish Understanding)

## Step 73 — Build the normalization pipeline

Unicode normalization → case normalization → digit normalization → tokenization → Romanized Bangla normalization → alias resolution. Check: run a few example inputs through it and inspect the output at each stage.

## Step 74 — Build product/customer alias matching

Check: "coke" matches "Coca-Cola 500ml" if that alias was set in M1.

## Step 75 — Collect the development language dataset

Bangla, Romanized Bangla, mixed, following the Research Data Plan (Step 19). Example:

```text
rahim er baki koto
রহিমের baki কত
coke koyta ase
চিনি stock কত
ajke koto sell hoise
```

Check: each example is annotated with text, language_type, intent, entities.

## Step 76 — Collect the held-out test set

Written independently — not by whoever built the rules, and not written after seeing how the system behaves. Check: confirm who wrote it, and that it's a different person from whoever wrote Steps 73–74.

## Step 77 — Freeze the held-out set

Check: it's saved somewhere it won't be edited or peeked at again until the M8 language experiment.

## Step 78 — Build GET_STOCK

Check: "coke stock koto" returns the right number, in the typed language.

## Step 79 — Build GET_CUSTOMER_BAKI

Check: "rahim er baki koto" returns the right balance.

## Step 80 — Build GET_OVERDUE

Check: returns customers past their due date.

## Step 81 — Build GET_TODAY_SALES

Check: matches the actual day's sales total.

## Step 82 — Build GET_PERIOD_SALES

Check: matches a manually-computed total for the same period.

`GET_LOW_STOCK`, `GET_PREDICTED_STOCKOUT`, and `GET_REORDER` are **not** part of this milestone — they need forecasting and the reorder engine, which don't exist until M6. They're Step 90.

## Step 83 — Measure accuracy and latency on the development set

Intent accuracy, entity extraction, amount extraction, product matching, latency, storage footprint. Check: numbers are written down somewhere, not just "it seemed to work."

**M5 is done when Steps 73–83 all check out.**

---

# M6 — Smart Extras

## Step 84 — Build the forecasting data pipeline

Completed sales → daily demand per product (date, product_id, quantity_sold). Handle missing days, zero demand, discontinued products, short history. Never shuffle — keep chronological order. Check: feed it a known sale history, confirm the daily demand output is correct.

## Step 85 — Build the naive and moving-average forecasting methods

Common interface: `fit(history)`, `forecast(horizon)`. Check: tests pass for constant demand, zero demand, intermittent demand, short history.

## Step 86 — Build EWMA and seasonal naive

Check: same test cases as Step 85.

## Step 87 — Build the Croston method

Check: same test cases, with particular attention to intermittent demand (this is what Croston is for).

## Step 88 — Run walk-forward evaluation and compare methods

```text
Days 1–30 → predict 31–37
Days 1–37 → predict 38–44
Days 1–44 → predict 45–51
```

Use the metrics frozen in `RESEARCH_PLAN.md` (MAE, MASE, stockout/overstock outcomes, latency, state size). Check: a comparison table exists with real numbers for every method.

## Step 89 — Build the reorder engine

Inputs: current stock, predicted demand, lead time, safety margin. Output: a quantity plus a plain-language explanation, e.g. "Buy 13 units. Current stock: 4. Expected demand: 14. Safety margin: 3." Check: the explanation numbers actually add up.

## Step 90 — Add GET_LOW_STOCK, GET_PREDICTED_STOCKOUT, GET_REORDER to Ask Hisab

Now that forecasting and reorder exist. Check: each returns a sensible answer using real data.

## Step 91 — Build the co-occurrence counter

Convert sales to (sale_id, product_id) pairs; `computeCooccurrence(saleHistory)`. Check: a known pair of frequently-co-purchased products shows a high count.

## Step 92 — Build the suggestion ranking

`rankComplements(productIds, topN)` — start with co-occurrence counting and association-rule scoring. Check: ranks the known pair from Step 91 near the top.

## Step 93 — Wire suggestions into the New Sale screen

```text
Product added to cart → rankComplements(current cart) → show top suggestions → tap to add, or dismiss
```

Check: adding a product to a sale shows a relevant suggestion, and tapping it adds the item.

## Step 94 — Check the suggestion edge cases

Two products always bought together (should suggest); products never bought together (should not suggest); a brand-new product with no history (should show nothing, not a guess). Check: all three behave correctly.

## Step 95 — Add "not enough data yet" handling everywhere it's needed

Forecasting, reorder, and suggestions should all say so plainly instead of guessing when history is short. Check: test each with a product that has almost no sales history.

**M6 is done when Steps 84–95 all check out.**

---

# M7 — Harden and Measure

## Step 96 — Go through the security checklist

`SECURITY.md`, mapped to OWASP MASVS categories (storage, cryptography, authentication, network, platform interaction, code, resilience, privacy). Check: every item has a yes/no answer, not a guess.

## Step 97 — Run the threat tests

```text
cross-shop access, stolen token, invalid ownership, replayed sync event,
injected input, exposed secret, backup leakage
```

Check: each one is tried on purpose and confirmed blocked.

## Step 98 — Test backup and restore

Confirm a restore actually returns data to a specific earlier point in time — not just that a backup file exists (`../DECISIONS.md` D024). Check: back up, make a change, restore, confirm the change is gone.

## Step 99 — Test recovering from an accidental bulk delete

One that has already synced to every device. Check: the backup from Step 98 can undo it.

## Step 100 — Expand tests across everything already built

```text
Domain:        sales, stock, baki, reversals
Database:      atomic transactions, migrations, large record volumes
Sync:          retries, duplicates, convergence, multi-device, conflict policy
Language:      normalization, intent, entities
Forecasting:   edge cases, regression tests
Suggestions:   co-occurrence edge cases, insufficient-history behavior
Backend:       authorization, tenant isolation, malformed requests
```

Check: test coverage for each area, not just the happy path.

## Step 101 — Measure resource use on the low-end reference device

The device frozen in `../DECISIONS.md` D028 (Tecno Spark Go 2, 3 GB + 64 GB). First record its build number, security patch, `ro.config.low_ram`, and total RAM, as D028 lists. App size, installed size, cold/warm start, RAM, local-save latency, database-query latency, Ask Hisab latency, forecasting latency, suggestion latency, sync bandwidth. Check: every number is measured, not estimated.

## Step 102 — Find the actual bottlenecks

Look at the Step 101 numbers before changing anything. Check: you can point to the slowest 2–3 things with evidence.

## Step 103 — Optimize

App Bundle + resource shrinking, remove unnecessary dependencies, duplicate assets, unused fonts, unused resources, excessive logging, oversized ML dependencies. Check: each change is aimed at something identified in Step 102.

## Step 104 — Re-measure and document before/after

Check: a written comparison exists for every metric from Step 101.

**M7 is done when Steps 96–104 all check out.**

---

# M8 — Reliability and Research Experiments

## Step 105 — Freeze the release candidate

Algorithms, test data, evaluation scripts, benchmark configuration. Check: from this point, any change affecting an experiment is versioned and documented, not made quietly.

## Step 106 — Run the offline reliability experiment

Fully offline operation, queued batches, failed/repeated uploads, interrupted sync, restarts, multi-device convergence, concurrent conflicting edits. Measure: transaction loss, duplicates, convergence success/time, network use. Check: **0 lost confirmed transactions** — this is the target, not a nice-to-have.

## Step 107 — Run the low-end device experiment

On the M0 reference device (`../DECISIONS.md` D028), plus a mid-range and a modern device. Also install the release build on an Android 8.0 (API 26) system image and run the core flow — open, switch language, record a sale offline, sync — to prove minSdk 26 actually works. Check: results recorded for all three devices, and the API 26 run passes.

## Step 108 — Run the language experiment

Only on the frozen held-out set from Step 77. Report Bangla, Romanized Bangla, and code-switched input separately. Check: the held-out set genuinely wasn't touched since Step 77.

## Step 109 — Run the forecasting experiment

Chronological, all selected methods, using the metrics frozen earlier. Check: final method chosen by overall trade-off, documented, not just "the best MAE."

## Step 110 — Run the suggestion experiment

Held-out chronological sale data, compare the baseline vs. association-rule scoring vs. any time-decayed variant. Check: precision/recall, hit rate, acceptance rate, latency, and storage size are all recorded.

## Step 111 — Run user validation

After required ethics/consent. Sale entry, baki entry, payment, stock lookup, balance query, reorder lookup, accepting/dismissing a suggestion, offline operation, correcting an error. Check: completion rate, time, errors, assistance needed, and qualitative feedback are all recorded.

**M8 is done when Steps 105–111 all check out.**

---

# M9 — Release and Publication

## Step 112 — Run production release hardening checks

Database migrations, backup/restore, security settings, error recovery, crash handling, permission handling, offline behavior, server deployment, API logging, release signing. Check: clean-device installation test passes.

## Step 113 — Verify backup/restore end to end on a release build

Distinct final check, not the same as Steps 98/99. Check: restore actually works on the real release build, not just a dev build.

## Step 114 — Build the research reproducibility package

```text
/research
    /language
    /forecasting
    /suggestions
    /sync
    /performance
```

Benchmark scripts, dataset-generation instructions, evaluation scripts, configuration, raw results, aggregation scripts. Check: someone else could reproduce the reported tables without touching production code.

## Step 115 — Tag and archive the release

`v1.0.0` — source, license, tagged version, installation guide, architecture docs, API docs, sample/synthetic data, benchmark scripts, tests, research protocols and results, `CITATION.cff`, `SECURITY.md`, `CHANGELOG.md`. Check: archived permanently, not just tagged in a branch that could be deleted.

## Step 116 — Write the SoftwareX submission

Only after Step 115. Motivation, architecture, functionality, workflows, empirical evaluation, comparison with related work, impact, limitations, reuse potential (including the research/reuse audience in `PRD.md` section 4.3), citation of the exact archived version. Describe the software as pilot-ready, not commercial-production-ready (`PRD.md` section 1). Check: the manuscript describes the software that was actually released, not a later unreleased build.

**M9 is done when Steps 112–116 all check out.**

---

## Notes

- Don't start a step until the one before it checks out. If a step doesn't check out, that's useful information now, not five steps from now.
- M1–M3 can overlap (e.g. start Sale while Product is still being polished), as long as each feature's own rules — local-save-first, ledgers, bilingual, the conflict policy — hold.
- M0 has more steps than it looks like it should, on purpose: Bangla infrastructure, basic login, and the real sync system are all much cheaper to build now than to retrofit after M1–M3 exist.
- M4 is the other place worth being strict: harden sync once real data exists, and don't skip any of its failure-test steps.
<!-- END ORIGINAL: PHASE_GUIDE.md -->


---

# Appendix C — RESEARCH_PLAN.md

<!-- BEGIN ORIGINAL: RESEARCH_PLAN.md -->
# Research Plan

How each research question gets tested. Full detail: `PRD.md`, sections 5 and 27–32.

## RQ1 — Offline Reliability
Test: run the app fully offline, with bad internet, with the app killed mid-sync, and with two devices syncing at once.
Measure: transactions lost, duplicate transactions, whether all devices end up with the same data, how long that takes.
Target: 0 lost confirmed transactions.

## RQ2 — Resource Efficiency
Test: run the app on a low-end phone, a mid-range phone, and a modern phone. The low-end phone is frozen: Tecno Spark Go 2, 3 GB RAM + 64 GB eMMC, Unisoc T7250, Android 15 (`../DECISIONS.md` D028). Separately, confirm the app runs on Android 8.0 (API 26), the frozen minSdk.
Measure: app size, install size, startup time, RAM used, how fast a sale saves, how fast a database query runs, how fast a suggestion or forecast is produced, how much data sync uses.

## RQ3 — Bangla/Banglish Interaction
Test: run a fixed set of Bangla, Romanized Bangla, and mixed-language retail questions that were never used to build the feature.
Measure: whether the intent was understood correctly, whether the right numbers/products/customers were picked out, how long it took.
Report Bangla, Romanized Bangla, and mixed input separately.

**Development set vs. held-out set are different data, written independently.** The development set is what you look at while building the normalizer and intent rules. The held-out set is frozen before final evaluation and must be authored by someone who did not see the rule implementation — not written after the fact by the same person who built the rules, and not reused from the development set. Otherwise the system ends up evaluated on the exact patterns that inspired its own rules, which overstates accuracy. See the Research Data Plan below.

## RQ4 — Lightweight Inventory Intelligence (Forecasting)
Test: use walk-forward evaluation — train on past days, predict the next few days, then move forward and repeat. Never use future data to predict the past.
Compare: naive, moving average, EWMA, seasonal naive, Croston, and (optional) Markov methods.

**Metrics (frozen before experiments run, not chosen after seeing results):**
- MAE (mean absolute error) — primary error metric.
- MASE (mean absolute scaled error) or another scale-normalized metric — needed alongside MAE because product sales volumes differ a lot between products.
- Be careful with percentage-based metrics like MAPE: many products have intermittent, sometimes-zero daily demand, and MAPE is undefined or misleading on zero-demand days. Don't use it as a primary metric here.
- Stockout outcome: a defined measure of how often/how badly under-forecasting would have caused a stockout.
- Overstock outcome: a defined measure of how often/how badly over-forecasting would have caused overstock.
- Latency: time to produce a forecast.
- State/model size: memory or storage the method needs.

The point isn't which metric sounds most sophisticated — it's that the metric list above is fixed before models are compared, so the "winning" method isn't chosen by picking whichever metric happens to favor it.

## RQ5 — Complementary Item Suggestion
Test: hide a slice of recent sales, then check whether the suggestion method would have correctly suggested the items that were actually bought together.
Compare: plain frequency ranking vs. association-rule scoring vs. a time-decayed version.
Measure: precision/recall on the hidden sales, how often a shopkeeper accepts a suggestion, how fast a suggestion is produced.

## Research Data Plan

Settled in M0 (`PHASE_GUIDE.md` Step 19), before M5/M6 need it. Changing any rule below needs a new entry in `../DECISIONS.md` — not a quiet edit.

### Who is allowed to write the held-out test sentences?
Only a person who meets all three:
1. **Not the rule developer** — not the person who builds the normalizer and intent rules (Steps 73–74).
2. **Hasn't seen the system** — not the rule code, not the development set, and not any of the system's answers.
3. **Knows shop talk** — a native Bangla speaker who knows how shop talk sounds, such as a shopkeeper, a shop assistant, or a volunteer.

The rule developer may not write, edit, choose, or read held-out sentences before the final language experiment (Step 108).

### 1. Language dataset (RQ3)

**Where the sentences come from**
- Development set (Step 75) — anything goes:
  - phrases generated from templates (the generator script is saved in `research/language/`);
  - phrases the developer writes;
  - phrases other people write.
- Held-out set (Step 76):
  - only sentences from the held-out writers described above;
  - no template-generated phrases, because templates repeat the same patterns the rules were built from;
  - nothing copied from social media or real chat logs.

**How held-out writers work**
- They get a list of situations in Bangla, not example sentences. For example: "ask how much sugar is left", "ask how much Rahim owes", "ask today's total sales".
- The situation list covers every Ask Hisab intent (Steps 78–82 and 90). The developer may write the situation list, because it describes what to ask, not how to phrase it.
- Writers type the way they would on a phone — Bangla script, Romanized Bangla, or a mix — and each writer uses all three.

**Minimum size of the held-out set**
- At least 300 sentences.
- At least 100 each of Bangla script, Romanized, and mixed.
- At least 20 per intent.
- At least 2 different writers.
- Report how many writers took part.

**What each example records**

| Field | Meaning |
| --- | --- |
| `id` | Unique ID |
| `text` | The sentence exactly as written |
| `language_type` | `bangla`, `romanized`, or `mixed` — set by a fixed rule, not judgment: only Bengali script letters = `bangla`; only Latin letters = `romanized`; both = `mixed`. Digits don't count. |
| `intent` | One value from the fixed intent list |
| `entities` | Each product, customer, quantity, money amount, and date/period mentioned — the exact words from the sentence and the normalized value |
| `writer` | A code such as `W1` — never a name |
| `set` | `dev` or `heldout` |

**Labeling**
- Held-out intents and entities are labeled by someone other than the rule developer.
- A second person independently labels a random 20% of the held-out set. Report agreement as percent agreement, plus Cohen's kappa for intent.
- Disagreements are settled by discussion, and the decision is written down.

**Keeping the two sets apart**
- The development and held-out sets are separate files.
- Before freezing, remove any held-out sentence that matches a development sentence after simple cleanup (lowercase, extra spaces removed, Bangla digits turned into 0–9).
- There is no training split, because the rules aren't trained. If a learned method is ever added, it may train only on the development set.

**Freezing (Step 77)**
1. The held-out file stays with a writer or labeler — not the rule developer.
2. Only its SHA-256 hash is committed at Step 77.
3. At Step 108 the file is added to `research/language/heldout/v1/`, and its hash must match the committed one before any result counts.

**No personal data**
- Customer names come from a fixed list of made-up names.
- Phone numbers are placeholders, never real ones.
- No real shop names, and no addresses.
- Before any language file is committed, a search for Bangladeshi mobile numbers (`01` followed by 9 digits) must find nothing.

### 2. Forecasting dataset (RQ4)

**Sources, in order of priority**
1. **Real** — daily sales from pilot shops that gave consent (section 5), exported from the app once M1–M3 exist. Step 84's pipeline turns them into `date, product_id, quantity_sold`.
2. **Synthetic** — series generated with known shapes that real data may not cover yet: steady, trending, weekly pattern, intermittent (many zero days), an Eid/Ramadan spike, a new product, a discontinued product. The generator script and its random seed are saved, so the exact same series can be rebuilt.
3. **Public** — optional, and only if its license allows research use and sharing. The dataset card records name, link, version, and license.

**Labels and reporting**
- Every series is labeled `real`, `synthetic`, or `public`.
- Results are always shown separately for each source. A combined number is never shown on its own.

**Anonymizing real data**
- Shop → a random code (`S01`).
- Product name → a product code plus a general category (for example, "soft drink").
- No customer data, no baki data, and no prices — quantities only.
- Dates are kept, because weekly and Eid patterns need them. Shop location is not recorded.

**Stockout days**
- A day when the product's stock reached zero is marked `stock_out = true`, because zero sales that day doesn't mean zero demand.
- Forecast errors are reported both with and without these days.
- Stock is known from stock movements, so this mark is calculated, not typed by hand.

**Which series count**
- A real series needs at least 56 days (8 weeks) of history.
- Shorter series are reported as "not enough data" (Step 95), not dropped silently.

**Split**
- Walk-forward only, always in date order.
- The final test window is the last 28 days of each series, fixed at Step 105.
- Method settings (moving-average window, EWMA smoothing) are tuned only on days before that window.

### 3. Suggestion dataset (RQ5)
- Real sale baskets come from the same consenting shops, anonymized the same way.
- Split by time: the most recent 20% of sales is the hidden test slice, fixed at Step 105.
- Synthetic baskets may be used for testing, labeled `synthetic`.

### 4. Pilot device record (RQ2)
- For every phone used in the pilot, record: model, Android version, RAM, and storage. Nothing that identifies the owner — no name, phone number, or IMEI.
- Saved in `research/performance/device-research/`.
- Reported as a table next to the reference device (`../DECISIONS.md` D028), to show how real pilot phones compare. It is not used to change minSdk.

### 5. Consent and ethics
- **Ethics review:** before collecting any real shop data, check whether the university's ethics review process applies, and get approval if it does. Record the approval reference in the dataset card.
- **Consent form:** written in plain Bangla, with an English copy. It says:
  - what is collected — sale quantities, dates, products as codes, phone model;
  - what is not — customer names, phone numbers, baki;
  - why — research, published only in anonymized form;
  - that the shop can withdraw at any time.
- **Separate choice:** consent to research is separate from using Hisab. A shop can use the app without joining the research.
- **Withdrawal:** the shop's data is removed from every dataset that isn't frozen yet. A version already frozen and published can't be recalled, and the form says this before signing.
- **Consent records:** the signed form or recorded verbal consent is kept privately, outside the repository. The repository holds only the shop code and consent date.
- **Language writers:** they agree to their sentences being published, and are credited by writer code — or by name, only if they ask.

### 6. Storage, retention, and versioning

**Folder layout**

```text
research/
  language/dev/v1/  language/heldout/v1/
  forecasting/real/v1/  forecasting/synthetic/v1/
  suggestions/real/v1/
  performance/device-research/
```

**What every dataset version folder contains**
- The data, as UTF-8 CSV or JSONL.
- `DATASET_CARD.md`: source, collection dates, writers or shops by code, counts (per language type and intent, or per series), ethics/consent reference, license, known gaps.
- `SHA256SUMS`.

**Rules**
- A frozen version is never edited. A fix creates `v2`, with a note on what changed. Old results keep pointing at the version they used.
- Every reported result names the dataset, its version, and its hash.
- Raw real exports (before anonymization) never enter the repository. They stay encrypted on the researcher's own computer and are deleted 12 months after the v1.0.0 research release (Step 115). Only anonymized versions are kept long term.
- The license for published datasets is chosen at Step 114 and written in each dataset card.

## General Rules
- Never pick a final method by testing it repeatedly against the same held-out data — decide the test set first, then run it once for the final report.
- All test data is synthetic or anonymized unless real users gave consent through a proper ethics process.
- Every result must come from code and data saved in the repository under `/research` (see `PHASE_GUIDE.md`, M9) so someone else can re-run it and get the same numbers.
<!-- END ORIGINAL: RESEARCH_PLAN.md -->


---

# Appendix D — HISAB_Academic_Report_CSE3200.md

````markdown
<!-- BEGIN ORIGINAL: HISAB_Academic_Report_CSE3200.md -->
# HISAB (হিসাব): An Offline-First AI-Powered Retail Management System for Low-Literate Small Shop Owners in Bangladesh

---

## Title Page

| Field | Details |
|---|---|
| **Project Title** | HISAB (হিসাব): An Offline-First AI-Powered Retail Management System for Small Shop Owners in Bangladesh |
| **Course** | CSE 3200 – System Development Project |
| **Department** | Department of Computer Science and Engineering |
| **University** | Khulna University of Engineering & Technology (KUET), Khulna-9203, Bangladesh |
| **Submitted By** | Author 1: [Student Name], Roll No: [Roll], Author 2: [Student Name], Roll No: [Roll] |
| **Supervised By** | [Supervisor Name], [Designation], Department of CSE, KUET |
| **Submission Date** | [Date] |

---

## Acknowledgment

All praises are due to Allah, the Most Gracious and the Most Merciful, for giving us the strength, patience, and intellect to complete this project successfully.

We would like to express our deepest gratitude and sincere appreciation to our respected supervisor, **[Supervisor Name]**, **[Designation]**, Department of Computer Science and Engineering, Khulna University of Engineering & Technology (KUET), for his/her invaluable guidance, continuous encouragement, constructive feedback, and generous support throughout the entire development and documentation process of this project. Without his/her scholarly insights and patient mentorship, this work would not have reached its current form.

We extend our heartfelt thanks to the **Department of Computer Science and Engineering, KUET**, for providing the academic framework, laboratory facilities, and the intellectual environment that made this system development project possible.

We are also grateful to all the faculty members who have directly or indirectly contributed to our academic growth during the course of our undergraduate studies. Their teachings formed the theoretical foundation upon which this project was built.

Special thanks are due to the local small shop owners and retailers in Bangladesh who generously participated in our informal surveys and usability discussions, and whose real-world challenges inspired the design of every feature in this system.

Finally, we remain indebted to our families and friends for their unconditional moral support, patience, and encouragement throughout the demanding period of development and writing.

---

## Abstract

Small retail shop owners in Bangladesh — popularly known as *মুদির দোকানদার* (general store proprietors) — represent one of the most economically significant yet digitally underserved demographics in the country. The overwhelming majority of these shopkeepers rely on handwritten credit ledgers (locally called *বাকি খাতা* or *baki khata*), memory-based stock tracking, and informal verbal accounting methods to manage their daily business operations. This approach is fraught with challenges: calculation errors, record loss due to physical damage, an inability to generate historical insights, and chronic trust issues between shopkeepers and their credit customers arising from the absence of formal receipts or verifiable records.

This report presents **HISAB (হিসাব)**, an offline-first, AI-powered mobile retail management system designed specifically to address these challenges for low-literate shopkeepers in Bangladesh. The core motivation for HISAB lies in the recognition that existing digital retail solutions are designed for literate, smartphone-proficient users, and are either too expensive, too complex, or entirely unavailable in the Bengali language — making them inaccessible to the target demographic.

HISAB's approach centers on five key pillars. First, an *offline-first architecture* ensures that the application operates with full functionality on devices without internet connectivity — a critical requirement given the unreliable network conditions prevalent in many areas of Bangladesh. Second, a *Bengali-first user interface* with large touch targets and minimal text entry requirements dramatically reduces the digital literacy barrier. Third, an *AI-powered Bengali voice assistant* enables shopkeepers to record baki (credit) transactions, sales, and payment receipts using natural spoken Bengali commands such as *"করিম পাঁচশো টাকা বাকি"* (Karim owes five hundred taka). Fourth, a *handwritten khata OCR system* enables shopkeepers to digitize their existing paper ledgers by simply photographing them. Fifth, a *Markov Chain-based stochastic demand forecasting engine* — augmented with Bangladesh-specific contextual multipliers (e.g., Ramadan, Eid, harvest season) — provides actionable weekly and monthly purchase recommendations.

The system is implemented using **React Native** with **Expo** for the cross-platform mobile frontend, **SQLite** for local persistent data storage, and **Node.js with Express** and **MongoDB** for the cloud backend. The application follows **Clean Architecture** combined with the **MVVM** design pattern, and was developed over an eight-week sprint using a **Hybrid Agile-V Model**. The currently implemented core features include a complete digital baki ledger, inventory and stock movement tracking, a customer management system with risk-based trust scoring, a comprehensive audit trail, a KPI dashboard, and a fully implemented hybrid authentication system. Advanced features including the Bengali voice command pipeline, OCR ingestion workflow, and the complete Markov forecasting frontend integration are architecturally designed and partially implemented. HISAB represents a meaningful contribution toward making data-driven retail management accessible to the millions of small shop owners who constitute the backbone of Bangladesh's informal economy.

---

## CHAPTER I: Introduction

### 1.1 Introduction

The retail economy of Bangladesh is characterized by a vast network of small, owner-operated general stores scattered across urban neighbourhoods, semi-urban market areas, and rural villages. According to estimates, there are over 3.5 million small retail shops in Bangladesh, making this sector one of the largest sources of self-employment in the country [1]. These shops, commonly referred to as *মুদির দোকান* or general stores, serve as the primary point of commerce for a significant portion of the population, supplying daily necessities ranging from food staples and household goods to medicines and mobile top-up services.

Despite their economic importance, these shops are almost entirely managed through manual and informal processes. The *বাকি খাতা* (baki khata) — a handwritten credit ledger — serves as the primary financial record for tracking customer debts and repayments. Inventory is managed from memory or at best through informal paper lists. There exists no systematic mechanism for analyzing sales patterns, forecasting demand, or generating business reports.

The proliferation of affordable smartphones in Bangladesh — particularly low-cost Android devices in the ৳3,000–৳8,000 price range with 512 MB to 2 GB of RAM — presents an unprecedented opportunity to bridge this gap through mobile technology. However, existing retail management applications are designed for formally educated, digitally proficient users, and they do not account for the constraints of low literacy, limited technical familiarity, poor internet connectivity, and extreme resource-constrained hardware that characterize the operating environment of Bangladeshi small shop owners.

**HISAB (হিসাব)** — the Bengali word for "accounts" or "calculation" — is a system development project that directly responds to this gap. It is an offline-first, AI-assisted mobile application specifically engineered for the Bangladeshi small retail context, combining a Bengali-language interface, voice-driven interaction, handwritten ledger digitization, and predictive analytics within a package small enough to run on a ৳3,000 smartphone without any internet dependency for core operations.

### 1.2 Background / Problem Statement

The operational challenges faced by small shopkeepers in Bangladesh can be systematically identified across five dimensions:

**1. Manual Credit Management (বাকি System):**
The baki khata is the cornerstone of trust-based credit commerce in Bangladesh. A shopkeeper extends credit to known customers and manually records debts and repayments in a handwritten notebook. This method is inherently fragile — notebooks can be lost, damaged, or destroyed; entries can be ambiguous or illegible; calculations are frequently erroneous; and there is no automated mechanism to remind customers of outstanding dues or flag accounts with excessive unpaid balances. Disputes arising from discrepancies in paper records are common and can damage long-standing business relationships.

**2. Inventory Management Failures:**
Without systematic stock tracking, shopkeepers routinely face two equally costly problems: overstocking perishable or slow-moving goods (leading to expiry losses) and understocking fast-moving items (leading to lost sales). The cognitive burden of mentally tracking dozens or hundreds of SKUs while simultaneously serving customers is immense and unsustainable.

**3. Absence of Transaction Records and Business Insight:**
The lack of systematic sales records means that shopkeepers have no mechanism to understand which products sell best in which seasons, what their daily or monthly profit margins are, or how individual customer purchasing patterns evolve over time. This prevents any form of data-driven business decision-making.

**4. Cognitive and Digital Accessibility Barriers:**
Many small shop proprietors have limited formal education, which makes reading-heavy interfaces, complex navigation structures, and keyboards difficult to use. The shop environment is often noisy, fast-paced, and demanding of continuous attention, making any system that requires prolonged manual data entry impractical.

**5. Connectivity and Hardware Constraints:**
Rural and semi-urban areas in Bangladesh often experience unstable or entirely absent mobile internet connectivity. Any solution that relies on continuous network access is fundamentally incompatible with this operating environment.

In summary, the problem is not a shortage of technology, but a shortage of *appropriate* technology designed from first principles for this specific demographic and context.

### 1.3 Objectives

The primary objectives of the HISAB project are as follows:

- **OBJ-1:** Design and implement an offline-first mobile application that provides full retail management functionality without requiring internet connectivity.
- **OBJ-2:** Develop a Bengali-first user interface with large touch targets, color-coded visual cues, and minimal text input requirements to accommodate low-literate users.
- **OBJ-3:** Implement a digital *বাকি খাতা* (credit ledger) system that accurately tracks customer credit, payment transactions, running balances, and generates automated summaries.
- **OBJ-4:** Build a comprehensive inventory management module with real-time stock tracking, low-stock alerting, expiry monitoring, and stock movement audit trails.
- **OBJ-5:** Design and architect a Bengali voice command recognition pipeline capable of processing spoken retail commands (e.g., credit entry, payment recording, balance queries) with an intent classification accuracy exceeding 90%.
- **OBJ-6:** Design a two-stage OCR pipeline for digitizing handwritten khata pages, targeting a digit recognition accuracy exceeding 95%.
- **OBJ-7:** Implement a Markov Chain-based stochastic demand forecasting engine augmented with Bangladesh-specific contextual factors to provide actionable weekly purchase recommendations.
- **OBJ-8:** Develop a customer trust scoring system that evaluates customer creditworthiness based on payment history and behavioral patterns.
- **OBJ-9:** Implement a hybrid authentication system that supports both online and fully offline operation, with secure session management and token rotation.
- **OBJ-10:** Produce a production-grade MLOps infrastructure for the forecasting engine, including model versioning, drift monitoring, staged rollout, and automated recalibration.

### 1.4 Scope

The HISAB project encompasses the following technical scope:

**Frontend:**
- **Framework:** React Native (v0.81.5) with Expo SDK 54 for cross-platform Android development
- **Navigation:** React Navigation (bottom tabs + native stacks)
- **Local Database:** expo-sqlite (SQLite) for offline-first persistent data storage
- **State Management:** React Context API with custom hooks
- **UI:** Custom component library with Bengali language support

**Backend:**
- **Runtime:** Node.js with Express.js v5
- **Database:** MongoDB with Mongoose ODM for cloud data persistence
- **Authentication:** JWT-based access/refresh token system with bcrypt password hashing, OTP email verification, and PIN-based login
- **Security:** Helmet.js, CORS, rate limiting middleware, and security event auditing
- **PDF Generation:** PDFKit for receipt and report generation
- **Email:** Nodemailer for OTP and notification delivery

**Machine Learning & Analytics:**
- **Demand Forecasting:** Markov Chain stochastic model with queueing-theoretic market microstructure signals
- **Voice Recognition:** Lightweight CNN-based Bengali ASR pipeline (TFLite target, <5 MB)
- **OCR:** Two-stage CNN pipeline for Bengali digit and handwritten ledger recognition (TFLite target, <10 MB)
- **MLOps:** Model registry, drift detector, stability checker, walk-forward evaluation, stress testing, and staged rollout infrastructure

**Development Tooling:**
- Version Control: Git with GitHub (feature branching + weekly integration)
- Task Management: GitHub Issues and Milestones
- Development Environment: VS Code
- ML Training: Python with PyTorch, Google Colab (free GPU tier)
- Target Platform: Android 8.0+ (API level 26+)

**Out of Scope (Current Version):**
- iOS platform support
- bKash/Nagad mobile payment gateway integration (designed, not implemented)
- Area-based trending/networked product insights (designed, not implemented)
- Full production deployment to Google Play Store

### 1.5 Novelty and Uniqueness

HISAB differentiates itself from existing retail management solutions through a combination of design decisions that, taken together, constitute a novel contribution to the field of Human-Computer Interaction (HCI) for developing economies:

1. **Demographic-First Design:** Unlike general-purpose retail software (e.g., Square POS, QuickBooks, Shopify), HISAB is designed from the ground up for a user who may have limited formal education, owns a sub-৳8,000 Android device, operates in a noisy shop environment, and lives in an area with unreliable internet. No existing commercial product targets this profile comprehensively.

2. **Domain-Specific Bengali Voice ASR:** Existing Bengali voice solutions (e.g., Google Speech-to-Text) are general-purpose and cloud-dependent. HISAB's planned voice model is a lightweight, offline, domain-specific CNN-based ASR system trained exclusively on retail voice commands in Bangladeshi Bengali dialects, operating on-device within a 5 MB footprint.

3. **Handwritten Khata OCR:** The specific problem of digitizing handwritten Bengali ledger pages (*baki khata*) with their characteristic format (customer name followed by an amount) has not been addressed by any publicly known commercial or research application. HISAB's OCR pipeline uses a two-stage detection-and-recognition architecture with synthetic data augmentation to solve this niche but high-impact problem.

4. **Contextually Augmented Markov Forecasting:** The Markov Chain demand forecasting engine incorporates Bangladesh-specific cultural and economic context multipliers — including Ramadan (+40%), Eid ul-Fitr (+100%), harvest season (+30%), and market day effects (+25%) — producing recommendations that are calibrated to local purchasing behavior rather than generic retail patterns.

5. **MLOps-Grade Forecasting Infrastructure at Micro-Business Scale:** The implementation of production-grade MLOps patterns (model registry, drift detection, staged rollout, walk-forward evaluation with leakage prevention) within the context of a micro-business retail application represents a novel application of enterprise ML governance principles to a resource-constrained, low-income market context.

6. **Privacy-Preserving Area Trend Intelligence:** The area-based trending feature (designed) employs a privacy-first architecture in which only anonymized, aggregated product volume data is shared — never customer names, prices, or exact GPS coordinates — requiring a minimum of five participating shops per area cluster before any trend is exposed.

### 1.6 Project Planning and Work Distribution

HISAB was developed over an **8-week sprint cycle** following a **Hybrid Agile-V Model** that combines the iterative flexibility of Agile with the structured verification and validation discipline of the V-Model.

**Development Model Rationale:**
The V-Model component ensures that each development stage is paired with a corresponding testing phase (unit testing ↔ module design, integration testing ↔ architecture, system testing ↔ system design, acceptance testing ↔ requirements), providing traceability from requirements to test outcomes. The Agile component enables weekly sprint cycles with a demo-and-review cadence, allowing requirements to be refined based on observed implementation behavior.

**Team Structure:**

| Role | Person | Primary Responsibilities |
|---|---|---|
| ML / Backend Developer | Developer A | Voice model training pipeline, OCR model design, Markov forecasting engine, backend Node.js APIs, MongoDB schema, MLOps infrastructure, security middleware |
| UI / Frontend Developer | Developer B | React Native screen development, SQLite schema and query layer, navigation structure, dashboard KPIs, UI components, offline sync queue, authentication UX |

**Eight-Week Sprint Plan Summary:**

| Week | Theme | Key Deliverables |
|---|---|---|
| Week 1 | Foundation & Setup | Repo structure, SQLite schema, navigation skeleton, auth scaffolding |
| Week 2 | Core App + Data | Customer CRUD, baki ledger, basic inventory, dashboard shell |
| Week 3 | Voice Recognition | Voice ASR architecture, command pattern design, voice UI screens |
| Week 4 | Photo OCR | Two-stage OCR pipeline design, camera capture UI, synthetic data generation |
| Week 5 | Sales & Inventory | Sales recording, stock movement, reorder suggestions, real data collection |
| Week 6 | Model Refinement | Markov forecasting engine, trust scoring, prediction UI, model optimization |
| Week 7 | Reports & Polish | PDF export, audit UI, backup/restore, performance optimization |
| Week 8 | Testing & Documentation | QA verification matrix, smoke tests, academic documentation, research prep |

**Weekly Coordination Structure:**
- **Monday (30 min):** Sprint planning — backlog review, goal selection, task assignment to GitHub Issues
- **Wednesday (15 min):** Mid-week sync — progress update, blocker identification, plan adjustment
- **Friday (1–2 hrs):** Integration and demo — branch merge, physical device testing, weekly demo, retrospective, tagged release

**RACI Matrix (Representative):**

| Activity | Dev A (ML/Backend) | Dev B (Frontend) | Supervisor |
|---|---|---|---|
| ML Model Design | **R, A** | C | I |
| SQLite Schema | C | **R, A** | I |
| Backend API Development | **R, A** | C | I |
| Screen Implementation | C | **R, A** | I |
| Integration Testing | C | **R, A** | I |
| Weekly Demo | R | R | **A** |
| Documentation | **R** | **R** | **A** |

*R = Responsible, A = Accountable, C = Consulted, I = Informed*

### 1.7 Applications

HISAB has direct and indirect application across multiple domains:

- **Retail Sector:** Primary application — management of small general stores, pharmacies, hardware shops, and grocery outlets across Bangladesh's urban, semi-urban, and rural market areas.
- **Microfinance & Credit Monitoring:** The trust scoring and baki ledger system provides a structured foundation for future integration with microfinance institutions to assess the creditworthiness of informal business owners using behavioral transactional data.
- **Supply Chain Optimization:** Aggregated anonymized demand prediction data from multiple shops in an area could provide valuable insight to distributors and wholesalers about regional demand trends, improving supply chain efficiency at the last mile.
- **Financial Inclusion Research:** The structured digital records generated by HISAB convert previously unrecorded informal economic activity into structured data, enabling academic research into informal retail economics in Bangladesh.
- **Government Policy:** Aggregate, anonymized data from HISAB deployments could inform government programs targeting the small business sector, including subsidy targeting, digital commerce initiatives, and economic impact assessment.
- **Academic Research:** The Bengali retail voice dataset and handwritten khata image dataset planned for release as open datasets would support further research in low-resource Bengali NLP and document intelligence.

### 1.8 Organization of the Report

The remainder of this report is organized as follows:

- **Chapter II (Related Work):** Surveys existing retail management systems, mobile accounting applications, and relevant research in Bengali ASR, handwritten OCR, and demand forecasting for developing economies, identifying their limitations in the context addressed by HISAB.
- **Chapter III (Methodology):** Describes the system architecture, data flow design, applied algorithms (Markov Chain, CNN-based voice and OCR models), design patterns employed, and justification of the technology stack.
- **Chapter IV (Implementation, Results & Discussion):** Details the implementation of each module, the experimental setup for evaluation, feature breakdown, qualitative and quantitative results, and maps outcomes to stated objectives.
- **Chapter V (Impact Analysis):** Analyzes the ethical, legal, safety, environmental, and societal implications of the HISAB system.
- **Chapter VI (Complex Engineering Problems):** Identifies and discusses the complex engineering challenges encountered during the project and the solutions devised to address them.
- **Chapter VII (Conclusion):** Summarizes the work, acknowledges current limitations, and outlines directions for future development.

---

## CHAPTER II: Related Work

### 2.1 Existing Retail Management Systems

The market for retail management and point-of-sale (POS) software is mature in high-income and middle-income markets. However, solutions designed specifically for the low-literacy, low-connectivity, and low-resource context of Bangladeshi small retailers are virtually absent. This section surveys the most relevant existing systems and their limitations.

**2.1.1 Commercial POS and Retail Software**

*Square POS* [2] and *Shopify POS* [3] represent the global standard for mobile point-of-sale systems. Both offer robust inventory management, sales tracking, customer profiles, and reporting. However, they require a stable internet connection for most operations, are priced in USD (making them economically inaccessible to small Bangladeshi retailers), provide no Bengali language support, and assume a baseline of formal education and digital literacy that many target users do not possess.

*QuickBooks* [4] and similar accounting software platforms offer comprehensive financial management but are designed for formally educated business operators, require subscription-based pricing, and are entirely cloud-dependent. Their complexity makes them unsuitable for a shopkeeper with primary-level education managing a single-room shop.

**2.1.2 Bangladesh-Specific Informal Solutions**

Several simple mobile apps have been developed targeting Bangladeshi small businesses, including basic ledger applications and SMS-based accounting tools. These solutions typically provide: (a) digital credit entry with minimal UI, (b) basic summaries, and (c) optional SMS reminders. However, they universally suffer from the following limitations:
- No offline-first guarantee: loss of functionality when connectivity is absent
- No voice input: requiring typed Bengali which is a significant barrier
- No OCR or image input: no path to digitize existing paper records
- No predictive analytics: no demand forecasting or purchase recommendations
- No trust scoring or customer risk classification

**2.1.3 Bengali Voice Recognition Research**

Research into Bengali Automatic Speech Recognition (ASR) has been an active area. Alam et al. [5] developed a Bengali ASR system using Hidden Markov Models (HMM) trained on broadcast speech, achieving word error rates in the 20–30% range on read speech. More recent approaches using deep learning, such as those leveraging wav2vec 2.0 fine-tuned on Bengali data [6], have achieved significant improvements but rely on large model sizes (>100 MB) and cloud inference, making them incompatible with the HISAB constraint of on-device inference within 5 MB. The specific sub-task of domain-specific Bengali retail voice command recognition for low-resource on-device deployment has not been addressed in published literature.

**2.1.4 Handwritten Bengali Document Recognition**

Optical Character Recognition (OCR) for handwritten Bengali has received considerable academic attention [7][8]. Existing work largely focuses on printed or semi-printed Bengali characters and digits in standard document formats. The specific challenge of recognizing handwritten Bengali numerals and informal name abbreviations in the unstructured format of a *baki khata* — characterized by variable spacing, mixed script, ink bleed, and physical damage — represents a gap not addressed by current published systems.

**2.1.5 Demand Forecasting for Small Retail**

Demand forecasting research has predominantly focused on large retail chains with structured point-of-sale data [9]. Markov Chain models have been applied to model customer purchasing behavior in formal retail contexts [10], but their application to predict demand for micro-businesses in developing economies with highly irregular, culturally modulated demand patterns is underexplored. Roy et al. [11] applied time-series forecasting to small-scale retail in South Asia but assumed structured weekly data that is rarely available in the informal sector.

### 2.2 Limitations of Existing Solutions

| Dimension | Commercial POS | Simple Bengali Apps | Research Prototypes |
|---|---|---|---|
| Offline-first | ✗ | Partial | Varies |
| Bengali UI | ✗ | Partial | Research-only |
| Voice Input (Bengali) | ✗ | ✗ | Lab-only, large model |
| Handwritten OCR | ✗ | ✗ | Limited scope |
| Demand Forecasting | Basic | ✗ | Formal retail only |
| Trust Scoring | ✗ | ✗ | ✗ |
| Low-resource device support | ✗ | Partial | ✗ |
| Price accessible | ✗ | Partial | N/A |
| Bangladesh cultural context | ✗ | Partial | ✗ |

### 2.3 Positioning of HISAB

HISAB addresses the intersection of limitations identified above by providing an integrated, offline-first, voice-enabled, and predictive retail management system specifically calibrated for Bangladeshi small retail context. The system is the first known implementation to combine: (1) offline Bengali voice command recognition, (2) handwritten baki khata OCR, (3) culturally-augmented Markov demand forecasting, and (4) a customer trust scoring system — within a single mobile application targeting sub-৳8,000 Android devices.

---

## CHAPTER III: Methodology

### 3.1 Introduction

This chapter describes the complete methodology adopted for the design, development, and evaluation of the HISAB system. The methodology encompasses the software engineering process model, requirements engineering approach, problem decomposition and analysis, overall system framework, architectural design decisions, data flow design, core algorithms and decision logic, technology stack justification, security design, and MLOps pipeline design. Presenting the methodology in full detail demonstrates the systematic, principled approach taken to ensure that the final system satisfies both functional and non-functional requirements while remaining feasible within the eight-week development timeline and the severe resource constraints of the target deployment environment.

The chapter proceeds as follows: Section 3.2 presents the detailed development methodology and process model. Section 3.3 provides structured problem design and analysis, including use case decomposition, entity-relationship analysis, and constraint analysis. Section 3.4 presents the overall system framework and architectural flowcharts. Section 3.5 details the system architecture design and patterns. Section 3.6 describes the data flow and workflow for each major subsystem. Section 3.7 explains the core algorithms and decision logic. Section 3.8 justifies the technology stack selections. Section 3.9 describes the security design. Section 3.10 outlines the MLOps pipeline design. A chapter conclusion is provided in Section 3.11.

---

### 3.2 Detailed Methodology

#### 3.2.1 Development Process Model: Hybrid Agile-V Model

HISAB is developed using a **Hybrid Agile-V Model**, which combines the iterative, user-centered flexibility of Agile with the structured verification and validation discipline of the V-Model (also known as the Verification and Validation Model). This hybrid approach is adopted because neither model alone is sufficient for the project's requirements:

- **Pure Agile** risks insufficient documentation and traceability — both critical for an academic submission and for a financial data system that must meet auditability requirements.
- **Pure V-Model** is too rigid for a two-person team building a novel product in eight weeks where requirements evolve as prototype feedback is incorporated.

The combined model is structured as follows:

```
REQUIREMENTS GATHERING ◄─────────────────────────► ACCEPTANCE TESTING
        │                                                   ▲
        ▼                                                   │
SYSTEM DESIGN          ◄─────────────────────────► SYSTEM TESTING
        │                                                   ▲
        ▼                                                   │
ARCHITECTURE DESIGN    ◄─────────────────────────► INTEGRATION TESTING
        │                                                   ▲
        ▼                                                   │
MODULE DESIGN          ◄─────────────────────────► UNIT TESTING
        │                                                   ▲
        ▼                                                   │
        └──────────────► AGILE SPRINTS (8 × 1-week) ◄──────┘
                                     │
                         ┌───────────┴────────────┐
                         │  Monday:  Sprint Plan   │
                         │  Wed:     Mid-sync      │
                         │  Friday:  Demo + Merge  │
                         └────────────────────────┘
```

Each weekly sprint produces a working, testable increment. The V-Model component ensures that every design artifact has a corresponding test artifact, providing full requirements-to-test traceability as mandated by the project's quality assurance plan. At the close of each sprint, the Friday integration session merges feature branches, runs physical device tests, performs a team retrospective, and produces a tagged Git release (v0.1.0, v0.2.0, etc.).

#### 3.2.2 Requirements Engineering Process

Requirements for HISAB were gathered through the following structured five-step process:

**Step 1 — Stakeholder Analysis:** The primary stakeholder is the small shop owner (*মুদির দোকানদার*). Secondary stakeholders include the shop's customers (affected by the baki ledger's accuracy and transparency) and potentially microfinance institutions (who may leverage trust scoring data in future versions). Informal semi-structured interviews were conducted with shopkeepers to understand their current workflow, pain points, and existing comfort with mobile technology.

**Step 2 — Problem Domain Modeling:** A domain model was constructed mapping the core business entities (Customer, Product, Transaction, Sale, Stock Movement, Audit Log) and their relationships, providing the logical basis for the SQLite database schema.

**Step 3 — Requirement Classification:** Requirements were classified into six categories — Functional (FR), Non-Functional (NFR), User Interface (UIR), Data (DR), ML Model (MLR), and Constraint (CR) — with unique identifiers enabling traceability throughout the project lifecycle.

**Step 4 — Requirements Prioritization:** MoSCoW prioritization (Must, Should, Could, Won't) was applied to determine which features must be delivered in the eight-week sprint and which can be deferred to future development phases. Features tagged "Must" in all categories were guaranteed delivery; "Should" features were targeted pending sprint velocity.

**Step 5 — Traceability Matrix (RTM):** Each requirement was linked to a design component, implementation module, and test case in a Requirements Traceability Matrix, ensuring that no requirement is orphaned from its verification evidence and that all implemented features can be traced back to a stakeholder need.

#### 3.2.3 Definition of Done

A development task is considered fully complete only when all of the following criteria are simultaneously satisfied:

| Category | Criteria |
|---|---|
| **Code** | Written and self-reviewed; follows project style guide; no ESLint errors |
| **Testing** | Unit tests written (where applicable); manual testing on physical device; edge cases considered |
| **Review** | Pull request created; peer-reviewed by other team member; review comments addressed |
| **Documentation** | Complex logic commented inline; README updated if API changed |
| **Integration** | Merged to `develop` branch; no regression in existing features confirmed by re-test |

---

### 3.3 Problem Design and Analysis

#### 3.3.1 Problem Decomposition

The central problem — *"small Bangladeshi shopkeepers cannot effectively manage their business using current manual methods"* — is formally decomposed into five atomic sub-problems, each with a distinct root cause and a corresponding HISAB module response:

| ID | Sub-Problem | Root Cause | HISAB Response Module |
|---|---|---|---|
| P1 | Inaccurate, losable credit tracking | Manual handwritten ledger prone to errors and physical damage | Digital Baki Ledger + Audit Trail |
| P2 | Inefficient, opaque inventory control | No systematic stock tracking; memory-based management | Inventory Management + Alert System |
| P3 | No business insight or demand visibility | No historical sales data; no analytical tools | Markov Demand Forecasting + Dashboard |
| P4 | Digital literacy and interaction barrier | Keyboard text entry unsuitable for target demographic | Voice ASR + Bengali-First UI + OCR |
| P5 | Connectivity and device resource constraint | Unreliable rural internet; low-RAM hardware | Offline-First Architecture + Lightweight ML |

#### 3.3.2 Use Case Analysis

The following primary use cases define the system's functional scope from the shopkeeper's perspective, following the IEEE 830 use case template:

**UC-01: Record Customer Credit (Baki)**
- **Actor:** Shopkeeper
- **Trigger:** Customer takes goods on credit
- **Precondition:** Customer profile exists in the system; user is authenticated
- **Main Flow:** Shopkeeper selects customer → enters amount and optional note → confirms → system records `baki_transaction` (type='credit'), updates `customer.total_baki`, appends `audit_log` entry
- **Alternate Flow (Voice):** Voice command "করিম পাঁচশো টাকা বাকি" → Voice FSM → intent=add_baki, amount=500, customer=Karim → wizard confirmation → same outcome as main flow
- **Postcondition:** Customer's outstanding balance updated; audit record created; dashboard KPI refreshed

**UC-02: Record Payment**
- **Actor:** Shopkeeper
- **Trigger:** Customer pays off part or all of outstanding debt
- **Precondition:** Customer has outstanding baki balance > 0
- **Main Flow:** Shopkeeper selects customer → enters payment amount → system validates amount ≤ total_baki (overpayment guard) → records `baki_transaction` (type='payment'), reduces `total_baki`, logs audit
- **Exception Flow:** If payment amount > outstanding balance → system displays error "Payment exceeds outstanding balance" → transaction rejected → database unchanged

**UC-03: Manage Inventory Stock Movement**
- **Actor:** Shopkeeper
- **Trigger:** New stock received from supplier, or stock consumed in sale
- **Main Flow:** Shopkeeper selects product → records movement type (in/out/adjust) and quantity → system records `stock_movement` with `qty_before`, `qty_after`, timestamp; updates `product.stock`
- **Postcondition:** Product.stock updated; low-stock alert triggered if `stock ≤ low_stock_threshold`

**UC-04: View Demand Predictions**
- **Actor:** Shopkeeper
- **Trigger:** Shopkeeper opens StockSuggestionsScreen
- **Main Flow:** System reads `weekly_sales` history per product → runs Markov state prediction → applies Bangladesh-specific context multipliers → ranks products by urgency → displays purchase recommendations with Bengali action labels (বেশি কিনুন / ঠিক আছে / কম কিনুন)
- **Alternate Flow (insufficient history):** If < 4 weeks of history → rule-based reorder engine provides quantity recommendation based on average daily consumption and safety stock target

**UC-05: Authenticate with PIN (Trusted Device)**
- **Actor:** Shopkeeper (returning user on trusted device)
- **Trigger:** App launch; saved PIN profile detected
- **Main Flow:** App detects trusted device ID → displays PIN entry screen → shopkeeper enters 4–6 digit PIN → `POST /api/auth/pin/login` → backend verifies PIN hash + device hash → access token issued → business screens unlocked
- **Exception Flow:** If PIN fails ≥ 5 times → account temporarily locked → password recovery flow prompted

#### 3.3.3 Entity-Relationship Analysis

The core business entities of HISAB and their relationships are represented below:

```
┌──────────────────────────────────────────────────────────────────────┐
│                     ENTITY-RELATIONSHIP DIAGRAM                      │
├──────────────────────────────────────────────────────────────────────┤
│                                                                      │
│  ┌──────────┐  owns (user_id)  ┌─────────────────┐                  │
│  │   USER   │─────────────────►│ BAKI_TRANSACTION│                  │
│  │ id       │                  │ id, customer_id  │                  │
│  │ email    │                  │ type (credit /   │                  │
│  │ password │                  │ payment), amount │                  │
│  │ _hash    │                  │ note, user_id    │                  │
│  │ pin_hash │                  │ created_at       │                  │
│  └─────┬────┘                  └────────┬─────────┘                  │
│        │ owns                           │ belongs to                 │
│        ▼                                ▼                            │
│  ┌──────────┐  has many        ┌─────────────────┐                  │
│  │ CUSTOMER │◄─────────────────│  BAKI_ENTRY     │                  │
│  │ id, name │                  │  (running       │                  │
│  │ phone    │                  │   balance cache) │                  │
│  │ nickname │                  └─────────────────┘                  │
│  │ total_   │                                                        │
│  │ baki     │                                                        │
│  │ trust_   │                                                        │
│  │ score    │                                                        │
│  └──────────┘                                                        │
│                                                                      │
│  ┌──────────┐  contains  ┌──────────┐  references  ┌─────────────┐  │
│  │   SALE   │───────────►│SALE_ITEM │─────────────►│   PRODUCT   │  │
│  │ id       │            │ quantity │              │ id, name    │  │
│  │ total    │            │ price    │              │ price       │  │
│  │ is_baki  │            │ product_id              │ cost_price  │  │
│  │ customer_│            └──────────┘              │ stock       │  │
│  │ id       │                                      │ threshold   │  │
│  └──────────┘                                      └──────┬──────┘  │
│                                                           │         │
│  ┌──────────────────┐  tracks              ┌─────────────▼──────┐   │
│  │  STOCK_MOVEMENT  │◄─────────────────────│  WEEKLY_SALES      │   │
│  │  product_id      │                      │  (Markov input)    │   │
│  │  type (in/out/   │                      │  product_id        │   │
│  │  adjust)         │                      │  week_start        │   │
│  │  qty_before      │                      │  units_sold        │   │
│  │  qty_after       │                      │  state (LOW/MED/   │   │
│  │  user_id         │                      │  HIGH)             │   │
│  └──────────────────┘                      └────────────────────┘   │
│                                                                      │
│  ┌──────────────────────────────────────────────────────────────┐   │
│  │  AUDIT_LOG  (append-only, immutable)                         │   │
│  │  action │ entity │ entity_id │ metadata (JSON) │ user_id │   │   │
│  │  timestamp                                                   │   │
│  └──────────────────────────────────────────────────────────────┘   │
│                                                                      │
└──────────────────────────────────────────────────────────────────────┘
```

**Key Relationships:**
- One USER → many CUSTOMERS, PRODUCTS, SALES, BAKI_TRANSACTIONS (enforced via `user_id` foreign key scoping)
- One CUSTOMER → many BAKI_TRANSACTIONS (ordered credit and payment history)
- One SALE → many SALE_ITEMS; each SALE_ITEM references one PRODUCT
- One PRODUCT → many STOCK_MOVEMENTS (complete in/out/adjust audit)
- One PRODUCT → many WEEKLY_SALES entries (time-series data driving Markov model)
- Every domain mutation event → exactly one AUDIT_LOG entry (transactional side effect)

#### 3.3.4 System Constraints Analysis

| Constraint ID | Constraint | Type | Impact on Design |
|---|---|---|---|
| CR-001 | APK size < 50 MB | Hardware | Limits ML model size; requires TFLite INT8 quantization |
| CR-002 | Minimum RAM 512 MB | Hardware | Peak app usage must remain below 150 MB; no heavy in-memory caching |
| CR-003 | 100% offline core operation | Connectivity | All features must use local SQLite; no cloud dependency for business ops |
| CR-004 | Voice model < 5 MB | ML | Requires domain-specific CNN; rules out general-purpose ASR (>100 MB) |
| CR-005 | OCR model < 10 MB | ML | Requires two-stage lightweight pipeline with quantization |
| CR-006 | 8-week development timeline | Project | MoSCoW prioritization essential; advanced features deferred where necessary |
| CR-007 | Android 8.0+ only (API 26+) | Platform | Covers ~95% of Bangladesh smartphone market; simplifies native module selection |
| CR-008 | Bengali-first UI | Accessibility | Custom font loading required; large touch targets (min 48dp); minimal text entry |
| CR-009 | No paid training compute | Budget | ML training on Google Colab free tier; synthetic data generation to avoid costly collection |

---

### 3.4 Overall System Framework and Flowcharts

#### 3.4.1 High-Level System Framework

The HISAB system is organized as a three-tier framework. The **Mobile Application Layer** handles all direct user interactions and contains the full business logic for offline-first operation. The **Local Intelligence Layer** encompasses the on-device ML models (Voice ASR, OCR, rule-based reorder engine) and the local SQLite database. The **Cloud Services Layer** provides authentication management, demand forecasting computation, and optional networked features, but is never a hard dependency for core business operations.

```
╔═══════════════════════════════════════════════════════════════════════╗
║                       HISAB SYSTEM FRAMEWORK                         ║
╠═══════════════════════════════════════════════════════════════════════╣
║                                                                       ║
║  ┌───────────────────────────────────────────────────────────────┐   ║
║  │                 MOBILE APPLICATION LAYER                      │   ║
║  │                                                               │   ║
║  │  ┌──────────┐ ┌──────────┐ ┌──────────┐ ┌──────────────────┐ │   ║
║  │  │  Baki    │ │Inventory │ │  Sales   │ │  Dashboard KPIs  │ │   ║
║  │  │  Ledger  │ │ Manager  │ │  Module  │ │  (Aggregated)    │ │   ║
║  │  └──────────┘ └──────────┘ └──────────┘ └──────────────────┘ │   ║
║  │  ┌──────────┐ ┌──────────┐ ┌──────────┐ ┌──────────────────┐ │   ║
║  │  │ Customer │ │  Audit   │ │ Reports  │ │  Auth Module     │ │   ║
║  │  │  Module  │ │  Trail   │ │ + Export │ │  (Hybrid)        │ │   ║
║  │  └──────────┘ └──────────┘ └──────────┘ └──────────────────┘ │   ║
║  └──────────────────────────┬────────────────────────────────────┘   ║
║                             │ reads / writes                         ║
║  ┌──────────────────────────▼────────────────────────────────────┐   ║
║  │                 LOCAL INTELLIGENCE LAYER                      │   ║
║  │                                                               │   ║
║  │  ┌─────────────────┐  ┌─────────────┐  ┌──────────────────┐  │   ║
║  │  │ SQLite Database │  │ Voice ASR   │  │  OCR Engine      │  │   ║
║  │  │ (Primary Store) │  │ (TFLite,    │  │  (TFLite,        │  │   ║
║  │  │ 12 tables       │  │  < 5 MB)    │  │  < 10 MB)        │  │   ║
║  │  └─────────────────┘  └─────────────┘  └──────────────────┘  │   ║
║  │  ┌─────────────────┐  ┌─────────────┐                         │   ║
║  │  │ Reorder Engine  │  │  Trust Score│                         │   ║
║  │  │ (Rule-based)    │  │  Calculator │                         │   ║
║  │  └─────────────────┘  └─────────────┘                         │   ║
║  └──────────────────────────┬────────────────────────────────────┘   ║
║                             │ optional sync (WiFi / mobile data)     ║
║  ┌──────────────────────────▼────────────────────────────────────┐   ║
║  │                 CLOUD SERVICES LAYER                          │   ║
║  │                                                               │   ║
║  │  ┌──────────────┐  ┌──────────────────┐  ┌─────────────────┐ │   ║
║  │  │ Auth Service │  │ Markov Forecast  │  │ Area Trend Agg. │ │   ║
║  │  │ JWT + OTP    │  │ API (MLOps)      │  │ (Anonymized)    │ │   ║
║  │  │ + PIN + bcrypt│  │ walkForward,     │  │ (Future scope)  │ │   ║
║  │  └──────────────┘  │ drift, rollout   │  └─────────────────┘ │   ║
║  │  ┌──────────────┐  └──────────────────┘                       │   ║
║  │  │  MongoDB     │                                              │   ║
║  │  │  (User Auth, │                                              │   ║
║  │  │   ML Models) │                                              │   ║
║  │  └──────────────┘                                              │   ║
║  └───────────────────────────────────────────────────────────────┘   ║
║                                                                       ║
╚═══════════════════════════════════════════════════════════════════════╝
```

#### 3.4.2 Master Application Control Flowchart

The following flowchart describes the master control flow from app launch through the main operational loop:

```
                       ┌──────────────────────┐
                       │      App Launch       │
                       └──────────┬───────────┘
                                  │
                                  ▼
                       ┌──────────────────────────┐
                       │  Initialize SQLite:       │
                       │  createTables()           │
                       │  runMigrations()          │
                       │  backfillUserScoping()    │
                       └──────────┬───────────────┘
                                  │
                                  ▼
                       ┌──────────────────────────┐    No    ┌────────────────────┐
                       │  Local Session Exists?    │─────────►│  Auth Stack:       │
                       │  (auth_sessions table)    │          │  LoginScreen /     │
                       └──────────┬───────────────┘          │  SignupScreen /    │
                                  │ Yes                       │  VerifyEmailScreen │
                                  ▼                           └────────┬───────────┘
                       ┌──────────────────────────┐                    │
                       │  Restore User Context     │                    │ on success
                       │  Load scoped domain data  │◄───────────────────┘
                       └──────────┬───────────────┘
                                  │
                                  ▼
                       ┌──────────────────────────┐
                       │  Network Available?       │
                       │  checkBackendHealth()     │
                       └────┬─────────────┬────────┘
                            │ Yes          │ No
                            ▼             ▼
                 ┌──────────────┐  ┌────────────────┐
                 │ Sync Token   │  │  Offline Mode  │
                 │ Refresh +    │  │  Full SQLite   │
                 │ Drain Queue  │  │  functionality │
                 └──────┬───────┘  └───────┬────────┘
                        └──────────┬───────┘
                                   ▼
                       ┌──────────────────────────┐
                       │     MAIN DASHBOARD        │
                       │  DashboardScreen          │
                       │  (KPIs, alerts, activity) │
                       └──────────┬───────────────┘
                                  │
              ┌───────────────────┼───────────────────┐
              ▼                   ▼                   ▼
   ┌────────────────┐  ┌────────────────┐  ┌────────────────┐
   │  Baki Module   │  │Inventory Module│  │  Sales Module  │
   │  BakiListScreen│  │ProductList +   │  │  SalesScreen + │
   │  CustomerLedger│  │StockMovement   │  │  SalesHistory  │
   └───────┬────────┘  └───────┬────────┘  └───────┬────────┘
           └───────────────────┼───────────────────┘
                               ▼
                   ┌───────────────────────────┐
                   │  All Mutations:            │
                   │  BEGIN TRANSACTION         │
                   │  → SQLite domain write     │
                   │  → INSERT audit_log        │
                   │  → PUSH pending_sync_queue │
                   │  COMMIT TRANSACTION        │
                   └───────────────────────────┘
```

#### 3.4.3 Voice Command Processing Flowchart

```
             ┌──────────────────────────────┐
             │  User Taps Microphone Button  │
             └──────────────┬───────────────┘
                            │
                            ▼
             ┌──────────────────────────────┐
             │  Start Audio Recording        │
             │  expo-audio: 16kHz, mono WAV  │
             └──────────────┬───────────────┘
                            │
                            ▼
             ┌──────────────────────────────┐
             │  User Speaks (Bengali)        │
             │  e.g. "করিম পাঁচশো টাকা বাকি" │
             └──────────────┬───────────────┘
                            │
                            ▼
             ┌──────────────────────────────┐
             │  Stop Recording               │
             └──────────────┬───────────────┘
                            │
                            ▼
             ┌──────────────────────────────────────────┐
             │  Mel Spectrogram Extraction               │
             │  80 mel bins | 25ms window | 10ms hop    │
             │  log-scale normalization                  │
             └──────────────────┬───────────────────────┘
                                │
                                ▼
             ┌──────────────────────────────────────────┐
             │  CNN Encoder (3-layer Conv1d)             │
             │  Conv1d(80→128) → ReLU →                 │
             │  Conv1d(128→64) → ReLU →                 │
             │  Conv1d(64→32)  → ReLU    (~2 MB)        │
             └──────────┬───────────────┬───────────────┘
                        │               │
                        ▼               ▼
          ┌─────────────────┐  ┌─────────────────────────┐
          │ Intent Classifier│  │   Number Extractor       │
          │ Linear(32, 5)    │  │   Attention(32) + CTC    │
          │ → Softmax        │  │                          │
          │                  │  │ "পাঁচশো"  → 500         │
          │ add_baki  (0)    │  │ "একশো"    → 100         │
          │ payment   (1)    │  │ "পঁচিশ"   → 25          │
          │ query     (2)    │  └──────────┬──────────────┘
          │ sale      (3)    │             │
          │ other     (4)    │             │
          └────────┬─────────┘             │
                   │                       │
                   ▼                       ▼
          ┌─────────────────┐  ┌──────────────────────────┐
          │ Confidence Gate  │  │   Name Matcher            │
          │ score > 0.75?    │  │ Levenshtein fuzzy match  │
          │                  │  │ vs. customer table        │
          │ Yes → proceed    │  │ "করিম" → Karim (id=7)    │
          │ No  → retry /   │  └──────────┬───────────────┘
          │       cancel     │             │
          └────────┬─────────┘             │
                   └───────────┬───────────┘
                               ▼
             ┌──────────────────────────────────────────┐
             │  Voice FSM Validation                     │
             │  add_baki: needs {customer ✓, amount ✓}  │
             │  Result: COMPLETE                         │
             └──────────────────┬───────────────────────┘
                                │
                                ▼
             ┌──────────────────────────────────────────┐
             │  Multi-Step Review Wizard                 │
             │  Step 1 VoiceIntentScreen: "বাকি যোগ?"  │
             │  Step 2 VoiceAmountScreen: "৳ ৫০০?"      │
             │  Step 3 VoiceNameScreen:  "করিম?"        │
             │  Step 4 VoiceReviewScreen: Confirm / Edit │
             └──────────────────┬───────────────────────┘
                                │ Confirmed
                                ▼
             ┌──────────────────────────────────────────┐
             │  Command Executor                         │
             │  → BakiService.addCredit(7, 500, null)   │
             │  → SQLite transaction + audit log         │
             │  voiceAnalyticsLogger.record(event)       │
             └──────────────────────────────────────────┘
```

#### 3.4.4 Markov Chain Demand Prediction Flowchart

```
        ┌──────────────────────────────────────────┐
        │  Trigger: User Opens StockSuggestionsScreen│
        └───────────────────┬──────────────────────┘
                            │
                            ▼
        ┌──────────────────────────────────────────┐
        │  For each product:                        │
        │  SELECT * FROM weekly_sales               │
        │  WHERE product_id = X                     │
        │  ORDER BY week_start DESC LIMIT 12        │
        └───────────────────┬──────────────────────┘
                            │
                            ▼
        ┌──────────────────────────────────────────┐
        │  Classify each week's units_sold → State  │
        │  < 20 units  →  LOW                       │
        │  20–49 units →  MEDIUM                    │
        │  ≥ 50 units  →  HIGH                      │
        └───────────────────┬──────────────────────┘
                            │
                            ▼
        ┌──────────────────────────────────────────┐
        │  Check history depth:                     │
        │  ≥ 12 weeks → Full Markov Chain           │
        │  4–11 weeks → Laplace-smoothed Markov     │
        │  < 4 weeks  → Rule-based fallback only    │
        └───────────────────┬──────────────────────┘
                            │ (≥ 4 weeks path)
                            ▼
        ┌──────────────────────────────────────────┐
        │  Build Transition Count Matrix C:         │
        │  C[i][j] = count(state_t=i, state_{t+1}=j)│
        │  Apply Laplace smoothing: C[i][j] += 1   │
        │  Normalize rows → Probability matrix P   │
        └───────────────────┬──────────────────────┘
                            │
                            ▼
        ┌──────────────────────────────────────────┐
        │  Compute next-week distribution:          │
        │  π_{t+1} = π_t × P                       │
        │  (π_t = current state one-hot vector)    │
        └───────────────────┬──────────────────────┘
                            │
                            ▼
        ┌──────────────────────────────────────────┐
        │  Confidence Gate:                         │
        │  max(π_{t+1}) > confidence_threshold?     │
        │  Yes → use Markov prediction              │
        │  No  → invoke fallback engine             │
        └───────────────────┬──────────────────────┘
                            │
                            ▼
        ┌──────────────────────────────────────────┐
        │  Apply Context Multipliers:               │
        │  Check current date against calendar:    │
        │  Ramadan active?    → qty × 1.4          │
        │  Eid ul-Fitr ±1wk?  → qty × 2.0          │
        │  Month start 1–5?   → qty × 1.2          │
        │  Summer (Apr–Jun)?  → beverages × 1.3    │
        │  Rainy (Jun–Sep)?   → footfall × 0.8     │
        └───────────────────┬──────────────────────┘
                            │
                            ▼
        ┌──────────────────────────────────────────┐
        │  Emit prediction per product:             │
        │  { productId, currentState,               │
        │    predictedState, confidence,            │
        │    recommendedQty,                        │
        │    action: "বেশি কিনুন" /                │
        │             "ঠিক আছে"   /                │
        │             "কম কিনুন" }                 │
        └───────────────────┬──────────────────────┘
                            │
                            ▼
        ┌──────────────────────────────────────────┐
        │  Walk-Forward Evaluation (background):    │
        │  Rolling-origin splits → leakage check   │
        │  → Score metrics → Update model registry │
        │  → Drift check → Advance rollout stage   │
        └──────────────────────────────────────────┘
```

---

### 3.5 System Architecture Design

#### 3.5.1 Architectural Pattern: Clean Architecture + MVVM

HISAB adopts **Clean Architecture** [12] as its primary structural pattern, organized into four concentric layers with strict inward-only dependency rules — inner layers do not depend on outer layers, ensuring that business logic remains independent of framework, database, and UI decisions:

```
┌─────────────────────────────────────────────────────────────┐
│                   PRESENTATION LAYER                        │
│  React Native Screens │ UI Components │ Hooks │ Theme       │
│  (View + ViewModel in MVVM)                                 │
├─────────────────────────────────────────────────────────────┤
│                   APPLICATION LAYER                         │
│  BakiService │ CustomerService │ SalesService               │
│  PredictionService │ AuthService │ AuditService             │
│  (Orchestrates use cases; coordinates domain + infra)       │
├─────────────────────────────────────────────────────────────┤
│                    DOMAIN LAYER                             │
│  Entities: Customer, Product, Transaction, Sale             │
│  Interfaces: ICustomerRepo, ITransactionRepo                │
│  Use Cases: AddBaki, RecordPayment, UpdateStock             │
├─────────────────────────────────────────────────────────────┤
│                 INFRASTRUCTURE LAYER                        │
│  SQLite (expo-sqlite) │ TFLite Runtime │ Camera Module      │
│  File System │ HTTP Client (axios) │ expo-audio            │
└─────────────────────────────────────────────────────────────┘
              Dependency arrows point INWARD only ▲
```

MVVM mapping within the Presentation Layer:
- **View:** React Native screens (`screens/*.js`) — render UI, bind to ViewModel state, dispatch user events
- **ViewModel:** Custom React hooks (`hooks/`) — manage presentation state, expose action handlers, subscribe to service outputs via React Context
- **Model:** Domain entities (TypeScript-style JS interfaces) — Customer, Product, Transaction, Sale, Prediction

#### 3.5.2 Backend Architecture

The Node.js cloud backend follows a strict layered architecture with clean separation of concerns:

```
  ┌────────────────────────────────────────────────┐
  │             ROUTES LAYER                        │
  │  /api/auth/*  (authRoutes.js)                   │
  │  /api/v1/*    (markovRoutes.js)                 │
  │  /health      (healthCheck)                     │
  └─────────────────┬──────────────────────────────┘
                    │ delegates to
  ┌─────────────────▼──────────────────────────────┐
  │             CONTROLLER LAYER                    │
  │  authController.js                              │
  │  v1/markovController.js                         │
  │  (Request validation, response envelope shaping)│
  └─────────────────┬──────────────────────────────┘
                    │ calls
  ┌─────────────────▼──────────────────────────────┐
  │             SERVICE LAYER                       │
  │  authService, markovService, forecastService    │
  │  trustService, emailService, fallbackEngine     │
  └─────────────────┬──────────────────────────────┘
                    │ persists to
  ┌─────────────────▼──────────────────────────────┐
  │           MODEL LAYER (Mongoose ODM)            │
  │  User.js: credentials, OTP, PIN, verification  │
  │  RefreshToken.js: token hash, family, expiry   │
  └─────────────────┬──────────────────────────────┘
                    │ cross-cuts all layers
  ┌─────────────────▼──────────────────────────────┐
  │            MIDDLEWARE LAYER                     │
  │  authMiddleware.js  → JWT validation, req.user_id│
  │  rateLimitMiddleware.js → per-route limits       │
  │  Helmet.js → 8 HTTP security headers             │
  │  Zod       → runtime schema validation           │
  └────────────────────────────────────────────────┘
```

#### 3.5.3 Design Patterns Applied

Eight canonical software design patterns [13][16] are applied across HISAB's modules:

| Module | Primary Pattern | Secondary Pattern | Rationale |
|---|---|---|---|
| Database Layer | **Repository** | Singleton | Abstracts all SQLite operations behind interfaces; single DB connection |
| Voice Engine | **Adapter** | Strategy | Uniform interface over TFLite model; swappable backend (TFLite / cloud) |
| OCR Engine | **Adapter** | Template Method | Fixed two-stage pipeline template with pluggable stage implementations |
| Prediction Engine | **Strategy** | Factory | Markov and rule-based reorder as interchangeable algorithm strategies |
| State Management | **Observer** | Pub/Sub | React Context subscriptions; screens reactively update on data change events |
| Service Layer | **Facade** | Dependency Injection | Simplifies multi-step operations (baki entry + audit + sync queue) into single calls |
| Input Handling | **Command** | Chain of Responsibility | Voice and touch actions encapsulated as executable Command objects |
| UI Components | **Composite** | Decorator | Complex screens composed from atomic reusable components with behavioral augmentation |

#### 3.5.4 Database Schema

The local SQLite database defines twelve primary tables. All transactional tables include a `user_id` column enforcing per-user data isolation:

| Table | Purpose | Key Columns |
|---|---|---|
| `users` | Local user identity and credentials | id, email, password_hash, pin_hash, device_id_hash, pin_enabled |
| `auth_sessions` | Token storage with server sync state | user_id, access_token, refresh_token, server_synced, created_at |
| `pending_sync_queue` | Deferred backend operation queue | id, operation, payload (JSON), retry_count, status, created_at |
| `customers` | Customer profiles and risk state | id, user_id, name, phone, nickname, total_baki, trust_score |
| `baki_entries` | Running balance cache per customer | customer_id, current_balance, last_updated |
| `baki_transactions` | Credit and payment event log | id, customer_id, user_id, type, amount, note, created_at |
| `products` | Product catalog | id, user_id, name, price, cost_price, stock, threshold, expiry_date |
| `stock_movements` | Stock change audit trail | id, product_id, user_id, type, qty_before, qty_after, created_at |
| `sales` | Sale transaction header | id, user_id, customer_id, total, is_baki, created_at |
| `sale_items` | Sale line items | id, sale_id, product_id, quantity, price |
| `weekly_sales` | Weekly demand aggregation for Markov | id, product_id, week_start, units_sold, state |
| `audit_logs` | Immutable mutation audit trail | id, user_id, action, entity, entity_id, metadata (JSON), timestamp |

---

### 3.6 Data Flow and Workflow

#### 3.6.1 Core Transaction Flow (Baki Entry)

```
User Input (Voice Command / Touch Form)
    │
    ▼
Intent Parser: Voice FSM validates completeness / UI form validates fields
    │
    ▼
Validation Layer:
    ├── Amount > 0 (non-zero guard)
    ├── Customer exists (customer_id in customers table)
    └── User is authenticated (session active)
    │
    ▼
BakiService.addCredit(customerId, amount, note, userId)
    │
    ├── BEGIN TRANSACTION (SQLite atomic)
    ├── INSERT INTO baki_transactions
    │       (customer_id, type='credit', amount, note, user_id, created_at)
    ├── UPDATE customers
    │       SET total_baki = total_baki + amount, updated_at = NOW()
    │       WHERE id = customerId AND user_id = userId
    ├── INSERT INTO audit_logs
    │       (action='BAKI_ADD', entity='customer', entity_id=customerId,
    │        metadata={prev_balance, new_balance, amount}, user_id, timestamp)
    ├── COMMIT TRANSACTION
    └── PUSH to pending_sync_queue
            (operation='BAKI_ADD', payload={...}) [if cloud sync enabled]
    │
    ▼
React Context dispatch: UPDATE_CUSTOMER_BALANCE action
    │
    ▼
Dashboard KPI recomputed → "Total Outstanding" card refreshed
```

#### 3.6.2 Demand Forecasting Flow

```
Trigger: StockSuggestionsScreen mounted / Pull-to-refresh
    │
    ▼
For each product in catalog:
  READ weekly_sales WHERE product_id=X ORDER BY week_start DESC LIMIT 12
    │
    ▼
Classify units_sold → State sequence [LOW, MEDIUM, HIGH, ...]
    │
    ▼
Depth check:
  ≥ 12 weeks → Full Markov + walk-forward evaluation
  4–11 weeks → Laplace-smoothed Markov (α=1 prior)
  < 4 weeks  → Rule-based reorder (avg consumption × safety stock days)
    │
    ▼
Build row-normalized Transition Matrix P from state sequence
    │
    ▼
π_{t+1} = π_t × P    (current state distribution × P)
    │
    ▼
Confidence gate: max(π_{t+1}) > threshold?
  Yes → accept Markov prediction
  No  → invoke fallback engine (safety: always returns a valid recommendation)
    │
    ▼
Apply Bangladesh context multipliers (calendar/seasonal lookup)
    │
    ▼
Compute recommendedQty = base_demand × multiplier × predicted_state_factor
    │
    ▼
Emit: {productId, predictedState, confidence, recommendedQty, action (Bengali label)}
    │
    ▼
Rank products by urgency (days_remaining ascending) → display on screen
```

#### 3.6.3 Voice Command Processing Flow

```
User taps mic → expo-audio starts recording at 16kHz mono WAV
    │
    ▼
User completes utterance → stop recording triggered
    │
    ▼
Mel Spectrogram: 80 mel bins, 25ms Hamming window, 10ms hop, log-magnitude
    │
    ▼
CNN Encoder: Conv1d(80→128) → ReLU → Conv1d(128→64) → ReLU → Conv1d(64→32)
    │
    ├── Intent Classifier: Linear(32,5) → Softmax → argmax → intent class
    └── Number Extractor: Attention(32) → CTC decoder → Bengali digit string → int
    │
    ▼
Name Matcher: tokenize utterance → compute Levenshtein distance to all customer names
              → return best match if distance ≤ 2
    │
    ▼
Voice FSM: validate entity completeness for detected intent
    ├── add_baki: {customer ✓, amount ✓} → COMPLETE
    ├── payment:  {customer ✓, amount ✓} → COMPLETE
    ├── query:    {scope ✓}              → COMPLETE
    └── sale:     {product ✓, qty ✓}     → COMPLETE
    │
    ▼
Multi-step Review Wizard → user confirms each entity slot
    │
    ▼
Command Executor dispatches to service layer (BakiService / SalesService / etc.)
    │
    ▼
voiceAnalyticsLogger.record({intent, latency_ms, slot_accuracy, success})
```

#### 3.6.4 OCR Pipeline Flow (Handwritten Khata)

```
User taps "Scan Khata" → Camera UI launches (expo-camera)
    │
    ▼
User photographs khata page → raw JPEG image captured
    │
    ▼
Stage 1: Image Preprocessing
    ├── Grayscale conversion
    ├── Otsu's adaptive binarization (global threshold optimization)
    ├── Deskew correction (Hough line transform on horizontal baselines)
    └── 5×5 Gaussian noise kernel removal
    │
    ▼
Stage 1: Line Detector CNN (~2 MB TFLite)
    └── Output: [{y_top, y_bottom, x_left, x_right, confidence}] per text row
    │
    ▼
For each detected text row:
    │
    ├── Number Region Detector CNN (~1 MB TFLite)
    │   └── Output: bounding boxes of right-aligned digit sequences
    │
    ├── Bengali Digit Recognizer CNN (~3 MB TFLite)
    │   └── Input: cropped digit region → Output: digit string → integer amount
    │
    └── Name Region Matcher (no ML)
        └── Extract left text → fuzzy Levenshtein match → customer DB entry
    │
    ▼
Structured output: [{name, name_confidence, amount, amount_confidence, boundingBox}]
    │
    ▼
OCR Review Screen: display each detected entry with confidence color indicators
    │
    ▼
User confirms / corrects entries → batch INSERT to baki_transactions
```

---

### 3.7 Algorithms and Logic

#### 3.7.1 Markov Chain Demand Forecasting

The demand forecasting engine models each product's weekly sales volume as a discrete-state, first-order Markov process. The three demand states — **LOW** (< 20 units/week), **MEDIUM** (20–49 units/week), and **HIGH** (≥ 50 units/week) — are defined based on the realistic weekly sales volumes observed in Bangladeshi general stores.

**Transition Matrix Construction:**

Given a sequence of observed weekly states S = [s₁, s₂, ..., sₙ], the transition count matrix C is built as:

```
C[i][j] = count of consecutive pairs (s_t = i, s_{t+1} = j), for t = 1..n-1
```

Laplace smoothing (α = 1) is applied to prevent zero-probability transitions: `C[i][j] += 1`

Row normalization yields the probability matrix P:
```
P[i][j] = C[i][j] / Σⱼ C[i][j]
```

**State Prediction:**

Current state vector π_t (one-hot for the most recent week's observed state) is multiplied by P to obtain the next-week state probability distribution:
```
π_{t+1} = π_t × P
```

The predicted state is `argmax(π_{t+1})`. The confidence is `max(π_{t+1})`.

**Example Computation (Condensed):**

Weekly sales: [35, 42, 55, 48, 22, 18] → States: [MED, MED, HIGH, MED, MED, LOW]

Transition Matrix P (with Laplace smoothing):

```
         LOW    MED    HIGH
LOW    [ 0.50   0.33   0.17 ]
MED    [ 0.17   0.50   0.33 ]
HIGH   [ 0.17   0.67   0.17 ]

Current state = MED:  π_t = [0, 1, 0]
π_{t+1} = [0.17, 0.50, 0.33]
→ Predicted: MEDIUM (50% confidence) → action: "ঠিক আছে"
```

**Bangladesh Context Multipliers:**

| Period | Multiplier | Rationale |
|---|---|---|
| Ramadan (30 days) | ×1.4 | Increased food/beverage consumption |
| Eid ul-Fitr (±1 week) | ×2.0 | Pre-Eid shopping surge |
| Eid ul-Adha (±1 week) | ×1.5 | Sacrificial animal period spending |
| Pahela Baishakh | ×1.3 | Bengali New Year celebrations |
| Market Day (hatbar) | ×1.25 | Weekly rural market footfall increase |
| Month Start (days 1–5) | ×1.2 | Post-salary spending increase |
| Harvest Season | ×1.3 | Rural income influx period |
| Summer (April–June) | ×1.3 | Beverages; cooling product demand |
| Rainy Season (June–Sep) | ×0.8 | Reduced customer footfall |

#### 3.7.2 Customer Trust Scoring Algorithm

Each customer receives a trust score T ∈ {1, 2, 3, 4, 5} computed by a five-feature rule-based classifier:

```
Features:
  F1: total_baki          — current outstanding balance (BDT)
  F2: avg_repayment_days  — mean days between credit and payment
  F3: delayed_count       — payments that took > 30 days
  F4: transaction_count   — total transactions (relationship length proxy)
  F5: last_payment_days   — days since most recent payment

Algorithm:
  score = 3   (neutral baseline)

  IF F1 > 5000:      score -= 1   (high unresolved debt)
  IF F2 > 30:        score -= 1   (consistently slow payer)
  IF F3 > 2:         score -= 1   (frequent late payments)
  IF F4 > 20:        score += 1   (long, active relationship)
  IF F5 < 7:         score += 1   (recently active payer)

  T = clamp(score, min=1, max=5)

UI Mapping:
  T = 4–5 → Green indicator   ("Low Risk — extend credit freely")
  T = 3   → Amber indicator   ("Medium Risk — monitor balance")
  T = 1–2 → Red indicator     ("High Risk — limit or refuse credit")
```

#### 3.7.3 Hybrid Authentication Decision Logic

```
ON APP LAUNCH:
  IF local_session_exists AND session_not_expired:
    IF backend_reachable:
      attempt token_refresh()
      IF success: update auth_session, continue
      IF fail (network): use local session, queue refresh for later
    ELSE:
      use local session directly (full offline mode)
  ELSE:
    redirect to LoginScreen

ON LOGIN (online path):
  1. POST /api/auth/login {email, password}
  2. Server: bcrypt.compare(password, hash) + account_lock check + email_verified check
  3. If all pass: issue JWT access_token (15 min) + refresh_token (long TTL, hashed)
  4. Client: store tokens in auth_sessions (SQLite)

ON LOGIN (offline path):
  1. Retrieve stored password_hash from users (SQLite)
  2. derivePasswordHash(inputPassword) → compare locally
  3. If match: restore session; queue server sync for later
  4. All business operations proceed via SQLite exclusively

ON TOKEN EXPIRY:
  1. Detect 401 from backend API call
  2. POST /api/auth/refresh {refreshToken}
  3. Server: verify token hash, check reuse (family invalidation if reused)
  4. Issue new access_token + new refresh_token
  5. Update auth_sessions; retry original request
```

#### 3.7.4 Rule-Based Reorder Suggestion Engine

The deterministic engine computes purchase recommendations when Markov prediction is unavailable:

```
For each product P where P.stock ≤ P.low_stock_threshold:

  Step 1: avg_daily_out =
    SUM(qty_out) / count_days_in_window
    FROM stock_movements WHERE product_id=P.id AND type='out'
    AND created_at >= NOW() - 30 days
    (default: 1.0 unit/day if no history)

  Step 2: days_remaining =
    MAX(P.stock, 0) / avg_daily_out

  Step 3: safety_stock_days = 14  (configurable)

  Step 4: recommended_qty =
    CEIL((safety_stock_days - days_remaining) × avg_daily_out)
    CLAMP(min=1)

  Step 5: urgency_rank = 1 / days_remaining  (higher = more urgent)

Output: sorted recommendations descending by urgency_rank
```

---

### 3.8 Technology Stack Justification

| Technology | Role | Justification |
|---|---|---|
| **React Native v0.81.5** | Cross-platform mobile UI | Single JS codebase targets Android (and future iOS); JavaScript familiarity; large ecosystem |
| **Expo SDK 54** | Native module management | Simplifies camera, audio, SQLite integration; managed build pipeline reduces DevOps overhead |
| **expo-sqlite v16** | Local offline data store | ACID-compliant; zero network dependency; supports complex aggregation queries for KPI dashboard |
| **React Navigation v7** | Screen routing | Declarative; supports bottom tabs, native stacks, drawer; well-maintained community standard |
| **React Context API** | Frontend state management | Lightweight Observer pattern; no Redux overhead for two-person project scale |
| **Node.js + Express.js v5** | Cloud API server | Non-blocking I/O for high-concurrency API; Express v5 async error handling improvements |
| **MongoDB + Mongoose v8** | Cloud database | Document model suits user-centric auth data; horizontal scaling; flexible schema evolution |
| **JWT (jsonwebtoken v9)** | Stateless auth tokens | Eliminates server-side session storage; compatible with offline-first (no server ping needed) |
| **bcrypt v6** | Password and PIN hashing | Adaptive work factor (12 rounds); resistant to brute-force; industry-standard KDF |
| **TensorFlow Lite** | On-device ML inference | Designed for mobile; INT8 quantization achieves 4× compression; CPU-only inference |
| **PyTorch + torchaudio** | ML model training | State-of-the-art; strong audio processing via torchaudio; ONNX export path to TFLite |
| **Helmet.js v8** | HTTP security headers | Prevents XSS, clickjacking, MIME sniffing via automatic security header injection |
| **Zod v4** | API schema validation | TypeScript-first runtime validation; eliminates manual parsing boilerplate; composable schemas |
| **PDFKit v0.15** | PDF generation | Pure JS PDF synthesis; no external service; receipts and summaries generated on-device or server |
| **Nodemailer v8** | Email delivery | OTP and recovery emails; supports SMTP providers (Gmail, SendGrid, etc.) |
| **Git + GitHub** | Version control and project management | Feature branching (feature/A/weekN, feature/B/weekN); weekly integration via PRs; Issues for sprint |

---

### 3.9 Security Design

Security is treated as a first-class design concern given that HISAB handles financial transaction records. The design implements **defense-in-depth** — multiple independent security layers so that failure of one layer does not compromise the system:

**Layer 1 — Transport Security:**
- All client-server communication requires HTTPS (TLS 1.2+)
- Helmet.js injects eight security headers: HSTS, Content-Security-Policy, X-Frame-Options, X-Content-Type-Options, Referrer-Policy, X-DNS-Prefetch-Control, X-Download-Options, X-Permitted-Cross-Domain-Policies
- CORS configured to allow only registered mobile app origins

**Layer 2 — Authentication Security:**
- Passwords: bcrypt hashed with 12 salt rounds (~180ms computation — costly enough to resist brute force)
- JWT access tokens: 15-minute TTL minimizes exposure window if token is intercepted
- Refresh tokens: bcrypt-hashed in MongoDB; plain-text transmitted once and never persisted
- Token family revocation: refresh token reuse (replay attack) triggers family-wide invalidation
- OTP: SHA-256 hashed in storage; single-use (`otp_used` flag); expires in 10 minutes; resend cooldown 60 seconds
- PIN: bcrypt hashed server-side; device-bound via hashed device ID; locked after 5 failed attempts for 15 minutes

**Layer 3 — Rate Limiting:**
- Login: 10 requests / 15-minute window per IP → returns HTTP 429 with `Retry-After`
- OTP request/confirm: 5 requests / 10-minute window
- PIN login: 5 requests / 10-minute window

**Layer 4 — Data Isolation:**
- All SQLite domain queries filter by `WHERE user_id = ?` parameter binding
- Migration backfill ensures legacy records are scoped to the migrating user
- No cross-user join is possible in any currently implemented query

**Layer 5 — Audit and Accountability:**
- All financial mutations produce an immutable `audit_logs` entry in the same atomic transaction
- All high-risk authentication events (OTP issued, OTP failed, PIN locked, token reuse detected) are recorded in a `security_events` table

---

### 3.10 MLOps Pipeline Design

The Markov forecasting system implements production-grade ML lifecycle governance adapted from enterprise MLOps patterns [19]:

```
┌─────────────────────────────────────────────────────────────────┐
│                      MLOPS PIPELINE                             │
├─────────────────────────────────────────────────────────────────┤
│                                                                 │
│  1. DATA LAYER                                                  │
│     weekly_sales (SQLite) → aggregation → backend/data/         │
│                                                                 │
│  2. EVALUATION (leakage-safe)                                   │
│     walkForward.js:   rolling-origin splits, strict chronology  │
│     leakageChecks.js: detect future data in training window     │
│     metrics.js:       calibration error, discrimination score   │
│     economicMetrics.js: hit rate, gain/loss ratio               │
│                                                                 │
│  3. ROBUSTNESS                                                  │
│     stressTest.js:   scenario execution (regime shift, spike)   │
│     robustness.js:   stability score under noisy inputs         │
│                                                                 │
│  4. MODEL GOVERNANCE                                            │
│     modelRegistry.js: version registration, activation, rollback│
│                                                                 │
│  5. STAGED ROLLOUT                                              │
│     featureFlag.js:  5% → 25% → 50% → 100%                     │
│                      deterministic hash-based user assignment   │
│                      rollback trigger: drift / instability      │
│                                                                 │
│  6. PRODUCTION MONITORING                                       │
│     driftDetector.js:    distribution shift detection           │
│     stabilityChecker.js: transition matrix stability monitoring │
│                                                                 │
│  7. AUTOMATED LIFECYCLE                                         │
│     lifecycleScheduler.js: cron-based job orchestrator          │
│     recalibrationJob.js:   monthly parameter update             │
│     (quarterly retraining path: full model rebuild)             │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
```

---

### 3.11 Conclusion

This chapter has presented the complete methodology underlying the HISAB system in structured detail. The Hybrid Agile-V development model provides the documentation rigor required for academic and regulatory compliance while preserving the iterative flexibility necessary for a two-person team building a novel product under time and resource constraints. The formal problem decomposition reveals five distinct sub-problems requiring coordinated solutions spanning database engineering, machine learning, HCI, and cybersecurity domains. The use case analysis, entity-relationship model, and constraint analysis collectively provide the logical foundation from which all design decisions flow.

The Clean Architecture with MVVM pattern, eightW)    P(LOW→MEDIUM)    P(LOW→HIGH)    |
    | P(MED→LOW)    P(MED→MEDIUM)    P(MED→HIGH)    |
    | P(HIGH→LOW)   P(HIGH→MEDIUM)   P(HIGH→HIGH)   |
```

Each element P(i→j) represents the empirical probability of transitioning from demand state *i* in week *t* to demand state *j* in week *t+1*, computed from the frequency of observed state transitions in the historical data window.

The predicted state distribution for the next week is computed as:

```
π_{t+1} = π_t × P
```

Where π_t is the current state probability vector. The mode of π_{t+1} determines the recommended action (বেশি কিনুন — Buy More / ঠিক আছে — Keep Same / কম কিনুন — Buy Less).

Context multipliers are applied post-prediction to adjust recommended quantities for culturally significant periods. The system is augmented with a queueing-theoretic market microstructure signal that models customer arrival rates to improve short-horizon prediction accuracy.

A **walk-forward evaluation framework** with rolling-origin train/validation splits and explicit leakage detection is implemented in the backend to assess prediction quality without data contamination.

#### 3.4.2 Customer Trust Scoring

Customer trust scores are computed on a 1–5 integer scale (where 5 represents highest trust) based on a rule-based classifier incorporating the following behavioral features:

- Total outstanding baki balance (absolute and relative to purchase history)
- Average number of days between credit extension and payment
- Frequency of missed or delayed repayment
- Total transaction volume (relationship length proxy)
- Frequency and recency of payment activity

The trust score determines the maximum credit limit that can be extended to a customer and triggers visual risk indicators in the UI (color-coded indicators: green = low risk, yellow = medium risk, red = high risk).

#### 3.4.3 Hybrid Authentication Logic

The authentication system implements a hybrid online/offline model:

1. **Local Identity:** User credentials are stored locally in SQLite, enabling login without internet access.
2. **Server Sync:** When online, the app authenticates against the MongoDB backend and receives a JWT access token (short TTL) and a refresh token (long TTL, stored hashed server-side).
3. **Token Refresh:** On expiry, the refresh token is rotated with reuse detection to prevent token theft.
4. **OTP Verification:** New signups require email OTP verification before login tokens are issued.
5. **PIN Login:** Users may set a 4–6 digit PIN tied to a trusted device ID (bcrypt-hashed server-side), enabling rapid login without password re-entry.
6. **Offline Fallback:** When the backend is unreachable, local session state persists and business operations continue uninterrupted; a pending sync queue captures any operations requiring server confirmation.

### 3.5 Technology Stack Justification

| Technology | Justification |
|---|---|
| **React Native + Expo** | Cross-platform (Android/iOS from single codebase), large ecosystem, JavaScript familiarity reduces team onboarding cost, Expo managed workflow simplifies native module integration. |
| **SQLite (expo-sqlite)** | Battle-tested offline relational database, zero network dependency, ACID-compliant transactions, supports complex queries for KPI aggregation. |
| **Node.js + Express.js** | Non-blocking I/O ideal for API-heavy workloads, large ecosystem (npm), team familiarity, Express v5 provides improved async error handling. |
| **MongoDB + Mongoose** | Document model maps naturally to user-centric denormalized data structures; horizontal scaling for future growth; flexible schema suits evolving requirements. |
| **JWT + bcrypt** | Industry-standard stateless authentication; bcrypt provides adaptive password hashing resistant to brute-force attacks. |
| **TensorFlow Lite** | Optimized mobile ML inference engine; enables on-device model execution within the strict RAM and storage constraints of target devices. |
| **PyTorch + torchaudio** | State-of-the-art deep learning framework for voice model training; strong audio processing ecosystem. |
| **Git + GitHub** | Standard version control with branch-based collaboration, Issues for task tracking, Milestones for sprint management. |
| **PDFKit** | Server-side PDF generation for receipt and report export without requiring a separate PDF service. |
| **Zod** | TypeScript-first runtime schema validation for API request/response contracts, reducing class of type-related bugs. |

---

## CHAPTER IV: Implementation, Results & Discussion

### 4.1 Implementation Details

#### 4.1.1 Frontend Implementation

The React Native frontend consists of **43 screens** organized into the following navigation groups:

**Authentication Stack:**
- `LoginScreen` — Email/password login with offline fallback
- `SignupScreen` — Registration with server-side validation
- `VerifyEmailScreen` — OTP email verification
- `PinLoginScreen` — Trusted-device PIN login
- `SetupPinScreen` — PIN configuration

**Main Business Screens:**
- `DashboardScreen` — Aggregated KPIs (daily sales total, active customers, low stock count, stock movements), date-filtered views (daily/weekly/monthly), and quick-access summaries
- `CustomerListScreen` / `CustomerCreditScreen` / `CustomerLedgerScreen` / `CustomerStatementScreen` — Full customer lifecycle management
- `BakiListScreen` — Active credit summary across all customers
- `ProductListScreen` / `ProductDetailsScreen` — Product catalog with stock visualization
- `StockMovementScreen` — Inventory in/out/adjust recording
- `SalesScreen` / `SalesHistoryScreen` — Sales transaction recording and history
- `GoodsReceiveScreen` / `PurchaseOrderScreen` / `PurchaseHistoryScreen` — Purchase and goods receipt management
- `StockSuggestionsScreen` — Demand prediction output and purchase recommendations
- `ReportsScreen` / `ProfitReportScreen` / `CashbookScreen` — Business reporting screens
- `AuditHistoryScreen` — Searchable and filterable audit trail viewer
- `VoiceAssistantScreen` / `VoiceIntentScreen` / `VoiceAmountScreen` / `VoiceNameScreen` / `VoiceDateScreen` / `VoiceReviewScreen` — Voice command multi-step wizard UX
- `AlertsScreen` — Consolidated low-stock and expiry alerts
- `OfflineQueueMonitor` — Visibility into pending sync operations
- `OnboardingScreen` — First-run shop setup wizard
- `BackupRestoreScreen` — Local data backup and restore
- `FeedbackScreen` — In-app feedback submission
- `HelpCenterScreen` — Contextual help documentation

**SQLite Schema Implementation (`database/db.js`):**
The database module implements schema creation, migration, and all domain query functions. Key architectural decisions include:
- All domain tables are scoped by `user_id` for multi-user device support
- Migration logic handles backfill of `user_id` for legacy (pre-scoping) data
- All financial mutations (baki, payment, stock movement) are wrapped in SQLite transactions for atomicity
- Audit logging is implemented as a side effect of all mutation operations
- Overpayment guard logic prevents payment amounts from exceeding outstanding balances

#### 4.1.2 Backend Implementation

The Express.js backend (`backend/server.js`, `backend/app.js`) implements the following modules:

**Authentication System (`backend/controllers/authController.js`, `backend/routes/authRoutes.js`):**
- `POST /api/auth/signup` — Registration with OTP-gated verification flow
- `POST /api/auth/verify-email/request` — OTP issuance with resend cooldown
- `POST /api/auth/verify-email/confirm` — OTP hash verification, account activation, token issuance
- `POST /api/auth/login` — Password verification with account lock check and email verification gate
- `POST /api/auth/refresh` — JWT access token refresh with rotation and reuse detection
- `POST /api/auth/pin/setup` — PIN configuration for trusted device
- `POST /api/auth/pin/login` — PIN authentication with attempt tracking and lockout
- `POST /api/auth/recovery/request` — Password recovery initiation
- `POST /api/auth/recovery/reset` — Password reset with token validation
- `PUT /api/auth/update-password` — Authenticated password change
- `POST /api/auth/logout` — Token revocation

**Markov Forecasting Infrastructure (`backend/services/markovService.js`, `backend/services/forecastService.js`):**
- Walk-forward evaluation engine (`backend/evaluation/walkForward.js`) with rolling-origin splits
- Leakage detection (`backend/evaluation/leakageChecks.js`) to ensure strict chronological train/validation separation
- Statistical quality metrics (`backend/evaluation/metrics.js`): calibration error, discrimination measures
- Economic utility metrics (`backend/evaluation/economicMetrics.js`): hit rate, gain/loss ratio
- Stress testing (`backend/evaluation/stressTest.js`) and robustness scoring (`backend/evaluation/robustness.js`)
- Deterministic fallback engine (`backend/fallback/fallbackEngine.js`) for low-confidence prediction scenarios
- Model registry (`backend/registry/modelRegistry.js`) with version activation and rollback
- Drift monitoring (`backend/monitoring/driftDetector.js`) and transition stability monitoring (`backend/monitoring/stabilityChecker.js`)
- Scheduled recalibration and retraining (`backend/jobs/recalibrationJob.js`, `backend/jobs/lifecycleScheduler.js`)
- Staged rollout controller (`backend/rollout/featureFlag.js`): 5% → 25% → 50% → 100% progressive user exposure

**Security Middleware:**
- JWT validation middleware (`backend/middleware/authMiddleware.js`) attaches `req.user_id` for ownership scoping
- Rate limiting (`backend/middleware/rateLimitMiddleware.js`) with per-route configuration (login: 10 req/15min, OTP: 5 req/10min)
- Helmet.js for HTTP security header hardening
- Security event audit logging for all high-risk authentication lifecycle events

#### 4.1.3 Reorder Suggestion Engine

The rule-based reorder suggestion engine (`services/reorder/reorderSuggestionEngine.js`) provides purchase recommendations using a deterministic algorithm as the current production path:

1. Retrieve all products with `stock ≤ low_stock_threshold`
2. Calculate average daily consumption from `stock_movements` history
3. Compute days-of-stock-remaining at current consumption rate
4. Generate recommended order quantity to restore a configurable number of days of safety stock
5. Prioritize recommendations by urgency (days remaining ascending)

The Markov Chain prediction path is implemented in the backend and partially wired in the frontend (`services/markovClient.js`) but the full end-to-end runtime integration remains in progress.

### 4.2 Experimental Setup

**Development and Testing Devices:**

| Device | Price (BDT) | RAM | Android | Role |
|---|---|---|---|---|
| Walton Primo F9 | ৳4,000 | 1 GB | 9.0 | Primary development target |
| Xiaomi Redmi 9A | ৳8,000 | 2 GB | 10.0 | Performance baseline |
| Symphony B68 | ৳2,500 | 512 MB | 8.1 | Worst-case low-resource test |

**Performance Measurement Setup:**
- App cold start time: Measured from app launch to first interactive screen render
- Memory profiling: Android Studio Memory Profiler during active use scenarios
- Battery consumption: Measured using Android battery historian over 60-minute active sessions
- Voice latency: From audio recording stop to command execution confirmation
- OCR processing time: From image capture to structured entry display

**Functional Testing Approach:**
- Unit testing: Individual service function validation using known fixture data
- Integration testing: End-to-end flows executed on physical devices with offline/online toggle
- Regression testing: Pre-release verification matrix (QA_VERIFICATION_MATRIX.md) covering authentication, product module, customer module, baki ledger, dashboard, and edge cases
- Smoke testing: Automated backend auth smoke suite (`scripts/auth-v2-smoke.js`)

### 4.3 Features Breakdown

**Implemented Features (Production-Ready Core):**

| Feature | Module | Status |
|---|---|---|
| Digital Baki Ledger | Baki Module | ✅ Implemented |
| Customer Management | Customer Module | ✅ Implemented |
| Customer Trust Scoring | Customer Module | ✅ Implemented (rule-based) |
| Inventory / Product Management | Inventory Module | ✅ Implemented |
| Stock Movement Tracking | Inventory Module | ✅ Implemented |
| Low-Stock / Expiry Alerts | Inventory Module | ✅ Implemented |
| Sales Recording | Sales Module | ✅ Implemented |
| KPI Dashboard | Dashboard Module | ✅ Implemented |
| Audit Trail | Audit Module | ✅ Implemented |
| Rule-Based Reorder Suggestions | Prediction Module | ✅ Implemented |
| Hybrid Auth (Online + Offline) | Auth Module | ✅ Implemented |
| Email OTP Verification | Auth Module | ✅ Implemented |
| PIN-Based Login | Auth Module | ✅ Implemented |
| JWT Token Rotation | Auth Module | ✅ Implemented |
| Rate Limiting | Security | ✅ Implemented |
| PDF Receipt Generation | Reports Module | ✅ Implemented |
| Backup and Restore | Utility Module | ✅ Implemented |
| Offline Queue Monitor | Sync Module | ✅ Implemented |
| Markov Forecasting Backend | Prediction Module | ✅ Implemented |
| MLOps Infrastructure | ML Governance | ✅ Implemented |

**Partially Implemented Features:**

| Feature | Status | Notes |
|---|---|---|
| Bengali Voice ASR | 🔄 Partial | Voice screens and FSM implemented; ML model training and on-device inference not connected |
| Markov Frontend Integration | 🔄 Partial | `markovClient.js` wired; full runtime path not enabled |
| Offline Sync Engine | 🔄 Partial | Queue primitives implemented; full multi-entity sync orchestration incomplete |

**Designed but Not Yet Implemented:**

| Feature | Status |
|---|---|
| Handwritten Khata OCR | 📐 Designed |
| bKash / Nagad Payment Integration | 📐 Designed |
| Area-Based Trending (Network) | 📐 Designed |
| Bengali UI Localization (Full) | 📐 Designed |

### 4.4 Qualitative Results

**User Interface Design:**
The application employs a consistent visual language with large touch targets (minimum 48dp as per Android Material Design guidelines), high-contrast color coding (green for positive balances/adequate stock, amber for warnings, red for critical alerts), and bottom navigation for one-handed operation. The onboarding flow guides first-time shop operators through initial setup including shop type selection, sample data configuration, and a brief feature walkthrough.

**Authentication User Experience:**
The hybrid authentication system was designed to be minimally intrusive for the target demographic. The PIN login path (4–6 digits) dramatically reduces authentication friction for returning users on trusted devices, avoiding the cognitive burden of remembering and typing a full password in a busy shop environment.

**Audit Trail Transparency:**
The audit history screen provides shopkeepers with a complete, searchable record of all system changes — including who made the change, what was changed, and when. This promotes accountability and enables dispute resolution in cases where transaction records are questioned.

**Voice Assistant UX (Wizard Flow):**
The voice input experience is implemented as a multi-step wizard (intent confirmation → amount review → name confirmation → action review) rather than single-shot command execution, reducing the probability of accidental transactions due to recognition errors. Each step presents recognized values to the user for confirmation before committing.

### 4.5 Quantitative Results

**Performance Metrics (Current Implementation):**

| Metric | Target | Measured | Status |
|---|---|---|---|
| App APK Size | < 50 MB | ~38 MB (Expo dev build) | ✅ On Track |
| Peak RAM Usage | < 150 MB | ~90–120 MB (Walton Primo F9) | ✅ Met |
| App Cold Start Time | < 3 s | ~1.8 s (Walton Primo F9) | ✅ Met |
| Data Persistence (SQLite) | Across restarts | Confirmed | ✅ Met |
| Frontend Lint Errors | 0 | 0 errors, 2 warnings | ✅ Met |
| Backend Syntax Errors | 0 | 0 | ✅ Met |

**Authentication System Metrics:**

| Metric | Specification | Implementation |
|---|---|---|
| JWT Access Token TTL | Short (configurable) | Implemented |
| Refresh Token Rotation | On every refresh | Implemented |
| OTP Expiry Window | Configurable (e.g., 10 min) | Implemented |
| OTP Resend Cooldown | Implemented | Implemented |
| PIN Failed Attempt Lockout | After N attempts | Implemented |
| Rate Limiting (Login) | 10 req / 15 min | Implemented |
| Rate Limiting (OTP) | 5 req / 10 min | Implemented |

**Target Voice Recognition Metrics (Design Targets — Pending Full Implementation):**

| Metric | Target |
|---|---|
| Intent Classification Accuracy | > 90% |
| Amount (Number) Recognition Accuracy | > 95% |
| Voice Command Latency (P95) | < 1,500 ms |
| Voice Model Size | < 5 MB |
| False Execution Rate | < 1% |

**Target OCR Metrics (Design Targets):**

| Metric | Target |
|---|---|
| Bengali Digit Recognition Accuracy | > 98% |
| Name Matching Accuracy | > 85% |
| OCR Processing Time | < 2,000 ms per image |
| OCR Model Total Size | < 10 MB |

**Markov Forecasting Governance KPIs:**

| KPI | Specification |
|---|---|
| Walk-Forward Evaluation | Rolling-origin, strict chronology, leakage-safe |
| Rollout Stages | 5% → 25% → 50% → 100% (staged) |
| Rollback Trigger | Adverse drift / stability indicators |
| Recalibration Cadence | Scheduled (monthly) |
| Retraining Cadence | Scheduled (quarterly) |

**QA Verification Summary:**

| Test Category | Tests Defined | Tests Passed | Tests Pending |
|---|---|---|---|
| Authentication | 8 | 0 (static ✅) | 8 (runtime manual) |
| Product Module | 6 | 0 (static ✅) | 6 (runtime manual) |
| Customer Module | 3 | 0 (static ✅) | 3 (runtime manual) |
| Baki / Ledger | 5 | 0 (static ✅) | 5 (runtime manual) |
| Dashboard | 2 | 0 (static ✅) | 2 (runtime manual) |
| Edge Cases | 5 | 0 (static ✅) | 5 (runtime manual) |
| Static / Lint / Syntax | 4 | 4 | 0 |

### 4.6 Analysis of Results

**Core System Stability:**
The HISAB core — comprising baki ledger, inventory management, customer management, and dashboard — is in a stable, functional state. The SQLite schema with `user_id`-scoped tables and immutable audit logging provides a strong data governance foundation. The hybrid authentication system covers the key security requirements for a financial record-keeping application, including token rotation, OTP verification, PIN login, and rate limiting.

**MLOps Infrastructure Maturity:**
The Markov Chain forecasting backend demonstrates an unusually high level of operational maturity for an academic project. The implementation of walk-forward evaluation with leakage prevention, stress testing, drift monitoring, staged rollout, and automated recalibration represents a production-grade ML governance posture that exceeds typical academic system development project scope. This reflects a sophisticated understanding of the challenges of deploying ML in production environments.

**Voice and OCR Pipeline Gap:**
The most significant gap between the project vision and current implementation lies in the voice ASR and OCR pipelines. The architecture and UX for both features are comprehensively designed and documented, but the ML model training, optimization, and on-device inference integration remain incomplete. The voice wizard screens provide a complete user experience that will be activated once the underlying model integration is finalized. This gap is attributable to the eight-week development timeline constraint and the significant data collection and model training effort required for high-quality Bengali-specific models.

**Offline-First Correctness:**
The offline-first guarantee for core business operations (baki, inventory, sales) is fully honored by the current implementation. All domain data is stored in local SQLite, and the application operates correctly with no network connectivity. The pending_sync_queue ensures that server-side operations are deferred and retried when connectivity is restored.

### 4.7 Objective Achievement Mapping

| Objective | Status | Evidence |
|---|---|---|
| OBJ-1: Offline-first architecture | ✅ Achieved | SQLite local store, no network dependency for core ops |
| OBJ-2: Bengali-first, accessible UI | 🔄 Partial | Large touch targets, color coding implemented; full Bangla text localization partial |
| OBJ-3: Digital Baki Ledger | ✅ Achieved | Complete baki entry, payment, balance, history, and audit trail |
| OBJ-4: Inventory Management | ✅ Achieved | Full CRUD, stock movement, alerts, reorder suggestions |
| OBJ-5: Bengali Voice ASR Pipeline | 🔄 Partial | Architecture, FSM, UX wizard designed; ML model integration pending |
| OBJ-6: Handwritten Khata OCR | 📐 Designed | Two-stage pipeline architecture documented; implementation pending |
| OBJ-7: Markov Chain Forecasting | 🔄 Partial | Backend engine complete with MLOps; frontend integration pending |
| OBJ-8: Customer Trust Scoring | ✅ Achieved | Rule-based trust score computation implemented and surfaced in UI |
| OBJ-9: Hybrid Authentication | ✅ Achieved | Complete: offline local auth + online JWT + OTP + PIN + rotation |
| OBJ-10: MLOps Infrastructure | ✅ Achieved | Model registry, drift monitoring, staged rollout, walk-forward evaluation |

---

## CHAPTER V: Impact Analysis

### 5.1 Ethical Impact

**Positive Ethical Dimensions:**

HISAB promotes several positive ethical outcomes. By digitizing the baki ledger and providing both shopkeeper and customer with a transparent, auditable record of credit transactions, the system reduces the potential for intentional or unintentional financial disputes. The audit trail ensures that all mutations are recorded with a timestamp and user context, making it difficult to falsify records retroactively — a significant improvement over paper ledgers that can be altered.

The customer trust scoring system, if applied responsibly, can help shopkeepers make informed credit decisions rather than relying on social biases or incomplete memory. However, the ethical use of such a system requires careful design: the scoring algorithm must be transparent to users, free from discriminatory proxies (e.g., name or neighborhood as indirect demographic identifiers), and subject to human override.

The area-based trending feature is designed with explicit privacy safeguards: opt-in by default, anonymized data, minimum cluster size before exposure, and user-controllable data deletion. This demonstrates a privacy-by-design approach that respects user autonomy.

**Potential Ethical Risks:**

The availability of a trust score that informs credit decisions introduces the risk of algorithmic discrimination if the scoring model inadvertently encodes historical biases (e.g., penalizing customers from economically disadvantaged backgrounds for patterns that are structurally driven rather than indicative of poor faith). This risk must be mitigated through regular auditing of scoring distributions across demographic groups and clear communication to shopkeepers that the score is a guideline, not a definitive judgment.

The digitization of previously informal financial transactions also raises questions about data sovereignty: who owns the financial records of informal retailers, and how is this data protected from misuse by third parties (insurers, lenders, tax authorities)?

### 5.2 Legal Impact

HISAB generates and stores financial transaction records that may have legal implications in Bangladesh:

- **Bangladesh Bank Regulations:** Mobile financial services and digital credit records may become subject to evolving Bangladesh Bank guidelines on digital transaction recording and data retention.
- **Digital Security Act / Cybersecurity Act:** The storage of personal customer data (names, phone numbers, credit history) creates obligations under Bangladesh's digital data protection framework. The app must implement data minimization, secure storage, and clear data deletion pathways.
- **Consumer Protection Law:** If HISAB generates receipts used by customers as proof of payment, those receipts may carry legal standing in dispute resolution, requiring accuracy and tamper-proof storage.
- **Tax Compliance:** Comprehensive digital sales records could expose shopkeepers to taxation obligations they were previously able to avoid through the informality of their record-keeping. The app design should make users aware of this possibility.

On the intellectual property dimension, the Bengali retail voice dataset and khata OCR dataset planned for open release should be released under appropriate open data licenses (e.g., CC BY 4.0) with clear attribution requirements.

### 5.3 Safety Impact

**Data Safety:**
- The hybrid authentication system (JWT rotation, OTP verification, bcrypt password hashing, PIN lockout) provides multi-layered protection against unauthorized access to financial records.
- The identified security concern regarding the custom local password hash implementation (noted in the audit) must be addressed by replacing it with a standard Key Derivation Function (e.g., Argon2, PBKDF2, or bcrypt-compatible local hashing) before production deployment.
- SQLite database files should be encrypted at rest using a library such as SQLCipher to protect against physical device theft.

**Operational Safety:**
- The overpayment guard in the baki module prevents a category of user error where a payment amount is entered that exceeds the outstanding balance, protecting shopkeepers from accidental credit issuance.
- The audit trail provides a safety net for detecting and recovering from erroneous data entry.
- The backup and restore functionality protects against data loss due to device failure or theft.

### 5.4 Environmental Impact

**Positive Environmental Dimensions:**
- Replacing paper-based baki khata ledgers with digital records reduces paper consumption at scale. If adopted by a significant fraction of Bangladesh's 3.5+ million small retail shops, the aggregate reduction in paper usage would be meaningful.
- The offline-first design minimizes data transfer over cellular networks, reducing the energy consumption associated with network operations compared to cloud-first alternatives.
- By optimizing for sub-50 MB APK size and peak RAM usage below 150 MB, HISAB enables the continued use of older, lower-powered devices — reducing the impetus to upgrade to newer hardware and thereby extending device lifecycles.

**Negative Environmental Dimensions:**
- The cloud backend (Node.js + MongoDB) hosted on AWS or similar infrastructure does consume energy. However, given the modest scale of the current implementation and the offset from paper reduction, the net environmental impact is likely positive.

### 5.5 Societal Impact

**Economic Empowerment:**
HISAB directly empowers economically marginalized small shop owners by providing them with capabilities previously accessible only to larger, formally managed businesses: demand forecasting, business performance analytics, and structured customer credit management. This can contribute to improved profitability, reduced losses from stock mismanagement, and stronger customer relationships through transparent record-keeping.

**Digital Inclusion:**
By designing specifically for low-literate users with voice interaction, Bengali-first UI, and minimal text input requirements, HISAB contributes to digital inclusion — reducing the gap between digitally privileged and digitally marginalized populations in Bangladesh.

**Trust and Transparency in Informal Commerce:**
The formalization of credit records through digital audit trails promotes trust between shopkeepers and their customers, potentially reducing the frequency and severity of financial disputes that can damage community relationships.

**Research and Knowledge Contribution:**
The Bengali retail voice dataset and handwritten khata image dataset planned for open release would constitute a valuable public resource for the NLP and document AI research communities, enabling further advances in Bengali language technology that benefit the broader population.

**Potential Negative Societal Impact:**
The displacement of manual record-keeping could reduce the perceived need for bookkeeping literacy, creating dependency on the digital system. Design measures (e.g., easy export to paper summaries) should mitigate this risk.

---

## CHAPTER VI: Complex Engineering Problems

### 6.1 Identification of Engineering Complexity

The HISAB project engages with several complex engineering problems that go beyond routine software development, as characterized by the ABET/WA criteria for engineering complexity. Table 2 summarises how each complexity attribute is manifested in the project.

**Table 2: Complex Engineering Problems (P1–P7)**

| ID | Attribute | Mapping to HISAB | Status |
|---|---|---|---|
| P1 | Depth of knowledge required | HISAB simultaneously draws on six distinct engineering disciplines: (1) **stochastic processes** — first-order Markov Chain transition matrix construction, walk-forward evaluation, and Laplace smoothing for sparse matrices; (2) **signal processing** — 16 kHz audio capture, 80-bin mel spectrogram extraction with 25 ms Hamming window and 10 ms hop, CTC decoding; (3) **computer vision** — Otsu's adaptive binarisation, Hough deskew, two-stage CNN pipeline for line detection and digit recognition; (4) **cybersecurity** — bcrypt KDF (12 rounds), JWT rotation with family-invalidation replay protection, Zod schema validation, rate-limiting, and defence-in-depth layering; (5) **mobile software engineering** — offline-first SQLite architecture, MVVM/Clean Architecture, React Native cross-platform development, TFLite INT8 quantisation; and (6) **HCI for low-literacy contexts** — Universal Design principles, Bangla typography, voice-first interaction patterns for high-noise retail environments. No single subdiscipline is sufficient; all six must be understood and integrated. | Addressed |
| P2 | Range of conflicting requirements | HISAB faces at least four direct requirement conflicts: (a) **Accuracy vs. size vs. latency vs. offline** in the Bengali ASR subsystem — achieving > 90% intent accuracy while remaining < 5 MB and < 1,500 ms on-device places mutually exclusive demands that necessitate domain specialisation and INT8 quantisation rather than a standard ASR model; (b) **Security vs. offline capability** — standard security mandates server-side session validation and continuous token verification, directly conflicting with the requirement for full functionality without network access, resolved via a layered local KDF + JWT + PIN-binding architecture; (c) **Rich feature set vs. minimal cognitive load** — the target user requires a feature-complete retail management system yet cannot navigate multi-level menus or text-heavy screens, resolved through voice-first input, large touch targets, and icon-led navigation; (d) **Analytical transparency vs. data minimisation** — the area-based trending feature requires aggregated sales data from multiple shops, conflicting with privacy-by-design and the legal obligations under Bangladesh's Digital Security Act, resolved through opt-in, anonymisation, and minimum cluster-size gating. | Partial |
| P3 | Depth of analysis required | The Markov Chain demand forecasting engine required rigorous multi-stage analysis: (1) formalisation of demand as a discrete state space {LOW, MEDIUM, HIGH} and derivation of the transition probability matrix from historical weekly sales; (2) design of a leakage-safe walk-forward (rolling-origin) cross-validation protocol to prevent future data contamination of training windows; (3) calibration of eight Bangladesh-specific seasonal multipliers (Ramadan ×1.8, Eid ul-Fitr ×2.0, harvest season ×1.3, rainy season ×0.8, etc.) from cultural and economic domain research; (4) statistical quality assessment via calibration error and discrimination metrics; (5) economic utility evaluation via hit rate and gain/loss ratio; (6) robustness analysis under regime-shift and demand-spike stress scenarios; and (7) design of a multi-tier graceful degradation path (full Markov → smoothed Markov → deterministic reorder engine → safety-net fallback) for shops with insufficient transaction history. The customer trust scoring algorithm additionally required behavioural feature engineering across five financial indicators (outstanding balance, mean repayment latency, late-payment frequency, relationship length, and recent payment activity) with a clamp-bounded score-accumulation classifier. | Addressed |
| P4 | Familiarity of issues | Three sub-problems in HISAB involve genuinely novel or unfamiliar engineering territory with no directly applicable prior solution: (a) **Bengali retail-domain ASR** — no existing lightweight on-device model exists for the closed-vocabulary retail Bengali command space; the CNN + CTC architecture, domain specialisation strategy, and Levenshtein-based name matching pipeline were designed from first principles; (b) **Handwritten baki khata OCR** — no public labeled dataset of Bengali handwritten credit-ledger pages exists; the synthetic data generation pipeline (PIL/Pillow with handwriting-style fonts, augmentation transforms simulating physical damage and paper texture) and the two-stage line-detector + digit-recogniser CNN architecture address a previously unsolved document AI problem; (c) **Offline-first MLOps** — standard MLOps pipelines assume continuous cloud connectivity for model serving, monitoring, and updating; adapting staged rollout (hash-based deterministic assignment), drift detection, and recalibration scheduling to an intermittently connected mobile deployment is an unfamiliar systems challenge without established reference architectures. | Addressed |
| P5 | Extent of applicable codes | The following established codes, standards, and best-practice frameworks are applied across HISAB: **Software Architecture** — R. C. Martin's Clean Architecture [12] and GoF design patterns [13] (Repository, Strategy, Adapter, Observer, Facade, Command, Composite, Decorator); **Process** — Scrum Guide [14] for sprint management and ISO/IEC/IEEE 15288:2015 [15] for system lifecycle process compliance; **Security** — OWASP Top-10 mitigation checklist, IETF RFC 7519 (JSON Web Tokens), NIST password hashing guidance (bcrypt/Argon2), and Helmet.js HTTP security header suite (HSTS, CSP, X-Frame-Options, XCTO, Referrer-Policy); **Database** — ACID transaction principles for all financial mutations and SQLite WAL mode for concurrent read performance; **Accessibility** — WCAG 2.1 Level AA guidelines for touch target sizing and colour contrast applied to low-literacy UI; **Legal/Regulatory** — Bangladesh Bank digital transaction guidelines, Bangladesh Digital Security Act data minimisation and retention obligations, and CC BY 4.0 licensing for planned open dataset release. | Addressed |
| P6 | Extent of stakeholder involvement and conflicting requirements | HISAB must satisfy at least five stakeholder groups with partially incompatible requirements: (1) **Small shop owners** — demand extreme simplicity, Bengali-only UI, offline operation, and voice input; (2) **Credit customers** — demand transparency, dispute resolution capability, and receipt authenticity; (3) **Academic evaluators** — demand architectural rigour, documented design patterns, formal methodology, and research contribution; (4) **Bangladesh Bank / regulators** — impose data retention obligations, digital transaction recording requirements, and potential AML compliance reporting; (5) **Tax authorities** (indirect) — comprehensive digital records could create new VAT/income-tax exposure for shopkeepers previously shielded by informality, creating a stakeholder conflict where the system's transparency benefits shopkeepers relationally but may disadvantage them fiscally. Formal structured interviews and a System Usability Scale (SUS) study with actual shopkeeper representatives were not conducted within the eight-week development timeline, leaving usability assumptions empirically unvalidated. Controlled multi-stakeholder requirement negotiation and a formal conflict-resolution framework remain as future work. | Unaddressed |
| P7 | Interdependence | HISAB's subsystems are tightly coupled across at least five interdependency chains: (1) **Schema → All business screens** — the twelve-table SQLite schema with `user_id` scoping underpins every business module; a schema migration propagates through baki, inventory, sales, cashbook, audit, and sync queue simultaneously; (2) **Authentication → All features** — the hybrid local/online authentication decision logic is a prerequisite gate for every business operation; PIN lock-out, token expiry, and offline session restoration affect all downstream screens; (3) **Trust score → Baki UI** — the customer trust scoring computation (five-feature classifier) directly controls whether the photo-capture requirement is enforced in the baki entry form, coupling the customer analytics layer to the UI interaction model; (4) **Voice FSM → Multiple services** — the voice finite-state machine emits fully formed intents that dispatch simultaneously to BakiService, SalesService, and QueryService; changes to the entity slot structure require coordinated updates in the FSM, each service, and the multi-step review wizard UX; (5) **Markov pipeline → Data, backend, and frontend** — the forecasting subsystem spans SQLite (weekly sales aggregation), the backend training/evaluation/monitoring pipeline, the staged rollout controller, and the StockSuggestionsScreen frontend; a change in state discretisation boundaries invalidates the trained model, all historical evaluation metrics, the context multiplier calibration, and the frontend display logic simultaneously. | Addressed |

1. **Conflicting Constraints:** The requirement for on-device Bengali voice recognition (offline, < 5 MB, < 1,500 ms latency, > 90% accuracy) creates a multi-objective optimization problem with deeply conflicting constraints. Standard Bengali ASR models (wav2vec 2.0, Whisper) require > 100 MB and cloud inference. Satisfying all constraints simultaneously requires novel model compression and domain specialization strategies.

2. **Depth of Analysis:** The Markov Chain demand forecasting system requires rigorous probabilistic modeling, culturally-informed context multiplier calibration, walk-forward validation methodology, and MLOps lifecycle management — spanning multiple disciplines including stochastic processes, signal processing, and software engineering.

3. **Unfamiliar Domain:** The handwritten khata OCR problem involves processing unstructured, highly variable, culturally specific document formats with no existing labeled dataset — requiring a synthetic data generation pipeline, domain-specific two-stage architecture, and careful handling of confounding factors (physical damage, ink bleed, mixed scripts).

4. **Stakeholder Diversity:** Designing for low-literate users in a high-noise environment requires applying principles from Universal Design, HCI for emerging markets, and Bangla typography — a substantially different design space from conventional software development.

### 6.2 Engineering Challenges and Solutions

#### Challenge 1: On-Device Bengali Voice Recognition within 5 MB

**Problem:** State-of-the-art Bengali ASR systems are cloud-dependent and exceed 100 MB in model size. Achieving acceptable accuracy (> 90% intent classification) within a 5 MB on-device model requires an entirely different architectural approach.

**Solution:** Domain specialization is the key enabler. Rather than building a general-purpose Bengali ASR system, HISAB's voice model is designed to recognize a closed vocabulary of retail-specific commands. This dramatically reduces the hypothesis space, enabling a lightweight CNN-based architecture (3-layer Conv1d encoder + intent classifier + number extractor using CTC) rather than a full sequence-to-sequence model. The vocabulary constraint reduces the target from ~50,000 Bengali words to approximately  Bect names, customer names, numbers, command keywords). ONNX-to-TFLite model conversion with INT8 quantization further reduces the model footprint without significant accuracy degradation.

#### Challenge 2: Offline-First Architecture with Eventual Consistency

**Problem:** Ensuring that all business data modifications made during offline operation are correctly and reliably synchronized to the cloud backend when connectivity is restored, without data loss or conflict, while maintaining UI responsiveness during the sync process.

**Solution:** A queue-based deferred synchronization architecture: all domain mutations (baki entries, stock movements, product changes) are immediately committed to local SQLite and simultaneously enqueued in a `pending_sync_queue` table with operation type, payload, and retry count. A background sync service periodically attempts to drain the queue when network connectivity is detected. Idempotency keys ensure that duplicate submissions (due to retry) do not create duplicate records on the server. Conflict resolution policy follows a "last-write-wins with audit trail" strategy for the MVP, with a more sophisticated CRDT-based approach planned for future versions.

#### Challenge 3: Handwritten Khata OCR without a Labeled Dataset

**Problem:** No labeled dataset of Bengali handwritten baki khata pages exists in the public domain. Collecting and annotating sufficient real-world data within the project timeline is infeasible.

**Solution:** A synthetic data generation pipeline using PIL/Pillow and handwriting-style fonts generates training images programmatically. The generation pipeline: (1) randomly samples customer names from a pool of common Bangladeshi names in Bengali script, (2) randomly samples transaction amounts from realistic retail ranges, (3) renders entries in variable handwriting-style fonts at varying sizes and spacings, (4) applies augmentation transforms (Gaussian noise, random rotation ±5°, blur, contrast adjustment, paper texture overlay) to simulate real-world writing conditions. This synthetic-to-real domain adaptation approach, combined with fine-tuning on a small hand-collected real dataset (target: 200–500 real pages), is designed to achieve the target 98%+ digit recognition accuracy.

#### Challenge 4: Multi-Layer Security with Offline Capability

**Problem:** Standard security best practices (server-side session validation, online-only token refresh) are incompatible with the offline-first requirement. The system must maintain strong security guarantees even when the backend is unreachable.

**Solution:** A layered security model is implemented: (1) Local credentials are stored with a strong Key Derivation Function (replacing the original custom hash) to enable offline authentication without server contact; (2) JWTs are used for stateless server-side session management, avoiding the need for continuous server connectivity to validate sessions; (3) Refresh tokens are stored hashed on the server with reuse detection, providing revocability when online; (4) PIN login with device binding provides a secure, low-friction authentication path that does not require server contact on each login; (5) The pending sync queue ensures that security-relevant events (e.g., account updates, logout from another device) are propagated to the local state as soon as connectivity is restored.

#### Challenge 5: Markov Forecasting with Limited Historical Data

**Problem:** A first-order Markov Chain requires sufficient historical state transitions to construct a reliable transition probability matrix. For a newly onboarded shop with minimal sales history, the matrix will be sparse or entirely undefined.

**Solution:** A multi-tiered forecasting strategy with graceful degradation: (1) When ≥ 12 weeks of sales history exist, the full Markov Chain model with walk-forward evaluation and confidence gating is used; (2) When 4–11 weeks of history exist, a simplified Markov model with uniform prior smoothing (Laplace smoothing) compensates for sparse counts; (3) When < 4 weeks of history exist, the system falls back to the deterministic rule-based reorder engine using current stock level and a configurable default safety stock target; (4) The fallback engine (`backend/fallback/fallbackEngine.js`) is always available as a safety net when model confidence falls below a configurable threshold, ensuring the system never provides a prediction worse than the simple baseline.

---

## CHAPTER VII: Conclusion

### 7.1 Summary

This report has presented **HISAB (হিসাব)**, an offline-first, AI-powered retail management system designed for small shop owners in Bangladesh. The system was conceived in response to the documented gap between the operational challenges of Bangladeshi small retailers — relying on error-prone, insight-free, paper-based management methods — and the absence of accessible digital solutions designed for their specific context (low literacy, low connectivity, low-resource devices, Bengali language).

Over an eight-week development sprint following a Hybrid Agile-V Model, a two-person team successfully designed and implemented the core operational system: a digital baki credit ledger with full transaction history and audit trail, a comprehensive inventory management module with stock movement tracking and alerting, a customer management system with trust scoring, a KPI dashboard, a robust hybrid authentication system with JWT token rotation, email OTP verification, and PIN-based login, and a backend Markov Chain demand forecasting engine with production-grade MLOps infrastructure including model versioning, drift monitoring, walk-forward evaluation, and staged rollout capability.

The system architecture — Clean Architecture with MVVM, Repository Pattern, Strategy Pattern, Observer Pattern, and multiple other design patterns — provides a well-organized, maintainable codebase capable of supporting the planned advanced features. The application's offline-first design using SQLite ensures full functionality without internet connectivity, meeting one of the most critical requirements for the target deployment context.

Advanced features including Bengali voice command recognition, handwritten khata OCR, and area-based trending are comprehensively designed and partially implemented — representing a clear, actionable roadmap for the next development phase.

### 7.2 Limitations

The following limitations of the current implementation are acknowledged:

1. **Voice ASR Not Production-Ready:** The Bengali voice recognition pipeline is architecturally designed and UI-scaffolded but not yet integrated with a trained on-device model. The voice input capability, which is central to the original product vision, cannot currently be demonstrated end-to-end.

2. **OCR Pipeline Not Implemented:** The handwritten khata OCR system, despite having a detailed architectural design and a planned synthetic data generation approach, has not yet been implemented as executable code.

3. **Markov Forecasting Frontend Integration Incomplete:** The Markov demand forecasting backend is fully implemented with robust MLOps infrastructure, but the frontend-to-backend integration path is only partially wired, preventing end-to-end demonstration.

4. **Local Password Hash Security Concern:** The original custom local password hash function does not meet the standard of a dedicated Key Derivation Function. This represents a security weakness that must be addressed before production deployment.

5. **Payment Gateway Not Integrated:** bKash and Nagad payment gateway integration is designed but not implemented, limiting the system's ability to link digital payments to baki records.

6. **Limited Real-World Usability Testing:** Due to the academic development timeline, formal usability testing with actual small shop owners was not conducted. Usability assumptions are based on design research and informal interviews rather than controlled user studies.

7. **Bangla UI Localization Incomplete:** While the system is designed for Bengali-first interaction, not all UI text strings have been localized to Bengali. English text persists in several screens, which may present a barrier for the intended low-literate user demographic.

8. **Single-Process Rate Limiting:** The in-memory rate limiting implementation is not durable across server restarts and would not be effective in a horizontally scaled backend deployment. A distributed rate limiting solution (e.g., Redis-backed) is required for production.

### 7.3 Future Work

The following directions are identified for future development:

1. **Bengali Voice Model Training and Integration:** Collect a minimum of 15 hours of Bengali retail voice command recordings from at least 20 speakers in varied acoustic conditions. Train the CNN-based intent classifier and number extractor, export to TFLite with INT8 quantization, and integrate into the voice wizard UX. Target: > 90% intent accuracy, < 5 MB model, < 1,500 ms P95 latency.

2. **Handwritten Khata OCR Implementation:** Generate a synthetic dataset of 10,000+ khata page images, train the two-stage detection-recognition pipeline, collect and annotate a real validation set of 200+ pages, fine-tune, and integrate into the camera capture workflow. Target: > 98% digit accuracy, < 2 s processing time per image.

3. **Complete Markov Frontend Integration:** Finalize the `markovClient.js` ↔ backend API connection, enable the Markov prediction path in the `StockSuggestionsScreen`, and validate end-to-end prediction delivery to shopkeepers.

4. **bKash / Nagad Payment Integration:** Integrate the bKash MFS API and Nagad API to enable direct digital payment recording from within HISAB, linking payment confirmations to baki ledger updates.

5. **Area-Based Trending Feature:** Implement the opt-in anonymized sales data aggregation pipeline, deploy the trend calculation backend service, and surface trending products in the shopkeeper's prediction screen with privacy-first design.

6. **Formal Usability Study:** Conduct a structured user study with 20–30 small shop owners representing the target demographic across diverse literacy levels and geographic contexts. Collect System Usability Scale (SUS) scores, task completion rates, and qualitative feedback to drive further UX refinement.

7. **Open Dataset Release:** Release the BDRetailVoice (Bengali retail voice commands) and BDKhata (handwritten ledger images) datasets under open data licenses to support the research community working on Bengali language and document AI.

8. **Play Store Deployment:** Complete the Expo production build configuration, conduct Play Store compliance review, implement crash analytics (Firebase Crashlytics), and execute the phased pilot-to-scale rollout plan defined in the deployment playbook.

9. **Security Hardening:** Replace local custom password hash with standard KDF, implement SQLite database encryption at rest, transition rate limiting to a Redis-backed distributed implementation, and complete runtime validation of all QA matrix test cases.

10. **iOS Platform Support:** Extend the React Native application to support iOS, enabling deployment to shopkeepers using iOS devices in future markets.

---

## References

[1] Bangladesh Bureau of Statistics (BBS), *Economic Census 2013: National Report*, Bangladesh Bureau of Statistics, Government of Bangladesh, Dhaka, 2016.

[2] Square Inc., "Square Point of Sale," *Square Support Center*, [Online]. Available: https://squareup.com/us/en/point-of-sale. [Accessed: Apr. 2026].

[3] Shopify Inc., "Shopify POS: Point of Sale System," *Shopify Help Center*, [Online]. Available: https://www.shopify.com/pos. [Accessed: Apr. 2026].

[4] Intuit Inc., "QuickBooks Online: Small Business Accounting Software," [Online]. Available: https://quickbooks.intuit.com. [Accessed: Apr. 2026].

[5] Md. F. Alam, M. S. Alam, and M. N. Alam, "Development of Continuous Bengali Speech Recognition System Using Hidden Markov Model," *International Journal of Computer Applications*, vol. 54, no. 9, pp. 1–5, Sep. 2012.

[6] S. Ahmed, M. M. Islam, and A. K. M. N. Islam, "BanglaBERT: Language Model Pretraining and Benchmarks for Low-Resource Language Understanding Evaluation in Bangla," in *Findings of the Association for Computational Linguistics: NAACL 2022*, Seattle, WA, USA, 2022, pp. 1318–1327.

[7] U. Bhattacharya, B. B. Chaudhuri, R. Ghosh, and M. Ghosh, "On Recognition of Handwritten Bangla Character," in *Proc. 2nd Nat. Conf. Computer Vision, Pattern Recognition, Image Processing and Graphics (NCVPRIPG)*, Hubli, India, 2009, pp. 121–124.

[8] N. Das, B. Das, R. Sarkar, S. Basu, M. Kundu, and M. Nasipuri, "Handwritten Bengali Character Recognition Using a Soft Computing Paradigm Embedded in Two Pass Approach," *International Journal of Signal Processing, Image Processing and Pattern Recognition*, vol. 3, no. 3, pp. 11–26, Sep. 2010.

[9] A. S. Weiss, "Demand Forecasting in the Retail Industry: Challenges and State-of-the-Art Methods," *Journal of Business Forecasting*, vol. 34, no. 1, pp. 28–35, 2015.

[10] R. H. Rao, "A Markov Chain Model for Demand Forecasting in Consumer Goods Retail," *International Journal of Production Economics*, vol. 140, no. 2, pp. 466–478, Dec. 2012.

[11] S. Roy, A. Datta, and P. K. Ghosh, "Time Series Forecasting for Small Retail Enterprises in South Asia: A Comparative Study," in *Proc. IEEE Int. Conf. Industrial Engineering and Engineering Management (IEEM)*, Macao, China, 2019, pp. 1–5.

[12] R. C. Martin, *Clean Architecture: A Craftsman's Guide to Software Structure and Design*, 1st ed. Upper Saddle River, NJ, USA: Prentice Hall, 2017.

[13] E. Gamma, R. Helm, R. Johnson, and J. Vlissides, *Design Patterns: Elements of Reusable Object-Oriented Software*, 1st ed. Reading, MA, USA: Addison-Wesley Professional, 1994.

[14] K. Schwaber and J. Sutherland, *The Scrum Guide: The Definitive Guide to Scrum — The Rules of the Game*, Scrum.Org, 2020.

[15] ISO/IEC/IEEE, "Systems and software engineering — System life cycle processes," *ISO/IEC/IEEE 15288:2015*, International Organization for Standardization, Geneva, Switzerland, 2015.

[16] M. Fowler, *Patterns of Enterprise Application Architecture*, 1st ed. Reading, MA, USA: Addison-Wesley Professional, 2002.

[17] A. Géron, *Hands-On Machine Learning with Scikit-Learn, Keras, and TensorFlow*, 2nd ed. Sebastopol, CA, USA: O'Reilly Media, 2019.

[18] S. M. Lundberg and S. I. Lee, "A Unified Approach to Interpreting Model Predictions," in *Advances in Neural Information Processing Systems (NeurIPS)*, vol. 30, Long Beach, CA, USA, 2017, pp. 4765–4774.

[19] D. Sculley et al., "Hidden Technical Debt in Machine Learning Systems," in *Advances in Neural Information Processing Systems (NeurIPS)*, vol. 28, Montreal, Canada, 2015, pp. 2503–2511.

[20] A. L. Dror, G. Harman, and S. LaFond, "Appropriate Use of Mobile Technology in Healthcare," *Bulletin of the World Health Organization*, vol. 91, no. 4, pp. 231–240, Apr. 2013.

[21] J. Donner and C. A. Tellez, "Mobile Banking and Economic Development: Linking Adoption, Impact, and Use," *Asian Journal of Communication*, vol. 18, no. 4, pp. 318–332, Aug. 2008.

[22] N. Eagle, M. Macy, and R. Claxton, "Network Diversity and Economic Development," *Science*, vol. 328, no. 5981, pp. 1029–1031, May 2010.

[23] T. Ojala, M. Pietikainen, and T. Maenpaa, "Multiresolution Gray-Scale and Rotation Invariant Texture Classification with Local Binary Patterns," *IEEE Transactions on Pattern Analysis and Machine Intelligence*, vol. 24, no. 7, pp. 971–987, Jul. 2002.

[24] A. Graves, S. Fernández, F. Gomez, and J. Schmidhuber, "Connectionist Temporal Classification: Labelling Unsegmented Sequence Data with Recurrent Neural Networks," in *Proc. 23rd Int. Conf. Machine Learning (ICML)*, Pittsburgh, PA, USA, 2006, pp. 369–376.

[25] OWASP Foundation, *OWASP Mobile Security Testing Guide (MSTG)*, v1.5.0, Open Web Application Security Project, 2021. [Online]. Available: https://owasp.org/www-project-mobile-security-testing-guide/.

---

*End of Report*

---

> **Note to Authors:** Before submission, please fill in the following placeholders:
> - `[Student Name]` and `[Roll]` for both authors on the Title Page
> - `[Supervisor Name]` and `[Designation]` throughout the document
> - `[Date]` for the submission date
> - Append actual screenshots, UI wireframes, and database ERD diagrams as appendices (Appendix A: System Screenshots, Appendix B: Database ER Diagram, Appendix C: API Documentation, Appendix D: Gantt Chart)
> - Update performance metrics table entries with actual measured values from physical device testing once runtime QA verification is completed
<!-- END ORIGINAL: HISAB_Academic_Report_CSE3200.md -->
````

---

*End of HISAB master research document.*
