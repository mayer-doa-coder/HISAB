# 02.11 · First interactive preview review

23–25 December 2026 · PV13 · Windows · JDK 21 · main `f1eab6d` with local work · [preview scenarios](../../Preview_Scenarios.md)

## What to try on the A15

Use **হিসাব প্রিভিউ / HISAB Preview**. This is a fictional shop. No phone number, account or shop information is needed. Setup, sales, stock, debt, the daily report, a single Hisab AI reply and sync are simulated. Force-stopping ends the sample session. Language persists.

1. **Setup** — Find the sample notice, choose English, start sample setup and retry the intentional interruption. [Home](khata/home-en.png) should show zero sales, baki and low-stock products.
2. **Start a sale** — Choose New Sale and select চা Premium 100g. Keep one packet. Enter 60 as cash and dismiss the keyboard. Check that the screen shows ৳40 left to pay.
3. **Review and cancel** — Choose **Set ৳40 as baki** (previously **Put the rest on baki**), select Rahim · North and [review the split](khata/review-en.png). Cancel the sale. Home and Baki should still show zero and Stock should show six packets.
4. **Confirm** — Repeat the sale. Switch to বাংলা at review and check that the amounts and customer stay the same. Confirm once and check the [receipt](baseline/receipt-bn.png). Tap শেষ to return.
5. **Check all five tabs** — [Home](khata/home-sold-bn.png) should show ৳100 sales, ৳40 baki and one low-stock product. Sales should show one pending sale. Baki should show North owing ৳40 and South ৳0. Stock should show five packets. In More, compare the [report and scripted answer](../02.10/api26-insights-bn.png) to Home.
6. **Reset and review** — In More, choose Reset sample shop (নমুনা দোকান রিসেট করুন). The starting values should return and the selected language should stay. Note anything hard to find, read or tap, and anything that looked like a real save or a real network error.

## Build and run

