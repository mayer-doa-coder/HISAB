# Study shop fixture

**Fixture `usability-v1` · Draft for 01.04 · Fictional data only**

Every session starts from this state. Reset it between participants. All names, prices and balances are invented. The fixture is separate from the D-L1 sales datasets, the RQ3 language sets and the P02 preview shop.

The study needs the complete app from P05–P13: real local saves, Hisab AI, reorder advice, cart suggestions, corrections and sync. Run it against an isolated test server with a fictional account (D-M3), never on a real shop. The P02 preview simulates these features and cannot run the study. A seeded fixture loader will be built before 15.07 and must reproduce the values below exactly.

## Shop settings

| Setting | Value |
|---|---|
| Shop name | নমুনা মুদি দোকান |
| Operator | Owner profile on a personal test phone |
| Timezone and business-day cutoff | Asia/Dhaka, midnight |
| Reporting week | Starts on Saturday |
| Supplier lead time | 2 days, shop default |
| Ordering interval | 7 days, shop default |
| Safety percentage | 20%, shop default |
| Opening cash in the drawer | ৳2,000, confirmed |
| Hisab AI reply mode and digits | Automatic. The digit setting follows the app language default. |
| Connection | Online at the start. Nothing pending sync. |

## Products

Names are stored once, exactly as written here, and appear the same in both interface languages. Each task uses its own product so that tasks stay independent.

| ID | Stored name | Price | Unit | Stock at start | Manual minimum | Used in |
|---|---|---:|---|---:|---:|---|
| p-sugar | চিনি 1kg | ৳140 | packet | 20 | — | A1 |
| p-tea | চা Premium 100g | ৳100 | packet | 6 | 5 | A2 |
| p-coke | Coke 250ml | ৳30 | bottle | 24 | — | B1 |
| p-egg | ডিম | ৳15 | piece | 60 | — | B3, D1–D3 |
| p-rice | Miniket চাল 5kg | ৳420 | bag | 8 | — | B5 |
| p-bread | পাউরুটি | ৳60 | piece | 15 | — | C1, C2 |
| p-butter | মাখন 100g | ৳120 | piece | 10 | — | C1 |
| p-jam | জ্যাম 200g | ৳180 | jar | 4 | — | C2 |

All products are counted. Every product is sold in whole units with no minimum order.

## Customers

Names are stored in Bangla script. The two Rahims share a name and differ only by nickname, to check that participants pick the right person. English task cards give a romanization in brackets.

| ID | Stored name | Romanization on English cards | Baki at start | Used in |
|---|---|---|---:|---|
| c-rahim-n | রহিম · উত্তর পাড়া | Rahim, North Para | ৳500 | A2 |
| c-rahim-s | রহিম · দক্ষিণ পাড়া | Rahim, South Para | ৳80 | B2 |
| c-karim | করিম | Karim | ৳250 | A3 |
| c-salma | সালমা | Salma | ৳350 | A4 |
| c-jamal | জামাল | Jamal | ৳1,200 | B4 |

Each balance is one opening balance dated before the session, with no due date, so nothing is overdue. Total baki at the start is **৳2,380**.

## Sales history

Day −1 is the business day before the session, day −30 is 30 business days earlier, and so on. History contains no sales on the session day, so Home starts at ৳0.

| Days | Sales | Purpose |
|---|---|---|
| −28 to −1 | One sale a day of 2 × Miniket চাল 5kg, paid in cash | Constant demand for the reorder task |
| −1 | Five sales of পাউরুটি + মাখন 100g, one of each, paid in cash | Bread → butter suggestion |
| −30 | Five sales of পাউরুটি + জ্যাম 200g, one of each, paid in cash | Bread → jam suggestion |

Stock at start already reflects this history. The history sales are complete and synced.

## Starting state the facilitator checks

| Where | Expected |
|---|---|
| Home | Today's sales ৳0, total baki ৳2,380, low stock 0 |
| Cashbook | ৳2,000 in the drawer |
| Sync status | Nothing pending |
| Stock | As in the products table |

## How the expected values were worked out

### Reorder advice for rice (task B5)

