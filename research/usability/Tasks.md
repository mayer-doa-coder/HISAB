# Study tasks · অংশগ্রহণকারীর কাজ

**Fixture `usability-v1` · Draft for 01.04 · Owner wording review completed 28 December 2026**

There are 14 scored tasks in four groups from §16.6, plus one unscored practice task. Give the participant one card at a time, in the session language. Each card states a goal and never the steps. Read the card aloud if asked. Rereading the card does not count as help.

The two versions of each card carry the same facts, names, quantities and amounts. Bangla cards use Bangla digits and English cards use Latin digits. Stored names appear exactly as they do in the app, in bold. English cards add a romanization in brackets.

Run the tasks in the order below. The offline tasks come last because they change the connection. Each task changes only its own records, so an earlier mistake cannot change a later task's expected result. Check cash as a change from the start of the task.

| ID | Group | Goal | Records |
|---|---|---|---|
| P0 | Practice, unscored | Find today's sales | Home |
| A1 | Sales, baki and repayments | Cash sale | চিনি 1kg |
| A2 | Sales, baki and repayments | Sale with part paid and the rest on baki | চা Premium 100g, রহিম · উত্তর পাড়া |
| A3 | Sales, baki and repayments | Add baki without a sale | করিম |
| A4 | Sales, baki and repayments | Receive a repayment | সালমা |
| B1 | Finding information | Stock through the regular screens | Coke 250ml |
| B2 | Finding information | Balance through the regular screens | রহিম · দক্ষিণ পাড়া |
| B3 | Finding information | Stock through Hisab AI | ডিম |
| B4 | Finding information | Balance through Hisab AI | জামাল |
| B5 | Finding information | Find and explain a reorder suggestion | Miniket চাল 5kg |
| C1 | Cart suggestions | Add a suggested item | পাউরুটি, মাখন 100g |
| C2 | Cart suggestions | Dismiss a suggestion | পাউরুটি, জ্যাম 200g |
| D1 | Offline use and correction | Sell offline and find the sale after reopening | ডিম |
| D2 | Offline use and correction | Correct the offline sale | ডিম |
| D3 | Offline use and correction | Confirm the sale synced after reconnecting | ডিম |

## P0 · Practice

| English | বাংলা |
|---|---|
| Find out how much the shop has sold today. Tell me the amount. | আজ দোকানে মোট কত টাকা বিক্রি হয়েছে খুঁজে বের করুন। টাকার পরিমাণটি আমাকে বলুন। |

**Expected** — ৳0. Use this task to settle the participant and explain thinking aloud. Help is allowed. Do not record it.

## A1 · Cash sale

| English | বাংলা |
|---|---|
| A customer buys 2 packets of **চিনি 1kg** and pays the full amount in cash. Record the sale. | একজন ক্রেতা ২ প্যাকেট **চিনি 1kg** কিনলেন এবং পুরো টাকা নগদে দিলেন। বিক্রিটি অ্যাপে লিখে রাখুন। |

**Expected** — One sale of ৳280, fully paid in cash. চিনি 1kg falls from 20 to 18. Cash rises by ৳280. No baki changes.

**Complete when** the sale is saved with the right product, quantity and payment.

## A2 · Part paid, the rest on baki

| English | বাংলা |
|---|---|
| **রহিম · উত্তর পাড়া** (Rahim, North Para) buys 1 packet of **চা Premium 100g**. He pays ৳60 in cash now and will pay the rest later. Record the sale. | **রহিম · উত্তর পাড়া** ১ প্যাকেট **চা Premium 100g** কিনলেন। তিনি এখন ৳৬০ নগদ দিলেন, বাকি টাকা পরে দেবেন। বিক্রিটি অ্যাপে লিখে রাখুন। |

**Expected** — One sale of ৳100: ৳60 cash and ৳40 baki for রহিম · উত্তর পাড়া. His baki rises from ৳500 to ৳540. রহিম · দক্ষিণ পাড়া stays at ৳80. চা Premium 100g falls from 6 to 5, and its low-stock alert appears. Cash rises by ৳60.

**Complete when** the sale is saved with ৳60 cash and ৳40 baki on the North Para customer. Code `E1` if the South Para Rahim is chosen.

## A3 · Add baki

| English | বাংলা |
|---|---|
| **করিম** (Karim) took some goods earlier that were never written down. The stock is already correct. Add ৳150 to Karim's baki. | **করিম** আগে কিছু মাল নিয়েছিলেন, সেটি লেখা হয়নি। স্টকের হিসাব ঠিক আছে। করিমের বাকিতে ৳১৫০ যোগ করুন। |

