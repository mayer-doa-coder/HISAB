# PV11 · Galaxy A15 TalkBack check

**23 December 2026 · Conditional pass.** The owner found one-handed operation comfortable for now. TalkBack reached the relevant controls and figures in sequence in both app languages. The owner heard English, but the original speech setup skipped Bangla labels and sometimes spoke only the button role. With Google speech and Bangla (Bangladesh) selected temporarily, the owner confirmed clear Bangla words and button names. The original speech setup still has this limitation.

## What was checked

- Galaxy A15 SM-A155M, Android 16, Samsung TalkBack 16.2.00.13, touch exploration on, 100% text. The [compact and 200% checks](README.md) were separate emulator tests.
- Unchanged preview APK `9cccb9e5` at `f1eab6d` plus local work. Only synthetic shop data was used. A temporary Android test helper observed accessibility focus with Android's `FLAG_DONT_SUPPRESS_ACCESSIBILITY_SERVICES`. It started focus on a known label, sent the configured TalkBack Next shortcut (Meta + Right) through a temporary input device and read the focused node and its labels. It used accessibility actions to enter values and open screens. The initial short wait at the keyboard was insufficient. Waiting for focus to settle reached the cash field.
- An initial test selected the Baki amount label instead of the navigation tab, and another started at the lower Back button in the picker. Repeating from the correct tab and top Back control verified the missing sequences. The order below combines those runs. The owner evaluated audible speech. The focus record does not establish pronunciation of every value or automatic initial focus.
- The Google engine reported a `bn_BD` voice. With the owner's permission the engine and voice were selected temporarily. Both original speech preferences were restored, the Samsung TTS service was active again and TalkBack, touch exploration and the Bangla app locale remained enabled. The original test package `8339d845` was restored and the temporary helper removed. No app code or permanent phone settings changed.

## Reading order observed

| Screen | Forward sequence or finding |
|---|---|
| Setup | Sample notice, brand, language switch, introduction, three numbered steps and setup button. |
| Home | Shop and sample notice, sales, baki, low stock, New Sale, offline state, unavailable actions, then Home, Sales, Baki, Stock and More. |
| Sale | Product, price, quantity, total, cash, baki, customer and review. Negative cash exposed the correction and disabled review. The error was available on the field and as a separate message, so it may be repeated. |
| Customer picker | Customer instruction, Rahim North, Rahim South, Back, Cancel and language switch. Each customer had its own focus stop. |
| Review | Product, one packet, Rahim North, cash ৳60, baki ৳40, total ৳100, Confirm, Edit, failed-save example, Cancel and language switch. |
| Result and Sales | Success, product and payment details, connection pending, Done. Sales exposed the pending state, sample sync error action, sale details and New Sale. The Bangla failed-save example exposed its error and return actions. |
| Baki and Stock | North grouped with ৳40, South with ৳0. Stock exposed the product, price, five packets, minimum five and low-stock warning. |
| More | Report with labeled amounts, Ask example and reply, unavailable Cashbook, Settings, language, reset and leave. |

For a repeat check, use the [fictional sale](../../Preview_Scenarios.md#review-1-on-the-samsung-a15). With TalkBack on, swipe right to move to the next item and double-tap to activate it. Compare the spoken name, amount and role. If only roles are heard, check the selected speech engine and voice in [Samsung's text-to-speech settings](https://www.samsung.com/us/support/answer/ANS10003701/). The preview keeps its own display language. The speech preference applies across the phone.

This closes the remaining preview checks for the tested voice configuration. The full owner walkthrough (PV13) is still pending.