The rice sold exactly 2 bags on each of the last 28 days. That meets the live-advice minimum of 14 observed days and 3 selling days (D-I1). On a constant series, seven of the eight §8.2 methods forecast 2 bags a day: naïve, moving average, EWMA, seasonal naïve, Croston, TSB and Markov.

| Step | Value |
|---|---|
| Days covered: lead time + ordering interval | 2 + 7 = 9 days |
| Forecast demand D | 2 × 9 = 18 bags |
| Extra quantity at 20% | 18 × 20 / 100 = 3.6 bags |
| Shortfall: D + extra − stock | 18 + 3.6 − 8 = 13.6 bags |
| Suggested order, rounded up to whole bags | **14 bags** |

No low-stock alert appears for rice. Expected sales before the first delivery are 2 × 2 = 4 bags, which is less than the 8 in stock, and rice has no manual minimum.

**Check after 12.08.** SBA scales its forecast by (1 − α/2) and gives a different answer. With α = 0.1 it forecasts 1.9 bags a day and suggests 13 bags. With α = 0.2 it forecasts 1.8 and suggests 12. If 12.08 selects SBA as the production default, update task B5 before the protocol is frozen.

### Cart suggestions for bread (tasks C1 and C2)

The history holds N = 38 eligible baskets: 28 rice sales and 10 bread sales. Ten baskets contain bread, five contain butter and five contain jam.

| Check (D-J2) | Bread → butter | Bread → jam | Minimum |
|---|---|---|---|
| Eligible baskets N | 38 | 38 | 20 |
| Baskets with bread | 10 | 10 | 5 |
| Baskets with both | 5 | 5 | 3 |
| Confidence | 5/10 = 50% | 5/10 = 50% | 20% |
| Lift | 0.5 ÷ (5/38) = 3.8 | 0.5 ÷ (5/38) = 3.8 | 1.2 |

Both pairs qualify. With a 30-shop-day half-life, a basket from day −1 weighs 2^(−1/30) ≈ 0.977 and one from day −30 weighs 0.5. With bread in the cart, butter scores about 4.885 ÷ 7.385 ≈ 0.66 and jam about 2.5 ÷ 7.385 ≈ 0.34. The row therefore shows **মাখন 100g first and জ্যাম 200g second**. Both are in stock.

- In C1, once butter is in the cart, jam remains the only suggestion.
- C1 adds one bread-and-butter basket on the session day, which raises butter's score in C2 without changing the order.
- Rice baskets contain one product each, so they form no pairs. They do count toward N.

### Today's totals if every task ends as expected

| Measure | Start | End | Changes |
|---|---:|---:|---|
| Today's sales | ৳0 | ৳650 | A1 280 + A2 100 + C1 180 + C2 60 + corrected egg sale 30 |
| Cash in the drawer | ৳2,000 | ৳2,810 | +280 +60 +200 +180 +60 +30. A3 and the baki part of A2 add no cash. |
| Total baki | ৳2,380 | ৳2,370 | +40 (A2) +150 (A3) −200 (A4) |
| Low-stock products | 0 | 1 | চা Premium 100g reaches its minimum of 5 |
| Pending sync | 0 | 0 | After D3 |

| Product | Start | End |
|---|---:|---:|
| চিনি 1kg | 20 | 18 |
| চা Premium 100g | 6 | 5 |
| Coke 250ml | 24 | 24 |
| ডিম | 60 | 58 |
| Miniket চাল 5kg | 8 | 8 |
| পাউরুটি | 15 | 13 |
| মাখন 100g | 10 | 9 |
| জ্যাম 200g | 4 | 4 |

| Customer | Start | End |
|---|---:|---:|
| রহিম · উত্তর পাড়া | ৳500 | ৳540 |
| রহিম · দক্ষিণ পাড়া | ৳80 | ৳80 |
| করিম | ৳250 | ৳400 |
| সালমা | ৳350 | ৳150 |
| জামাল | ৳1,200 | ৳1,200 |

Use these end values only for the final consistency check. Score each task against its own expected change in [Tasks.md](Tasks.md), so that an earlier mistake does not fail a later task.
