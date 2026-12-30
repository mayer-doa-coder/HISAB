# Verification scenarios

[Feature index and evidence](Verification_Map.md) · [Roadmap](../HISAB_Build_Roadmap.md) · [Coverage check](evidence/01.07.md)

Each source line identifies one entire §18.1 case. Open the linked specification at that line in source view (Ctrl+G in the editor). Use every input, variation, threshold and failure path there. The last column identifies what to look for in the evidence. A single example never proves the whole row. The title preserves the source wording. Features include direct dependencies exercised by the check. Decisions identify the applicable rules, and task numbers identify work and verification points.

Status describes the **whole case** at the [recorded review](Verification_Map.md#status). Earlier checks contributing to Pending cases are listed there. Run focused checks with each slice, repeat all rows at 14.01 and the applicable access, security and language checks at 14.02. Record unavailable dependencies explicitly and repeat deferred portions when their artifacts exist. Use the [research](Verification_Map.md#research) and [release](Verification_Map.md#release) tables for the separate final runs.

## Preview and checkout

| Source | §18.1 case | Features | Decisions | Tasks | Status | Evidence to check |
|---|---|---|---|---|---|---|
| [L1948](../HISAB_Complete_Project_Research.md#L1948) | P02 interactive preview (02.09–02.11) | F01, F02, F03, F04, F05, F06, F07, F08, F12, F13, F14, F16, F22, F23 | D-A1, D-H1, D-M3, D-M4 | 02.01, 02.02, 02.05, 02.06, 02.07, 02.08, 02.09, 02.10, 02.11, 16.01 | Pending | Preview PV01–PV13 exercised locally. Inspect signed APK for sample code and data at 16.01. |
| [L1949](../HISAB_Complete_Project_Research.md#L1949) | F01–F05 | F01, F02, F03, F04, F05, F06, F07 | D-D1.1, D-E1.2, D-G2 | 03.01, 03.03, 05.01, 05.02, 05.05, 05.06, 06.01, 07.01, 07.02, 08.10 | Pending | Compare Android, Room and server fixtures through offline sale, repayment and reversal. |
| [L1950](../HISAB_Complete_Project_Research.md#L1950) | Large entries (D-D1.2–3) | F01, F02, F03, F05, F06, F17 | D-D1.2, D-D1.3 | 03.01, 04.01, 08.05 | Pending | Check both independent thresholds, persistence, cancel, overflow and retry. |
| [L1951](../HISAB_Complete_Project_Research.md#L1951) | F01 and F03 conversions | F01, F02, F03, F06, F07, F15, F18 | D-E1.3, D-G3 | 03.01, 05.01, 07.01, 08.01, 09.02 | Pending | Reconcile standard and product conversions with base stock. |
| [L1952](../HISAB_Complete_Project_Research.md#L1952) | F01 quantity precision | F01 | D-E1.2 | 03.01, 05.01, 08.01 | Pending | Accept permitted precision and reject extra digits across units. |
| [L1953](../HISAB_Complete_Project_Research.md#L1953) | F01 selling-price history (D-G7) | F01, F07, F12, F15 | D-G7, D-F4 | 05.03, 05.05, 10.06 | Future | Preserve dated, attributed price history across edits and sync. |
| [L1954](../HISAB_Complete_Project_Research.md#L1954) | F01 product units | F01, F02, F03, F06, F07, F08, F12, F15, F16 | D-E1.1, D-G1 | 05.01, 05.02, 05.03, 05.04, 05.05, 09.02, 09.04 | Future | Verify predefined and reusable shop-specific units and product lookup. |
| [L1955](../HISAB_Complete_Project_Research.md#L1955) | F02 and F03 return condition | F02, F03, F18 | D-E4.1, D-E4.2, D-E2.3 | 07.01, 08.08 | Future | Separate resellable stock from damaged returns and charge the loss once. |
| [L1956](../HISAB_Complete_Project_Research.md#L1956) | F02, F05 and F17 return settlement | F02, F03, F05, F17, F22 | D-E4.3 | 08.08, 08.09 | Future | Reduce debt first, then verify each refund or advance. |
| [L1957](../HISAB_Complete_Project_Research.md#L1957) | F02 and F15 original sale details (D-G3) | F02, F15 | D-G3, D-G7 | 08.02, 08.07, 09.02 | Future | Retain checkout name, price and product link on bilingual receipts. |
| [L1958](../HISAB_Complete_Project_Research.md#L1958) | F02 customer returns | F02, F03, F05, F17, F22 | D-E4.1, D-E4.2, D-E4.3 | 08.08, 08.09 | Future | Preserve original sale, reject excessive returns and reconcile repeated returns. |
| [L1959](../HISAB_Complete_Project_Research.md#L1959) | F02 free items | F02, F03, F05, F06, F07, F15, F17, F18 | D-D2.1, D-G3 | 08.05, 08.10, 09.02, 09.05 | Future | Verify reasons, confirmation and inventory for mixed and fully free sales. |
| [L1960](../HISAB_Complete_Project_Research.md#L1960) | F02 cash received and change | F02, F15, F17 | D-D11 | 08.05, 09.02 | Future | Check blank, exact, excess and insufficient tender and net cash. |
| [L1961](../HISAB_Complete_Project_Research.md#L1961) | F02 line rounding | F02, F05, F06, F15, F22, F23 | D-D1.1, D-D3 | 03.01, 08.01, 08.06, 09.02 | Pending | Match signed half-poisha boundaries across runtimes and reversals. |

## Stock and ledger

| Source | §18.1 case | Features | Decisions | Tasks | Status | Evidence to check |
|---|---|---|---|---|---|---|
| [L1962](../HISAB_Complete_Project_Research.md#L1962) | F03 opening stock | F01, F03 | D-E2.1 | 05.01, 07.05 | Future | Distinguish uncounted stock from confirmed zero. |
| [L1963](../HISAB_Complete_Project_Research.md#L1963) | F03 physical corrections | F03 | D-E2.2 | 07.01, 07.02, 07.05 | Future | Verify physical count, signed adjustment, reason and movement history. |
| [L1964](../HISAB_Complete_Project_Research.md#L1964) | F03 concurrent offline sales | F02, F03, F06, F07 | D-E3.2, D-F5 | 08.04, 10.05 | Future | Keep both sales, negative stock and one review in either sync order. |
| [L1965](../HISAB_Complete_Project_Research.md#L1965) | F03 stock shortage | F02, F03, F06, F07, F18 | D-E3.1, D-E3.2, D-E3.3 | 07.04, 07.05, 08.05, 10.05 | Future | Require explicit shortage confirmation and retain the negative quantity. |
| [L1966](../HISAB_Complete_Project_Research.md#L1966) | F05 and F12 Show Customer (D-H7) | F05, F12 | D-H7 | 06.07, 10.08 | Future | Limit the customer view to one ledger and authenticate exit. |
| [L1967](../HISAB_Complete_Project_Research.md#L1967) | F05 and F17 manual amounts | F05, F17 | D-D2.2 | 06.01, 06.05 | Future | Reject zero and negative manual amounts without effects. |
| [L1968](../HISAB_Complete_Project_Research.md#L1968) | F05 opening date | F05 | D-D4.1 | 06.03 | Future | Check effective versus recorded dates and reject future openings. |
| [L1969](../HISAB_Complete_Project_Research.md#L1969) | F05 opening debt due date | F05, F20 | D-D4.2, D-D6.1, D-D6.2, D-D10.1, D-D10.2, D-D10.3 | 06.03, 09.07 | Future | Verify optional due date and undated debt behavior. |
| [L1970](../HISAB_Complete_Project_Research.md#L1970) | F04 customer selection (D-G2) | F04, F05, F06, F07, F12, F15 | D-G2, D-G1 | 05.06, 05.07, 08.06, 09.02 | Future | Resolve same-name customers by explicit selection and independent history. |
| [L1971](../HISAB_Complete_Project_Research.md#L1971) | F05 duplicate openings | F05, F07 | D-D4.3, D-F5 | 06.03, 06.08 | Future | Keep one active opening per shop and customer after conflicts. |
| [L1972](../HISAB_Complete_Project_Research.md#L1972) | F13, F16, F17 and F21 business dates (D-G5) | F05, F08, F09, F13, F15, F16, F17, F21 | D-G5 | 03.01, 09.03, 12.02 | Pending | Reconcile business-day cutoff, period membership and calendar exceptions. |
| [L1973](../HISAB_Complete_Project_Research.md#L1973) | F05 overdue cutoff | F05, F06, F08 | D-D6.2 | 03.01, 06.01, 11.09 | Pending | Apply next-day overdue rules only to unpaid amounts. |
| [L1974](../HISAB_Complete_Project_Research.md#L1974) | F05 partial repayment allocation | F05 | D-D6.1 | 06.01, 06.02, 06.06 | Future | Preserve earliest-due or manually selected allocations. |
| [L1975](../HISAB_Complete_Project_Research.md#L1975) | F02, F05 and F17 credit sale reversal | F02, F03, F05, F07, F17, F18, F22, F23 | D-D7, D-D6.1 | 08.08, 08.09 | Future | Reconcile refund versus advance, stock, cost and unrelated debts once. |
| [L1976](../HISAB_Complete_Project_Research.md#L1976) | F05 excess repayment | F05, F15, F17 | D-D5 | 06.01, 06.06, 09.02 | Future | Confirm excess separately, split debt and advance and issue one receipt. |
| [L1977](../HISAB_Complete_Project_Research.md#L1977) | F05 opening balance | F05, F07 | D-A3.2, D-D4.3 | 06.03, 06.08 | Future | Enter debt manually and verify ৳300 remains after payment and retries. |

## Offline access

| Source | §18.1 case | Features | Decisions | Tasks | Status | Evidence to check |
|---|---|---|---|---|---|---|
| [L1978](../HISAB_Complete_Project_Research.md#L1978) | F06 and F12 first use | F06, F12 | D-C1, D-C2.10 | 03.04, 03.05, 03.07, 03.10 | Future | Require online registration and first device authorization. |
| [L1979](../HISAB_Complete_Project_Research.md#L1979) | F06 and F12 draft recovery (D-H8) | F06, F12 | D-H8 | 04.07, 10.03 | Future | Recover encrypted drafts only for the original shop and operator. |
| [L1980](../HISAB_Complete_Project_Research.md#L1980) | F06–F07 interruption during confirmation (D-H8) | F06, F07 | D-H8 | 04.07, 08.03, 10.03 | Future | Verify rollback retains draft and committed effects survive once. |
| [L1981](../HISAB_Complete_Project_Research.md#L1981) | F06–F07 return visit | F02, F05, F06, F07 | D-C1, D-F1 | 03.10, 04.02, 08.10 | Future | Restart offline, save sale and repayment, then sync automatically. |
| [L1982](../HISAB_Complete_Project_Research.md#L1982) | F06 and F12 offline limits | F06, F07, F12 | D-C4.1 | 03.05, 10.08 | Future | Check owner and employee offline limits on both sides of expiry. |
| [L1983](../HISAB_Complete_Project_Research.md#L1983) | F06 and F12 renewal | F06, F12 | D-C4.1 | 03.05, 10.08 | Future | Renew only the successfully revalidated profile on this device. |
| [L1984](../HISAB_Complete_Project_Research.md#L1984) | F06 and F12 return after expiry | F06, F07, F12 | D-C4.2 | 03.05, 10.08 | Future | Require server revalidation and local authentication on return. |
| [L1985](../HISAB_Complete_Project_Research.md#L1985) | F12 PIN length | F12 | D-C5.2 | 03.08 | Future | Validate exactly four digits including a leading zero. |
| [L1986](../HISAB_Complete_Project_Research.md#L1986) | F12 incorrect PINs | F12 | D-C5.3 | 03.08 | Future | Verify escalating delays, restart and profile isolation at lock thresholds. |
| [L1987](../HISAB_Complete_Project_Research.md#L1987) | F12 automatic locking | F12 | D-C5.4 | 03.08 | Future | Check inactivity and immediate lock triggers on both phone types. |
| [L1988](../HISAB_Complete_Project_Research.md#L1988) | F12 forgotten PIN | F12 | D-C5.5 | 03.08 | Future | Verify online password reset of local PIN and preserve queued work. |
| [L1989](../HISAB_Complete_Project_Research.md#L1989) | F12 personal unlock | F12 | D-C5.1 | 03.08 | Future | Verify personal biometrics and individual PIN fallback. |
| [L1990](../HISAB_Complete_Project_Research.md#L1990) | F12 shared unlock | F12 | D-C5.1, D-C2.10 | 03.08 | Future | Check individual PIN-only access on shared phones. |
| [L1991](../HISAB_Complete_Project_Research.md#L1991) | F12 expiry exceptions | F06, F07, F12 | D-C4.2, D-C4.3, D-C3.11 | 03.05, 03.08 | Future | Enforce server checks after expiry, revocation or reset. |
| [L1992](../HISAB_Complete_Project_Research.md#L1992) | F12 revocation scope | F12 | D-C4.3 | 03.04, 03.05, 10.08 | Future | Check suspension, reactivation and each revocation scope. |
| [L1993](../HISAB_Complete_Project_Research.md#L1993) | F12 device list and access history | F12 | D-C4.3 | 03.04, 03.05 | Future | Match device lists and connection times to the correct shop profiles. |
| [L1994](../HISAB_Complete_Project_Research.md#L1994) | F06 and F12 offline revocation | F06, F07, F12 | D-C4.3, D-C4.4 | 04.03, 10.08 | Future | Reconcile offline work on reconnect and enforce revoked access. |

## Synchronization

| Source | §18.1 case | Features | Decisions | Tasks | Status | Evidence to check |
|---|---|---|---|---|---|---|
| [L1995](../HISAB_Complete_Project_Research.md#L1995) | F07 shared push (D-F1) | F06, F07 | D-F1 | 03.09, 04.02, 04.09 | Future | Exercise the same persistent push path online and offline. |
| [L1996](../HISAB_Complete_Project_Research.md#L1996) | F07 duplicate protection (D-F2) | F07 | D-F2 | 03.02, 04.02, 04.09 | Future | Deduplicate retries and flag changed payloads under reused IDs. |
| [L1997](../HISAB_Complete_Project_Research.md#L1997) | F07 temporary failures (D-F3) | F07 | D-F3 | 04.06, 04.08 | Future | Verify capped retries, fifth-failure notice and manual retry. |
| [L1998](../HISAB_Complete_Project_Research.md#L1998) | F07 concurrent edits (D-F4) | F07 | D-F4 | 04.03, 10.06 | Future | Merge independent edits and expose disputed fields for review. |
| [L1999](../HISAB_Complete_Project_Research.md#L1999) | F07 financial conflicts (D-F5) | F07 | D-F5 | 04.03, 10.06 | Future | Reconcile linked financial conflicts and equivalent reversals. |
| [L2000](../HISAB_Complete_Project_Research.md#L2000) | F07 missed deletions (D-F6) | F07 | D-F6 | 04.04, 04.05, 10.10 | Future | Resync beyond missed deletions while preserving queued work. |
| [L2001](../HISAB_Complete_Project_Research.md#L2001) | F07 and F12 owner review | F07, F12 | D-C4.4 | 04.03, 10.08 | Future | Verify 17 approved, one rejected and two pending with audit trail. |
| [L2002](../HISAB_Complete_Project_Research.md#L2002) | F07 review reconciliation | F02, F03, F05, F07, F12, F17, F23 | D-C4.4, D-F2, D-F5, D-D3 | 04.03, 04.09, 10.06 | Future | Reconcile decisions and dependent groups after interrupted approval. |

## Accounts and device approval

| Source | §18.1 case | Features | Decisions | Tasks | Status | Evidence to check |
|---|---|---|---|---|---|---|
| [L2003](../HISAB_Complete_Project_Research.md#L2003) | F12 independent shops (D-G1) | F12 | D-G1 | 03.04, 10.08 | Future | Isolate independent shops for the same account. |
| [L2004](../HISAB_Complete_Project_Research.md#L2004) | F12 owner sign-in | F12 | D-C3.1 | 03.05 | Future | Verify primary mobile registration and optional verified email. |
| [L2005](../HISAB_Complete_Project_Research.md#L2005) | F12 account SMS | F12 | D-C3.6 | 03.05, 10.08 | Future | Use test delivery for allowed security codes. |
| [L2006](../HISAB_Complete_Project_Research.md#L2006) | F12 SMS exclusions | F02, F04, F05, F12, F15 | D-C3.6 | 03.05, 09.02, 10.08 | Future | Exclude transactions, receipts and overdue messages from SMS. |
| [L2007](../HISAB_Complete_Project_Research.md#L2007) | F12 owner authentication | F12 | D-C3.3 | 03.05 | Future | Check passwords and new-device OTP requirements. |
| [L2008](../HISAB_Complete_Project_Research.md#L2008) | F12 owner OTP delivery | F12 | D-C3.7 | 03.05 | Future | Limit enrollment codes to the chosen verified channel. |
| [L2009](../HISAB_Complete_Project_Research.md#L2009) | F12 owner password recovery | F12 | D-C3.8 | 03.05 | Future | Reset through either available verified owner contact. |
| [L2010](../HISAB_Complete_Project_Research.md#L2010) | F12 recovery through a verified contact (§4.1.8) | F12 | D-C3.8 | 03.05 | Future | Reject invalid, reused and wrong-purpose reset codes. |
| [L2011](../HISAB_Complete_Project_Research.md#L2011) | F12 emergency recovery | F12 | D-C3.9 | 03.05 | Future | Exercise one-time emergency codes and replacement mobile verification. |
| [L2012](../HISAB_Complete_Project_Research.md#L2012) | F12 emergency recovery failures | F12 | D-C3.9 | 03.05 | Future | Reject foreign or spent codes and recover from interruptions. |
| [L2013](../HISAB_Complete_Project_Research.md#L2013) | F12 employee recovery | F12 | D-C3.10 | 03.05 | Future | Check verified employee mobile and owner-assisted resets. |
| [L2014](../HISAB_Complete_Project_Research.md#L2014) | F12 employee recovery boundaries | F12 | D-C3.10 | 03.05, 10.08 | Future | Reject unauthorized approvals and preserve pending or denied state. |
| [L2015](../HISAB_Complete_Project_Research.md#L2015) | F12 online session renewal | F12 | D-C6.1 | 03.05, 10.08 | Future | Enforce password sign-in at the 90-day boundary. |
| [L2016](../HISAB_Complete_Project_Research.md#L2016) | F06 and F12 voluntary sign-out | F06, F12 | D-C6.2 | 03.05, 04.08 | Future | Try sync first and require confirmation for pending sign-out. |
| [L2017](../HISAB_Complete_Project_Research.md#L2017) | F12 sign-out after password recovery | F12 | D-C3.11 | 03.05, 10.08 | Future | End every affected session only after successful reset. |
| [L2018](../HISAB_Complete_Project_Research.md#L2018) | F06–F07 offline reset recovery | F06, F07, F12 | D-C3.11, D-C4.2 | 03.05, 04.05, 10.08 | Future | Reconcile queued work after password reset on another device. |
| [L2019](../HISAB_Complete_Project_Research.md#L2019) | F12 employee sign-in | F12 | D-C3.2 | 03.05 | Future | Check Shop ID and username with optional verified mobile. |
| [L2020](../HISAB_Complete_Project_Research.md#L2020) | F12 employee device approval | F12 | D-C3.4 | 03.05 | Future | Enforce approval for each employee and device. |
| [L2021](../HISAB_Complete_Project_Research.md#L2021) | F12 in-person and remote approval | F12 | D-C3.5 | 03.05 | Future | Authenticate owner decisions on both approval paths. |
| [L2022](../HISAB_Complete_Project_Research.md#L2022) | F12 approval retries | F12 | D-C3.5, D-F2 | 03.05 | Future | Retry interrupted decisions without duplicate grants. |
| [L2023](../HISAB_Complete_Project_Research.md#L2023) | F12 optional mobile number | F12 | D-C3.2 | 03.05 | Future | Confirm verified mobile and username identify the same employee. |
| [L2024](../HISAB_Complete_Project_Research.md#L2024) | F12 shared-phone access | F06, F12 | D-C2.10 | 03.05, 03.08 | Future | Require separate profile unlock and clear restricted views. |
| [L2025](../HISAB_Complete_Project_Research.md#L2025) | F06–F07 shared-phone sync | F06, F07, F12 | D-C2.10, D-F1 | 04.02, 04.05, 10.08 | Future | Preserve operators and queued effects across switches and restarts. |
| [L2026](../HISAB_Complete_Project_Research.md#L2026) | F12 additional and replacement devices | F12 | D-C1, D-C4.3 | 03.05, 10.08 | Future | Verify new and replacement phones require online enrollment. |

## Reliability workloads

| Source | §18.1 case | Features | Decisions | Tasks | Status | Evidence to check |
|---|---|---|---|---|---|---|
| [L2027](../HISAB_Complete_Project_Research.md#L2027) | F06–F07 and F14 workload coverage (D-K2) | F06, F07, F14 | D-K2 | 10.01, 10.04, 15.02 | Future | Match all four shop sizes and three queue sizes to the oracle. |
| [L2028](../HISAB_Complete_Project_Research.md#L2028) | F06–F07 fault recovery (D-K2) | F06, F07, F12, F14 | D-K2, D-F2 | 10.02, 10.03, 10.04, 15.02 | Future | Enforce zero lost confirmations and zero duplicate effects through faults. |

## Hisab AI

| Source | §18.1 case | Features | Decisions | Tasks | Status | Evidence to check |
|---|---|---|---|---|---|---|
| [L2029](../HISAB_Complete_Project_Research.md#L2029) | F08 spelling and identity (D-H5) | F01, F04, F08 | D-H5, D-G2 | 05.04, 05.07, 11.06, 11.07, 11.08 | Future | Resolve spelling variants to one permitted ID or clarify without disclosure. |
| [L2030](../HISAB_Complete_Project_Research.md#L2030) | F08 reply preferences (D-H4) | F08 | D-H4 | 11.05 | Future | Persist three reply modes and independent digit choices per operator. |
| [L2031](../HISAB_Complete_Project_Research.md#L2031) | F08 transaction requests (D-H2) | F01, F02, F03, F04, F05, F06, F07, F08, F12 | D-A3.1, D-H2, D-H5, D-G2 | 08.05, 11.05, 11.06, 12.11 | Future | Require explicit selection, editable fields and confirmation before any write. |
| [L2032](../HISAB_Complete_Project_Research.md#L2032) | F08 | F06, F08, F14 | D-A3.1, D-H1, D-H4, D-L3 | 02.06, 02.07, 11.05, 15.04 | Future | Verify typed offline input without microphone and score three language groups. |
| [L2033](../HISAB_Complete_Project_Research.md#L2033) | F08 and F14 comparative evaluation (D-H6) | F08, F14 | D-H6, D-L3 | 11.01, 11.02, 11.11, 12.11, 15.04 | Future | Compare six frozen configurations on identical cases including ambiguity. |

## Forecast and reorder

| Source | §18.1 case | Features | Decisions | Tasks | Status | Evidence to check |
|---|---|---|---|---|---|---|
| [L2034](../HISAB_Complete_Project_Research.md#L2034) | F10 supplier lead time (D-E6.1) | F06, F08, F10 | D-E6.1 | 12.09 | Future | Verify delivery overrides, defaults and displayed source. |
| [L2035](../HISAB_Complete_Project_Research.md#L2035) | F10 ordering interval (D-E6.2) | F06, F08, F10 | D-E6.2 | 12.09 | Future | Include the ordering interval independently of delivery time. |
| [L2036](../HISAB_Complete_Project_Research.md#L2036) | F10 safety percentage settings (D-G4) | F06, F10 | D-G4 | 12.09 | Future | Isolate shop and product safety percentages across sync. |
| [L2037](../HISAB_Complete_Project_Research.md#L2037) | F10 safety margin (D-E6.3) | F06, F08, F10 | D-E6.3 | 12.09 | Future | Match safety quantities for both §8.3 examples. |
| [L2038](../HISAB_Complete_Project_Research.md#L2038) | F10 order sizes (D-E6.4) | F06, F08, F10 | D-E6.4 | 12.09 | Future | Check minimum and pack rounding and explain any increase. |
| [L2039](../HISAB_Complete_Project_Research.md#L2039) | F09 production selection (D-I6) | F09, F10 | D-I6 | 12.08 | Future | Reproduce the 1.60 tie and each development tie-break. |
| [L2040](../HISAB_Complete_Project_Research.md#L2040) | F09–F10 simulated deliveries (D-I5) | F09, F10 | D-I5 | 12.08 | Future | Distinguish zero closes from unmet demand and receive each order once. |
| [L2041](../HISAB_Complete_Project_Research.md#L2041) | F09–F10 excess inventory (D-I5) | F09, F10 | D-I5 | 12.08 | Future | Verify 50% and three excess units on average without future leakage. |
| [L2042](../HISAB_Complete_Project_Research.md#L2042) | F09 evaluation schedules (D-I4) | F09, F14 | D-I4, D-L1 | 01.06, 10.12, 12.07, 15.05 | Pending | Check chronological windows and short-history exclusions. |
| [L2043](../HISAB_Complete_Project_Research.md#L2043) | F09 errors and weighting (D-I4) | F09, F14 | D-I4 | 12.07, 15.05 | Future | Match scaled errors and weighting with zero-scale exceptions. |
| [L2044](../HISAB_Complete_Project_Research.md#L2044) | F09 eight methods (D-I3) | F09 | D-I3 | 12.04, 12.05, 12.06 | Future | Check all eight methods across demand shapes and insufficient history. |
| [L2045](../HISAB_Complete_Project_Research.md#L2045) | F09 tuning isolation (D-I3) | F09, F14 | D-I3, D-L1 | 12.07, 15.01 | Future | Verify 16 configurations and no tuning on reserved dates. |
| [L2046](../HISAB_Complete_Project_Research.md#L2046) | F09 daily observations (D-I2) | F09 | D-I2 | 12.01 | Future | Distinguish observed zero, unobserved days and selling days. |
| [L2047](../HISAB_Complete_Project_Research.md#L2047) | F09 corrections and sync (D-I2) | F02, F07, F09 | D-I2 | 12.01 | Future | Rebuild affected daily totals after returns and delayed sync. |
| [L2048](../HISAB_Complete_Project_Research.md#L2048) | F09 eligibility (D-I1) | F09 | D-I1 | 12.01, 12.04 | Future | Enforce 14 observed days, three selling days and method history. |
| [L2049](../HISAB_Complete_Project_Research.md#L2049) | F09–F10 stockout outlook (D-I1) | F06, F08, F09, F10 | D-I1 | 12.09, 12.10 | Future | Check the 30-day horizon and boundary dates. |
| [L2050](../HISAB_Complete_Project_Research.md#L2050) | F09–F10 | F06, F09, F10 | D-I1, D-I2, D-I3, D-I4, D-I5, D-I6 | 12.04, 12.05, 12.06, 12.08, 12.09, 15.05 | Future | Reconcile edge histories, offline forecasts and reorder quantities. |

## Cart suggestions

| Source | §18.1 case | Features | Decisions | Tasks | Status | Evidence to check |
|---|---|---|---|---|---|---|
| [L2051](../HISAB_Complete_Project_Research.md#L2051) | F11 basket eligibility (D-J1) | F02, F11 | D-J1 | 13.01 | Future | Verify eligible distinct item and pair counts including free lines. |
| [L2052](../HISAB_Complete_Project_Research.md#L2052) | F11 history and corrections (D-J1) | F07, F11 | D-J1, D-G5 | 13.01 | Future | Check the 90-day window, corrections and late arrivals. |
| [L2053](../HISAB_Complete_Project_Research.md#L2053) | F11 minimum evidence (D-J2) | F11 | D-J2 | 13.01 | Future | Exercise all five thresholds on raw counts. |
| [L2054](../HISAB_Complete_Project_Research.md#L2054) | F11 direction and isolation (D-J2) | F11 | D-J2, D-G1 | 13.01, 13.02 | Future | Check both directions and prevent cross-shop counts. |
| [L2055](../HISAB_Complete_Project_Research.md#L2055) | F11 recency (D-J3) | F11 | D-J3, D-J2 | 13.02 | Future | Reproduce bread scores for all three rankings. |
| [L2056](../HISAB_Complete_Project_Research.md#L2056) | F11 whole cart (D-J3) | F11 | D-J3 | 13.03 | Future | Sum each distinct cart item once and break ties deterministically. |
| [L2057](../HISAB_Complete_Project_Research.md#L2057) | F11 checkout availability (D-J4) | F03, F11 | D-J4 | 13.03, 13.04 | Future | Limit checkout to three eligible in-stock items with prices. |
| [L2058](../HISAB_Complete_Project_Research.md#L2058) | F11 suggestion actions (D-J4) | F02, F06, F11 | D-J4, D-H8 | 13.04 | Future | Verify dismissal, add and interrupted-sale recovery. |
| [L2059](../HISAB_Complete_Project_Research.md#L2059) | F11 sparse evidence (D-J4) | F11 | D-J4 | 13.04 | Future | Explain sparse evidence without blocking checkout. |
| [L2060](../HISAB_Complete_Project_Research.md#L2060) | F11 hidden baskets (D-J5) | F11, F14 | D-J5, D-L1 | 01.06, 13.05, 15.06 | Pending | Hide five of 25 baskets and verify metrics at K of 1, 3 and 5. |
| [L2061](../HISAB_Complete_Project_Research.md#L2061) | F11 acceptance calculation (D-J5, D-L1) | F11, F14 | D-J5, D-L1 | 13.05 | Future | Deduplicate displays to one acceptance in three and report empty as unavailable. |
| [L2062](../HISAB_Complete_Project_Research.md#L2062) | F11 | F11 | D-J1, D-J2, D-J3, D-J4, D-J5 | 13.01, 13.03, 13.04, 15.06 | Future | Verify known, unseen and never-paired products as the cart changes. |

## Permissions

| Source | §18.1 case | Features | Decisions | Tasks | Status | Evidence to check |
|---|---|---|---|---|---|---|
| [L2063](../HISAB_Complete_Project_Research.md#L2063) | F12 template selection | F12 | D-C2.2, D-C2.3 | 03.06 | Future | Offer exactly six localized employee templates including Custom. |
| [L2064](../HISAB_Complete_Project_Research.md#L2064) | F12 permission templates | F12 | D-C2.2, D-C2.3 | 03.06 | Future | Isolate changes between employees sharing a starting template. |
| [L2065](../HISAB_Complete_Project_Research.md#L2065) | F12 individual permissions | F12 | D-C2.1, D-C2.2 | 03.06, 10.08 | Future | Verify per-employee grants and owner authority per shop. |
| [L2066](../HISAB_Complete_Project_Research.md#L2066) | F12 action controls | F12 | D-C2.4 | 03.06, 10.08 | Future | Check expandable action controls and server enforcement. |
| [L2067](../HISAB_Complete_Project_Research.md#L2067) | F12 visibility and export | F03, F08, F12, F16, F18 | D-C2.4 | 03.06, 09.06, 10.08 | Future | Hide value on screens, answers and exports while allowing counts. |
| [L2068](../HISAB_Complete_Project_Research.md#L2068) | F12 Cashier workflow | F01, F02, F03, F04, F05, F06, F07, F12, F15, F22, F23 | D-C2.5 | 06.04, 08.06, 09.02, 10.08 | Future | Verify offline Cashier sales and permitted receipts. |
| [L2069](../HISAB_Complete_Project_Research.md#L2069) | F12 Cashier restrictions | F01, F02, F03, F05, F06, F07, F12, F16, F18 | D-C2.5 | 08.07, 10.08 | Future | Keep other operators’ records and restricted totals private. |
| [L2070](../HISAB_Complete_Project_Research.md#L2070) | F12 Inventory Assistant workflow | F01, F03, F06, F07, F12, F19 | D-C2.6, D-A3.8, D-E5 | 07.05, 07.06, 07.08, 10.08 | Future | Check permitted offline inventory work. |
| [L2071](../HISAB_Complete_Project_Research.md#L2071) | F12 Inventory Assistant restrictions | F01, F02, F03, F05, F12, F18 | D-C2.6 | 07.05, 10.08 | Future | Check cost visibility across deliveries and denied actions. |
| [L2072](../HISAB_Complete_Project_Research.md#L2072) | F12 Collector workflow | F04, F05, F12, F15, F22 | D-C2.7 | 06.06, 09.02, 10.08 | Future | Check permitted collections and receipts. |
| [L2073](../HISAB_Complete_Project_Research.md#L2073) | F12 Collector boundaries | F02, F03, F04, F05, F12, F16, F18 | D-C2.7 | 06.07, 10.08 | Future | Enforce boundaries on payments by others and disallowed operations. |
| [L2074](../HISAB_Complete_Project_Research.md#L2074) | F12 Accountant workflow | F12, F17 | D-C2.8 | 06.05, 10.08 | Future | Reconcile permitted Accountant cashbook work. |
| [L2075](../HISAB_Complete_Project_Research.md#L2075) | F12 Accountant reports | F03, F05, F12, F16, F17, F18 | D-C2.8 | 09.04, 09.05, 09.06, 10.08 | Future | Match Accountant reports and permitted exports. |
| [L2076](../HISAB_Complete_Project_Research.md#L2076) | F12 Accountant restrictions | F02, F05, F12 | D-C2.8 | 10.08 | Future | Reject unauthorized trading and administration. |
| [L2077](../HISAB_Complete_Project_Research.md#L2077) | F12 Manager workflow | F01, F02, F03, F04, F05, F07, F12, F15, F17, F19, F23 | D-C2.9 | 07.08, 08.06, 09.02, 10.08 | Future | Verify Manager trading and operational actions. |
| [L2078](../HISAB_Complete_Project_Research.md#L2078) | F12 Manager reports | F12, F15, F16, F18 | D-C2.9 | 09.04, 09.06, 10.08 | Future | Verify Manager report boundaries offline and online. |
| [L2079](../HISAB_Complete_Project_Research.md#L2079) | F12 Manager restrictions | F05, F12 | D-C2.9 | 10.08 | Future | Deny restricted openings and owner-only actions. |
| [L2080](../HISAB_Complete_Project_Research.md#L2080) | F12 checkout privacy | F02, F03, F07, F12, F16, F18 | D-C2.4 | 08.05, 10.08 | Future | Hide cost and profit throughout checkout. |

## Protection and interface

| Source | §18.1 case | Features | Decisions | Tasks | Status | Evidence to check |
|---|---|---|---|---|---|---|
| [L2081](../HISAB_Complete_Project_Research.md#L2081) | F12 backup schedule and exports (D-F7) | F07, F12 | D-F7 | 10.09, 16.02 | Future | Check isolated daily snapshots, retention, missed jobs and exports. |
| [L2082](../HISAB_Complete_Project_Research.md#L2082) | F12 coordinated restore (D-F8) | F03, F07, F12 | D-F8 | 10.09, 16.02 | Future | Reconcile 50 products, 100 later sales and stale devices after restore. |
| [L2083](../HISAB_Complete_Project_Research.md#L2083) | F12 encrypted backup recovery | F07, F12 | D-C7.2, D-F7, D-F8 | 10.09, 16.02 | Future | Recover on a replacement phone via each authorized method. |
| [L2084](../HISAB_Complete_Project_Research.md#L2084) | F06, F07 and F12 database upgrades (D-G6) | F06, F07, F12 | D-G6 | 02.04, 10.03 | Pending | Check Room and SQL upgrades with unsent work and interrupted migration. |
| [L2085](../HISAB_Complete_Project_Research.md#L2085) | F12 local database encryption | F06, F12 | D-C7.1 | 03.08, 10.07 | Future | Inspect synthetic storage on personal and shared phones for exposure. |
| [L2086](../HISAB_Complete_Project_Research.md#L2086) | F12 | F12 | D-C7.1, D-C7.2, D-G1, D-G6 | 10.07, 10.08, 10.09, 14.02 | Future | Retain mobile review, backend isolation and recovery evidence. |
| [L2087](../HISAB_Complete_Project_Research.md#L2087) | F13 | F13 | D-H1, D-E5 | 09.08, 09.09 | Future | Match bilingual local dashboard and actions to underlying totals. |
| [L2088](../HISAB_Complete_Project_Research.md#L2088) | F08, F12 and F13 interface (D-H1) | F02, F05, F06, F07, F08, F12, F13 | D-H1 | 02.05, 02.06, 02.07, 09.09, 14.02 | Pending | Walk real flows in both languages including interruptions and accessibility. |
| [L2089](../HISAB_Complete_Project_Research.md#L2089) | F13 low stock (D-E5) | F03, F08, F09, F10, F13 | D-E5 | 02.03, 09.08, 12.10 | Pending | Reconcile Home, Stock and Hisab AI offline and after sync. |

## Research and release

| Source | §18.1 case | Features | Decisions | Tasks | Status | Evidence to check |
|---|---|---|---|---|---|---|
| [L2090](../HISAB_Complete_Project_Research.md#L2090) | F06, F08 and F14 Android compatibility (D-K1) | F06, F08, F14 | D-K1 | 01.03, 14.01, 16.01 | Future | Check release minSdk and API 26 workflows separately from performance. |
| [L2091](../HISAB_Complete_Project_Research.md#L2091) | Research demo (D-M4) | F06, F07, F12, F14 | D-M4 | 10.11, 16.01, 16.02 | Future | Verify zero-cost limits, recovery, isolation and reproduction during outage. |
| [L2092](../HISAB_Complete_Project_Research.md#L2092) | F12 and F14 hosting (D-M3) | F12, F14 | D-M3, D-M4, D-F7, D-F8 | 02.04, 16.01, 16.02, 16.04 | Pending | Check deployment separation, transport, configuration and self-hosting. |
| [L2093](../HISAB_Complete_Project_Research.md#L2093) | F14 academic deliverables (D-M5) | F14 | D-M5, D-M4 | 01.01, 16.06 | Future | Trace SoftwareX claims to results and adapt any required course output. |
| [L2094](../HISAB_Complete_Project_Research.md#L2094) | F14 distribution and support (D-M3) | F12, F14 | D-M3 | 16.01, 16.04, 16.05 | Future | Verify exact signed download, upgrade instructions and support routes. |
| [L2095](../HISAB_Complete_Project_Research.md#L2095) | F14 licensing (D-M2) | F14 | D-M2 | 01.02, 16.03 | Pending | Audit MIT, cleared dataset terms and separate third-party notices. |
| [L2096](../HISAB_Complete_Project_Research.md#L2096) | F08 and F14 app identity (D-M1) | F08, F14, F15 | D-M1 | 01.02, 16.01 | Pending | Verify localized identity, approved ID and availability before distribution. |
| [L2097](../HISAB_Complete_Project_Research.md#L2097) | F14 benchmark hardware (D-K1) | F14 | D-K1 | 01.03, 14.03, 15.03 | Blocked | Secure physical phones for three roles and record fallback reasons or gaps. |
| [L2098](../HISAB_Complete_Project_Research.md#L2098) | F14 timing protocol (D-K3) | F14 | D-K3 | 14.03, 15.03 | Future | Exclude warmups and reproduce the timing and percentile fixture. |
| [L2099](../HISAB_Complete_Project_Research.md#L2099) | F14 performance reporting (D-K3) | F14 | D-K2, D-K3 | 14.03, 14.04, 14.05, 14.06, 15.03 | Future | Compare every limit by workload and report extremes separately. |
| [L2100](../HISAB_Complete_Project_Research.md#L2100) | F14 installed comparison (D-K4) | F14 | D-K4 | 14.07 | Future | Keep equal-task evidence for five installed comparisons and record gaps. |
| [L2101](../HISAB_Complete_Project_Research.md#L2101) | F08 and F14 independent language benchmark (D-L3) | F08, F14 | D-L3 | 01.06, 11.03, 11.04, 15.04 | Pending | Rehearse quotas, independent labels, duplicate replacement and digest rejection. |
| [L2102](../HISAB_Complete_Project_Research.md#L2102) | F14 retention and selective release (D-L5) | F14 | D-L5 | 01.05, 16.03, 16.05 | Pending | Verify deletion deadline, exceptions, archive exclusions and subset digest. |
| [L2103](../HISAB_Complete_Project_Research.md#L2103) | F14 consent and publication (D-L4) | F14 | D-L4 | 01.05, 16.03, 16.05 | Pending | Check fictional refusals, separate permissions and final package filtering. |
| [L2104](../HISAB_Complete_Project_Research.md#L2104) | F14 withdrawal (D-L4) | F14 | D-L4 | 01.05, 11.04, 15.08, 16.05 | Pending | Rehearse withdrawal at each stage including version retirement and rescoring. |
| [L2105](../HISAB_Complete_Project_Research.md#L2105) | F14 usability study (D-L2) | F14 | D-L2, D-L4 | 01.04, 01.05, 15.07 | Pending | Rehearse both languages and distinguish 3/5 unaided, 4/5 overall and one skip. |
| [L2106](../HISAB_Complete_Project_Research.md#L2106) | F14 sales datasets (D-L1) | F09, F11, F14 | D-L1 | 01.06, 10.12, 15.01 | Pending | Reproduce seeds, licensed input preparation and protected date splits. |
| [L2107](../HISAB_Complete_Project_Research.md#L2107) | F14 | F14 | D-M3, D-M4, D-M5 | 15.08, 16.04, 16.05 | Future | Rebuild from frozen inputs and compare archived results. |

## Receipts and reports

| Source | §18.1 case | Features | Decisions | Tasks | Status | Evidence to check |
|---|---|---|---|---|---|---|
| [L2108](../HISAB_Complete_Project_Research.md#L2108) | F15 shop profile (D-G8) | F12, F15 | D-G8 | 09.01 | Future | Isolate seven profile fields, constraints and visibility per shop. |
| [L2109](../HISAB_Complete_Project_Research.md#L2109) | F15 | F02, F05, F06, F15, F23 | D-A3.3, D-G3, D-G8 | 09.01, 09.02 | Future | Verify bilingual offline PDF receipts, local save and explicit sharing. |
| [L2110](../HISAB_Complete_Project_Research.md#L2110) | F08, F13 and F16 reporting weeks (D-H3) | F08, F13, F16 | D-H3, D-G5 | 09.03, 11.10 | Future | Test Saturday 04:00 and changed reporting weeks consistently. |
| [L2111](../HISAB_Complete_Project_Research.md#L2111) | F16 correction dates | F02, F16 | D-D8 | 08.08, 09.03, 09.04 | Future | Separate corrected sale date from correction history date. |
| [L2112](../HISAB_Complete_Project_Research.md#L2112) | F16 | F06, F16 | D-A3.4, D-D8, D-E2.3 | 09.03, 09.04, 09.06 | Future | Reconcile reports and exported snapshots to the §3.2 fixture. |

## Cash and profit

| Source | §18.1 case | Features | Decisions | Tasks | Status | Evidence to check |
|---|---|---|---|---|---|---|
| [L2113](../HISAB_Complete_Project_Research.md#L2113) | F17 daily opening | F17 | D-D9.1 | 06.05 | Future | Suggest previous close and require authorized confirmation. |
| [L2114](../HISAB_Complete_Project_Research.md#L2114) | F17 opening discrepancies | F17 | D-D9.2 | 06.05 | Future | Require a reason for discrepancies and record them separately. |
| [L2115](../HISAB_Complete_Project_Research.md#L2115) | F17 competing openings | F07, F17 | D-D9.3, D-F5 | 06.05, 06.08 | Future | Resolve competing offline openings once with owner review. |
| [L2116](../HISAB_Complete_Project_Research.md#L2116) | F17 | F06, F17, F22 | D-A3.5, D-D2.2, D-D9.1, D-D9.2, D-D9.3 | 06.05, 08.10 | Future | Reconcile cash-only movements to ৳630 closing cash. |
| [L2117](../HISAB_Complete_Project_Research.md#L2117) | F18 | F06, F18 | D-A3.6, D-A3.7 | 09.05, 09.06 | Future | Verify margins and incomplete cost warnings against §3.2. |
| [L2118](../HISAB_Complete_Project_Research.md#L2118) | F03, F16 and F18 inventory losses | F03, F06, F16, F18 | D-E2.3 | 07.02, 09.04, 09.05 | Future | Reconcile the five-unit write-off once across stock, loss and profit. |
| [L2119](../HISAB_Complete_Project_Research.md#L2119) | F18 stock shortfall | F03, F16, F18 | D-E3.3 | 07.04, 09.05, 09.06 | Future | Separate provisional profit on a shortfall from confirmed costs. |
| [L2120](../HISAB_Complete_Project_Research.md#L2120) | F18 late sync (D-F9) | F07, F18 | D-F9 | 07.03, 09.05, 10.05 | Future | Recompute late restock costs in both delivery orders. |
| [L2121](../HISAB_Complete_Project_Research.md#L2121) | F18 costing | F03, F18 | D-A3.7, D-F9 | 07.03, 09.05 | Future | Match weighted costs and reversals across both runtimes. |

## Expiry and insights

| Source | §18.1 case | Features | Decisions | Tasks | Status | Evidence to check |
|---|---|---|---|---|---|---|
| [L2122](../HISAB_Complete_Project_Research.md#L2122) | F19 | F03, F06, F19 | D-A3.8 | 07.06, 07.07, 07.08 | Future | Verify dated and undated batches and offline resolution. |
| [L2123](../HISAB_Complete_Project_Research.md#L2123) | F19 timing | F06, F19 | D-A3.9 | 07.06, 07.07 | Future | Check reminder dates, overrides and expiry boundaries. |
| [L2124](../HISAB_Complete_Project_Research.md#L2124) | F20 overdue frequency | F05, F20 | D-D10.2 | 09.07 | Future | Verify four of ten overdue and recompute on corrections. |
| [L2125](../HISAB_Complete_Project_Research.md#L2125) | F20 partial repayment history | F05, F20 | D-D10.3 | 09.07 | Future | Check eight weighted days while ৳600 remains unpaid. |
| [L2126](../HISAB_Complete_Project_Research.md#L2126) | F20 repayment time | F05, F20 | D-D10.1 | 09.07 | Future | Verify 17 weighted days and allocation splitting. |
| [L2127](../HISAB_Complete_Project_Research.md#L2127) | F20 | F05, F06, F20 | D-A3.10, D-D10.1, D-D10.2, D-D10.3 | 09.07 | Future | Reconcile Rahim’s ৳130 credit, ৳50 paid and ৳80 outstanding. |
| [L2128](../HISAB_Complete_Project_Research.md#L2128) | F21 | F06, F21 | D-A3.11, D-A3.12, D-I7 | 12.02, 12.03 | Future | Reproduce 100 to 80 and missing-history states. |
| [L2129](../HISAB_Complete_Project_Research.md#L2129) | F21 direction (D-I7) | F21 | D-I7 | 12.02 | Future | Check both sides of the 15% change boundaries. |
| [L2130](../HISAB_Complete_Project_Research.md#L2130) | F21 speed (D-I7) | F21 | D-I7 | 12.03 | Future | Check speed quartiles, ties and eligible peer counts. |
| [L2131](../HISAB_Complete_Project_Research.md#L2131) | F21 periods | F06, F21 | D-A3.12, D-G5 | 12.02 | Future | Compare adjacent complete 7-day or 28-day periods offline. |

## Payments and splits

| Source | §18.1 case | Features | Decisions | Tasks | Status | Evidence to check |
|---|---|---|---|---|---|---|
| [L2132](../HISAB_Complete_Project_Research.md#L2132) | F22 | F02, F05, F06, F07, F15, F16, F17, F22 | D-A3.13 | 06.04, 08.10, 09.02, 09.04 | Future | Record manual methods and optional references once after retries. |
| [L2133](../HISAB_Complete_Project_Research.md#L2133) | F23 save failure | F02, F06, F07, F15, F23 | D-D3, D-H8, D-A3.3 | 08.03, 08.05, 09.02 | Future | Roll back a failed save, retry once and preserve a confirmed sale if PDF export fails. |
| [L2134](../HISAB_Complete_Project_Research.md#L2134) | F23 | F02, F03, F05, F06, F07, F11, F15, F17, F18, F22, F23 | D-D3, D-A3.13 | 08.03, 08.04, 08.06, 08.10 | Future | Require exact allocation and a single atomic group after duplicate sync. |