**Expected** — Karim's baki rises from ৳250 to ৳400. No sale is created. Stock and cash do not change.

**Complete when** ৳150 of new baki is saved for করিম. Recording a sale instead counts as an incomplete attempt with code `E3`.

## A4 · Repayment

| English | বাংলা |
|---|---|
| **সালমা** (Salma) pays back ৳200 of what she owes, in cash. Record the payment. | **সালমা** তাঁর বাকির মধ্যে ৳২০০ নগদে শোধ করলেন। পরিশোধটি অ্যাপে লিখে রাখুন। |

**Expected** — Salma's baki falls from ৳350 to ৳150. Cash rises by ৳200. No sale is created.

**Complete when** a ৳200 cash repayment is saved for সালমা.

## B1 · Stock through the regular screens

| English | বাংলা |
|---|---|
| Without using Hisab AI, find out how many **Coke 250ml** bottles are in stock. Tell me the number. | স্টকে কত বোতল **Coke 250ml** আছে, খুঁজে বের করুন। এ জন্য “হিসাব এআই” ফিচারটি ব্যবহার করবেন না। সংখ্যাটি আমাকে বলুন। |

**Expected** — 24 bottles. Nothing changes.

**Complete when** the participant says 24. Using Hisab AI is route `ask` and counts as incomplete for this task.

## B2 · Balance through the regular screens

| English | বাংলা |
|---|---|
| Without using Hisab AI, find out how much **রহিম · দক্ষিণ পাড়া** (Rahim, South Para) owes. Tell me the amount. | হিসাব এআই ব্যবহার না করে, **রহিম · দক্ষিণ পাড়া**-র কাছে কত টাকা বাকি আছে খুঁজে বের করুন। টাকার পরিমাণটি আমাকে বলুন। |

**Expected** — ৳80. Nothing changes.

**Complete when** the participant says ৳80 for the South Para customer. Saying ৳540 or ৳500 means the wrong Rahim, code `E1`, and counts as incomplete unless the participant corrects it.

## B3 · Stock through Hisab AI

| English | বাংলা |
|---|---|
| Use Hisab AI to find out how many **ডিম** (eggs) are in stock. Type the question in your own words. | **হিসাব এআই** ব্যবহার করে জেনে নিন স্টকে কয়টি **ডিম** আছে। প্রশ্নটি নিজের ভাষায় লিখুন। |

**Expected** — Hisab AI answers with 60 pieces. Nothing changes.