From the repository root with the [Android tools](../../../android/README.md#tools) installed, set `$serial` to the intended device from `adb devices`. The offline build uses the existing dependency cache. See [Android setup](../../../android/README.md#build-and-check) for a first build.

```powershell
.\android\gradlew.bat -p android --offline --max-workers=2 --console=plain :app:assemblePreview :app:assemblePreviewAndroidTest checkTranslations
python scripts/check_android_identity.py
adb -s $serial install --user 0 -r android/app/build/outputs/apk/preview/app-preview.apk
adb -s $serial shell am start -W -a android.intent.action.MAIN -c android.intent.category.LAUNCHER -n io.github.mayerdoacoder.hisab.preview/io.github.mayerdoacoder.hisab.MainActivity
```

The identity script also needs the existing debug and unsigned release APKs. For automated checks use a disposable device, separately from the owner session. The optional capture flags save only the Compose content in the preview cache.

```powershell
adb -s $serial install --user 0 -r android/app/build/outputs/apk/androidTest/preview/app-preview-androidTest.apk
adb -s $serial shell am instrument --user 0 -w -e capturePV10 true -e capturePV05 true -e capturePV13 true -e class "io.github.mayerdoacoder.hisab.SampleCheckoutTest,io.github.mayerdoacoder.hisab.SetupNavigationTest#switchingLanguagesPreservesRetryShopTabAndTotals" io.github.mayerdoacoder.hisab.preview.test/androidx.test.runner.AndroidJUnitRunner
```

## Technical verification on 23 December

- The preview and test APKs built successfully. All 88 localized entries and all three variant identity and isolation checks passed. The preview SHA-256 was `9cccb9e5abab9c99112259a3b2e8e11beeb09fd583895b7f02e087a6cebbcc3e`.
- The connected Samsung Galaxy A15 SM-A155M, Android 16, 1080 × 2340 at 450 dpi and 100% font size, already had the identical preview and test APKs. Launch succeeded in Bangla. The [PV11 checks](../02.10/TalkBack.md) remain valid for this build. The owner found one-handed use comfortable. The original voice skipped Bangla names and Google Bangla speech worked.
- The initial ADB connection stalled during emulator startup. Restarting the local bridge and reconnecting the emulator restored access. Five focused tests passed on read-only `hisab_api26`, Android 8.0 x86_64, 720 × 1280 at 320 dpi, 100% font size, animations off, airplane mode on and no active default network. See the original [Home](baseline/home-en.png), [review](baseline/review-en.png), [receipt](baseline/receipt-bn.png), and [updated Home after the sale](baseline/home-sold-bn.png). The [report and Ask capture](../02.10/api26-insights-bn.png) is byte-identical to the one from 02.10.
- The checks covered setup retry, switching languages, unavailable actions, invalid amounts, separate customers, cancellation, failed save, rapid confirmation, the five tabs, report and Ask agreement, simulated sync failure and retry, and two resets. The expected amounts and counts above matched the observed results.

## Owner feedback

On 25 December the owner reported that setup worked and that the font sizes and families were comfortable. The overall appearance felt generic. The revised design uses an original shopfront illustration on the stitched red khata cover, a small ledger icon beside the shop name, warmer paper and ruled setup steps. The illustration is decorative and yields its space to large text. The existing type scale, font families, touch targets and navigation remain.

In step 2 the owner confirmed the amounts were correct but found the wording confusing. The first revision replaces “Cash applied” with “Cash payment” and “Unallocated” with an explanation of the choices. The baki button shows the actual amount. A separate shortfall warning applies once baki is already selected. Cash tender, change and real payments remain outside this preview.

In step 3 the owner confirmed that canceling left the starting values intact. “Put the rest on baki” left the fate of the ৳40 unclear. The revised wording explains that the customer pays later. Review now states who will owe the amount if the sale is confirmed. This explanation is specific to a sale with baki and disappears after confirmation.

In step 4 the owner found language switching, the receipt and the distinction between saving and waiting for a connection clear.

In step 5 the owner reported that all five destinations were easy to check and the amounts matched, including the report and Ask example. In step 6 the owner confirmed that resetting cleared the sale, baki and alert, restored six packets and kept Bangla selected. No further issues were reported.

Review 1 is complete on the earlier A15 build. The A15 was disconnected during the 25 December revisions. See the [later phone check](#galaxy-a15-recheck-on-29-december).

## Revised preview on 25 December

| Screen | Bangla | English |
|---|---|---|
| Setup | [Khata and steps](khata/setup-bn.png) | [Khata and steps](khata/setup-en.png) |
| Home | [After one sale](khata/home-sold-bn.png) | [Before a sale](khata/home-en.png) |
| Cash payment | [৳৪০ left](khata/payment-bn.png) | [৳40 left](khata/payment-en.png) |
| Review | [Customer and amount](khata/review-bn.png) | [Customer and amount](khata/review-en.png) |

The [checkout](../../../android/app/src/preview/java/io/github/mayerdoacoder/hisab/preview/SampleCheckout.kt) and preview strings changed. Payment arithmetic, customer selection and confirmation behavior stayed the same. Shared setup and Home use decorative vector drawables with no extra accessibility stops. The [earlier PV11 results](../02.10/TalkBack.md) cover the previous A15 build. Live TalkBack was not repeated on the revised text.

On the same offline API 26 emulator, all 13 device tests passed after the visual and payment changes. After adding the explicit customer explanation, the five focused tests above passed again. The English-start setup and checkout cases also passed at 100% and 200% text. The tests checked the explanation in both languages, its removal on success, the one-poisha shortfall and excess cases, and access to the last setup instruction by scrolling above the retry button.

The final preview SHA-256 was `7c02a2ef9bd10ebb370abb28d35ed2c844615262af3daa622beb6c4d412adb42`. Ktlint, 90 localized entries and APK identity and isolation checks passed. Preview lint before the final explanation change reported zero errors and five existing warnings. Debug and unsigned release were rebuilt after the shared visual changes. The final edits affected only preview and test sources.

## Galaxy A15 recheck on 29 December

29 December 2026 · PV11 and PV13 follow-up · `main` at `dfe892c` · Samsung Galaxy A15 SM-A155M · Android 16 · 1080 × 2340 · 450 dpi · 100% text.

Updated `io.github.mayerdoacoder.hisab.preview` and its instrumentation APK over USB. The installed preview matched the local APK SHA-256 `fa3e7d4f1d930bbe72d1d72a3366a351b649256f2d9cb2ccd91f323826d832f3`. The update kept Bangla selected. These screenshots show only the app and use fictional records.

| Screen | Bangla | English |
|---|---|---|
| Home before a sale | [খাতা](a15/home-bn.png) | [Khata](a15/home-en.png) |
| Cash entered | [আরও ৳৪০ দিতে হবে](a15/payment-bn.png) | [৳40 left to pay](a15/payment-en.png) |
| Review before confirmation | [ক্রেতা ও বাকি](a15/review-bn.png) | [Customer and baki](a15/review-en.png) |
| More after confirmation | [রিপোর্ট ও হিসাব এআই](a15/insights-bn.png) | [Reports and Hisab AI](a15/insights-en.png) |

**Device review** — The stitched red sales card and shop illustration leave the total and New Sale button easy to find. The sample notice remained visible. No clipped amounts or overlapping controls were observed on these screens. The revised wording addresses the earlier confusion in two steps.

1. For one ৳100 packet of চা Premium 100g with ৳60 paid, the app explains that ৳40 remains unpaid and the customer can pay it later. The action names the amount in both languages, “৳৪০ বাকিতে রাখুন” and “Set ৳40 as baki”. Review stayed disabled until the split and customer were complete.
2. Review names Rahim · North and says that confirming will add ৳40 to his baki. Switching languages retained the customer and split. Editable numbers kept the digits entered, while displayed totals followed the selected language.

Confirming once produced a sample receipt waiting for a connection. Sales contained one pending sale. North owed ৳40 and South owed ৳0. Stock showed five packets and Home showed one low-stock product. Reports and the scripted Hisab AI reply agreed on ৳100. Reset restored six packets, zero sales, zero baki and zero alerts. The phone was returned to Bangla Home.

**Automated results** — All four `SampleCheckoutTest` cases and `SetupNavigationTest#switchingLanguagesPreservesRetryShopTabAndTotals` passed starting in Bangla (5/5). The language-switching sale and setup cases also passed starting in English (2/2 repeats). The checks included invalid inputs, one-poisha differences, cancellation, failed saves, double confirmation, the 48 dp confirmation height and repeated reset.

**29 December accessibility check** — The Android accessibility tree exposed the cash, baki and total labels with their amounts, the customer explanation and the confirmation action. TalkBack was off during this check.

## Owner approval on 31 December 2026

The owner approved the current khata design and payment wording for this preview. Both may change later. The [live TalkBack follow-up](../02.10/TalkBack.md#revised-preview-on-31-december-2026) passed with Google Bangla speech on the same A15 build. The owner heard the Bangla payment labels and ৳৪০ clearly. This closes review 1 and P02. Repeat affected checks if the design or wording changes.
