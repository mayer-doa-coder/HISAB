# HISAB first preview scenarios

**01.07 · Preview portion only · 31 December 2026 · PV01–PV10 and PV12 passed locally. [PV11](evidence/02.10/TalkBack.md#revised-preview-on-31-december-2026) passed on the revised A15 build with Google Bangla speech. The original speech setting skipped Bangla labels. [PV13](evidence/02.11/README.md#owner-approval-on-31-december-2026) passed offline. The owner approved the current design and payment wording.**

For PV02, see the [device results](evidence/P01_P02_History.md#L37) and [repeatable checks](../android/README.md#verify-pv02-on-a-selected-device). The product and amounts are synthetic typography samples. The interactive sale uses the same product label.

For [PV03](../android/README.md#verify-pv03-language-persistence), English and Bangla each survived an offline restart on Android 8.0. The Galaxy A15 was online. Switching preserved the setup retry, fictional shop, tab and zero totals. In 02.10, switching in the form and at review preserved the product, customer and payment amounts. Two immediate confirmation actions recorded one sample sale.

For [PV04](../scripts/README.md#pv04-translation-checks), the clean local Android build passed. Separate missing Bangla and English keys failed with the expected names. Restoring the copies passed. See [original local results](evidence/P01_P02_History.md#L25) and [02.08 verification](evidence/02.08.md) for the hosted Android revision and the separate server workflow.

For [PV05](../android/README.md#verify-pv05-isolation), the final preview ran offline on Android 8.0 and online on the Galaxy A15. See the emulator screenshots of [Stock](evidence/02.09/stock-bn.png), [Baki](evidence/02.09/baki-bn.png) and [More](evidence/02.09/reset-en.png), and the A15 screenshots of [Bangla Stock](evidence/02.09/a15-stock-bn.png) and [English reset](evidence/02.09/a15-reset-en.png). The low-stock example changes only the packet count from six to five. Two resets returned Home with six packets and zero sales, baki and alerts. Reset retained the language. PV12 now also covers confirmed sales, the cart and pending indicators. Signed release inspection is due in 16.01.

For [PV03 and PV06–PV12](evidence/02.10/README.md), see the 02.10 device results, screenshots, limits and [repeatable checks](../android/README.md#verify-the-interactive-preview). The preview only simulates today's report, one scripted Ask reply and offline sync states.

The first walkthrough asks whether a shopkeeper can find a product, understand who owes what, cancel safely and see the result of one confirmed sample sale. Use the [P02 roadmap](../HISAB_Build_Roadmap.md#p02--executable-foundation-and-interactive-preview) and the [specification](../HISAB_Complete_Project_Research.md) §§3, 5, 7.1, 10.1, [18.1](../HISAB_Complete_Project_Research.md#181-requirements-to-verification-summary) and [21](../HISAB_Complete_Project_Research.md#21-decision-register-and-required-artifacts).

## Review 1 on the Samsung A15

1. Open the preview offline. Find the sample-data label, switch from Bangla to English and enter the fictional shop. Try the other language too.
2. From Home choose New Sale. Select one packet costing ৳100. Enter ৳60 as the cash payment. Check that ৳40 is left to pay. The customer can pay more cash or have the remaining amount recorded as baki.
3. Choose Baki for ৳40 and select the sample customer. Review the amounts, then cancel. Check Home, Baki and Stock against the starting values below.
4. Repeat and confirm once. Find the new balance, check stock and compare today's sales in Home, Reports and the example Hisab AI reply. Reset the shop.

Follow the [six guided steps](evidence/02.11/README.md#what-to-try-on-the-a15) and ask which labels, totals or actions were confusing. Record feedback separately from automated checks.

## Repeatable fictional shop

The preview uses one fictional shop day. Use one product, `চা Premium 100g`, sold in whole packets. Start with six counted packets, a manual minimum of five and no forecast history. Give two fictional customers the same name, Rahim, with distinct nicknames North and South and separate IDs. Select North. These examples are independent of the research datasets.

| Sample state | Sales today | Cash applied | North baki | South baki | Packets left | Low-stock products |
|---|---:|---:|---:|---:|---:|---:|
| Start, cancel, failed confirmation or reset | ৳0 | ৳0 | ৳0 | ৳0 | 6 | 0 |
| One confirmed sale | ৳100 | ৳60 | ৳40 | ৳0 | 5 | 1 |

Use integer poisha. One packet at 10,000 poisha gives a total of 10,000. Allocate 6,000 to cash and explicitly assign 4,000 to baki. The cash allocation is separate from optional cash tender. Leave tender blank for this example. The low-stock alert appears at the manual minimum.

## Preview checks

Each row links a roadmap task to the relevant features, decisions and §18.1 checks. The §18.1 **P02 interactive preview** row applies throughout 02.09–02.11. The other rows supply examples and expected UI behavior. Their full tests remain open.

| Case and task | Action and expected result | Features and decisions | §18.1 check |
|---|---|---|---|
| PV01 · 02.05 | Open and reopen setup offline on API 26. Explain which step needs internet and show retry. Simulate interrupted setup in the preview. Only the fictional shop is accessible. Use the shared Material 3 theme, rounded cards, subtle elevation and visible press feedback from setup through Home. | F06, F08, F12, F13 · D-A1, D-C1, D-H1, D-K1 | First use, interface, Android compatibility |
| PV02 · 02.06 | On a fresh install check Bangla first, an easy English switch and হিসাব / HISAB branding separate from the shop name. Check Noto Sans Bengali and Merriweather in the mixed product label, ৳১০০ and ৳100. Keep the product's embedded digits intact. | F08, F14 · D-H1, D-M1 | Bilingual keys and mixed fonts, app identity |
| PV03 · 02.07 | Use AndroidX per-app language settings. Switch to English and reopen offline. Switch back to Bangla and reopen again. The selected language persists. Switch with a sample sale visible and check the same shop, item, amounts and customer remain selected without duplicate changes. | F08, F13 · D-H1, D-M1 | Language switching, interface, app identity |
| PV04 · 02.08 | Automate a clean Android build, lint, focused tests and translation checks. Remove one key from each language in separate temporary runs. Each must fail and identify the missing key. Restore and rerun successfully. Verify the server workflow separately under 02.08. | F08, F14 · D-A1, D-H1 | Bilingual keys, clean builds |
| PV05 · 02.09 | Inspect the preview ID for a suffix distinct from `io.github.mayerdoacoder.hisab`. Launch without an account or server. Keep a localized sample-data label visible throughout. Check source sets, build contents and runtime behavior for no real credentials, OTP, live services or business storage. Exclude preview entry points and fixtures from release. Repeat on the signed APK in 16.01. | F12, F14 · D-C1, D-M1, D-M3, D-M4 | App identity, research demo isolation, P02 preview |
| PV06 · 02.10 | Open Home, Sales, Baki, Stock and More in both languages. Home shows all three summaries and New Sale, Add Baki, Receive Payment and Add Stock. New Sale opens the sale form. Show unavailable actions clearly and prevent side effects. Back returns to the previous screen. | F08, F13 · D-H1, D-E5 | Dashboard totals and quick actions, interface |
| PV07 · 02.10 | Select the product and enter one packet. Use a numeric keyboard for quantity and amounts. Try zero and fractional packets, malformed cash and negative cash. Explain the error and block confirmation. Try ৳৬০ and ৳60 separately. Both leave ৳40 unallocated. Require explicit Baki selection and a customer. Block a one-poisha shortfall or excess. | F01, F02, F04, F05, F08, F22, F23 · D-E1.2, D-D1.1, D-D3, D-A3.13, D-G2 | Quantity precision, customer selection, F23 mismatch and missing customer |
| PV08 · 02.10 | Show both Rahims. Back out of selection, then select North and cancel at review. No sale, pending item, stock change or debt appears. Simulate a failed confirmation separately. Show an error with a way back, no success or receipt and unchanged starting values. | F02, F03, F04, F05, F23 · D-G2, D-D3 | Customer selection, F23 save failure |
| PV09 · 02.10 | Review product, quantity, customer, total, cash and baki. Confirm once and try a rapid second tap. Show one sample success and the confirmed values exactly once. Check the manual low-stock alert on Home and Stock. | F02, F03, F05, F13, F22, F23 · D-D3, D-E5, D-A3.13 | F01–F05, F13 low stock, F23 |
| PV10 · 02.10 | Open today's sample sales report and the scripted Hisab AI example `ajke koto sell hoise` (§7.1). Both agree with Home before and after the sale. Neither changes any value. Label unsupported actions and keep the regular checkout usable without Hisab AI. | F08, F13, F16 · D-H2, D-A3.4, D-G5 | F08 typed queries, dashboard, business dates, F16 reports |
| PV11 · 02.10 | On a small screen in both languages enlarge text and use a screen reader. Check contrast, focus order, one-handed reach, labeled targets (48 dp reference), aligned totals, errors and reachable confirmation with a longer label such as `চা Premium Special Edition 100g`. Show loading, empty, disabled, success, offline, pending and error examples. Distinguish sample save, waiting for connection and failure with words and icons. | F06, F07, F08, F12, F13 · D-H1, D-F3 | Interface, temporary failures |
| PV12 · 02.09, 02.10 | Reset after success, then reset again. Restore the starting values and clear the cart, chosen customer, sample messages and pending indicators. Check Home, Baki, Stock, Reports and Ask. Never reset real shop data. | F03, F05, F12, F13, F16 · D-H1, D-M4 | P02 preview cancellation, reset and isolation |
| PV13 · 02.11 | Install the preview on the [A15 or a verified emulator](Android_Device_Plan.md). Run the walkthrough, capture fictional-only screenshots, fix blocking navigation or comprehension problems and rerun affected cases. Offer review 1. | F08, F12, F13, F14 · D-H1, D-K1, D-M1 | P02 preview, interface, app identity |

## Evidence to collect in P02

For each run record case ID, date, revision, build variant, device or image, Android version, language, expected and observed outcomes, pass/fail/blocked status and a sanitized evidence link. In [PROGRESS.md](PROGRESS.md) include verified build and install commands, APK path, reset instructions, simulations, remaining issues and owner feedback.

Navigation, language persistence, build checks and preview isolation require direct verification. Setup, sale, baki, stock, reports, Ask and sync are simulations. Keep real authorization, atomic financial writes, restart durability, retries, query accuracy, formal research and release checks open. No historical measurements or owner acceptance are claimed here.