**Complete when** Hisab AI shows the stock and the participant reports 60. A clarification that the participant answers correctly still counts. Do not copy the typed question into shared records (see the [protocol](README.md#hisab-ai-tasks)).

## B4 · Balance through Hisab AI

| English | বাংলা |
|---|---|
| Use Hisab AI to find out how much **জামাল** (Jamal) owes. Type the question in your own words. | **হিসাব এআই** ব্যবহার করে জেনে নিন **জামাল**-এর কাছে কত টাকা বাকি। প্রশ্নটি নিজের ভাষায় লিখুন। |

**Expected** — Hisab AI answers with ৳1,200 for জামাল. Nothing changes.

**Complete when** Hisab AI shows the balance and the participant reports ৳1,200.

## B5 · Reorder suggestion

| English | বাংলা |
|---|---|
| Find out how many bags of **Miniket চাল 5kg** the app suggests buying. Tell me the number and why the app suggests it. | অ্যাপটি **Miniket চাল 5kg** কত বস্তা কেনার পরামর্শ দিচ্ছে, খুঁজে বের করুন। সংখ্যাটি আর অ্যাপ কেন এই পরামর্শ দিচ্ছে, তা আমাকে বলুন। |

**Expected** — 14 bags. The explanation shows about 2 bags sold per day, 9 days covered (2 days for delivery and 7 until the next order), 18 bags of expected sales, 3.6 bags extra at 20%, and 8 bags in stock. See the [calculation](Fixture.md#reorder-advice-for-rice-task-b5). Nothing changes. Recheck this value after 12.08 selects the forecasting method.

**Complete when** the participant says 14 and gives at least one correct reason from the explanation: expected sales, days covered, the extra amount or the stock on hand. Either route counts. Record whether it was `screens` or `ask`.

## C1 · Add a suggested item

| English | বাংলা |
|---|---|
| A customer is buying 1 **পাউরুটি**. They also want the butter the app suggests. Add that butter from the suggestion and finish the sale with cash. | একজন ক্রেতা ১টি **পাউরুটি** কিনছেন। অ্যাপ যে মাখনের পরামর্শ দেবে, ক্রেতা সেটিও নিতে চান। পরামর্শ থেকে মাখনটি যোগ করুন, তারপর নগদে বিক্রি শেষ করুন। |

**Expected** — The suggestion row shows মাখন 100g first and জ্যাম 200g second. The cart holds 1 পাউরুটি and 1 মাখন 100g for ৳180, paid in cash. Bread and butter each fall by 1. Cash rises by ৳180.

**Complete when** the sale is saved with exactly those two items. Record route `suggestion` or `manual`. Adding butter by hand gives the right sale but does not test the suggestion, so report the two routes separately.

## C2 · Dismiss a suggestion

| English | বাংলা |
|---|---|
| Another customer is buying 1 **পাউরুটি** and paying cash. They do not want jam. Make sure the app stops suggesting jam for this sale, then finish the sale. | আরেকজন ক্রেতা ১টি **পাউরুটি** কিনছেন, নগদে টাকা দেবেন। তিনি জ্যাম চান না। এই বিক্রিতে অ্যাপ যেন আর জ্যামের পরামর্শ না দেয়, তা নিশ্চিত করুন। তারপর বিক্রি শেষ করুন। |

**Expected** — জ্যাম 200g is dismissed and disappears from the row for this sale. The sale holds only 1 পাউরুটি for ৳60, paid in cash. Bread falls by 1 and jam stays at 4. Cash rises by ৳60.

**Complete when** jam was dismissed and the sale holds bread only. Finishing without dismissing jam is incomplete. Adding jam is code `E7`.

## D1 · Sell offline and reopen

**Before the card** — The facilitator turns on airplane mode and checks that the phone has no connection. This is not timed.

| English | বাংলা |
|---|---|
| The phone has no internet now. A customer buys 3 **ডিম** (eggs) and pays cash. Record the sale. After that I will close and reopen the app. Then show me the sale again. | ফোনে এখন ইন্টারনেট নেই। একজন ক্রেতা ৩টি **ডিম** কিনে নগদে টাকা দিলেন। বিক্রিটি অ্যাপে লিখে রাখুন। এরপর আমি অ্যাপটি বন্ধ করে আবার খুলব। তখন বিক্রিটি আবার আমাকে দেখান। |

**Expected** — One sale of ৳45 is saved on the phone and shown as waiting to sync. Eggs fall from 60 to 57. Cash rises by ৳45. After the app is force-closed and reopened, the same sale is still there and still waiting.

**Complete when** the participant saves the sale and then finds it after the reopen. Pause the clock while the facilitator closes and reopens the app.

## D2 · Correct the sale

The phone stays offline.

| English | বাংলা |
|---|---|
| The customer actually took 2 eggs, not 3. Correct the sale. | আসলে ক্রেতা ৩টি নয়, ২টি ডিম নিয়েছিলেন। বিক্রিটি ঠিক করুন। |

**Expected** — The result is equivalent to one sale of 2 eggs for ৳30. The original 3-egg sale stays in the history as corrected, not deleted. Eggs end at 58, one more than before the task. Cash ends ৳15 lower than before the task, so the eggs bring in ৳30 in total. Both changes wait to sync.

**Complete when** the end state matches. Record route `correction` for reversing or correcting the sale, or `return` for recording a one-egg customer return. Report the two routes separately. They leave the same stock and cash but different records.

## D3 · Reconnect and check

**Before the card** — The facilitator turns off airplane mode and checks that the connection is back.

| English | বাংলা |
|---|---|
| The internet is back. Make sure the egg sale has been sent and is no longer waiting. | ইন্টারনেট সংযোগ ফিরে এসেছে। ডিমের বিক্রির তথ্য পাঠানো শেষ হয়েছে কি না, দেখে নিশ্চিত করুন। |

**Expected** — The phone shows the egg changes as synced and nothing pending. Eggs stay at 58 and nothing is duplicated.

**Complete when** the participant points to the synced status. After the session the facilitator checks the test server. It must hold one corrected egg sale with its original, with no duplicate effects. Record a server mismatch as a defect, not a participant error.

## After the last task

Run the [end-of-session check](Fixture.md#todays-totals-if-every-task-ends-as-expected), then give the [questionnaire](Questionnaire.md). Record any difference from the expected end values on the session sheet before resetting the shop.
