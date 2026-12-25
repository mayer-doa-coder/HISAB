# 02.10 · Interactive shop verification

21 December 2026 · Windows · main `f1eab6d` plus uncommitted work · JDK 21 · preview only. See the [scenarios](../../Preview_Scenarios.md), [checkout tests](../../../android/app/src/androidTest/java/io/github/mayerdoacoder/hisab/SampleCheckoutTest.kt) and [compact layout test](../../../android/app/src/androidTest/java/io/github/mayerdoacoder/hisab/CompactReviewTest.kt).

## Observations

| Case | Expected behavior and observed result | Status |
|---|---|---|
| PV03 | Cold starts offline kept English, then Bangla. Switching during entry preserved the packet, digits, amounts and Rahim North. Switching again on [review](a15-review-en.png) preserved the same sale. | Passed |
| PV06 | All five tabs opened. Home showed sales, baki, low stock and the four actions. New Sale returned to Home or Sales. Opening each unavailable action explained the limitation and Back preserved the shop. | Passed |
| PV07 | Zero and fractional packets, malformed and negative cash, either one-poisha mismatch and missing customer blocked review. Both ৬০ and 60 left ৳40. The form requests number and decimal keyboards. | Passed |
| PV08 | Both Rahims were selectable. Back from the picker, cancel at review and simulated failure left sales and both debts at zero, six packets and no pending item. Failure offered review again and showed no receipt. | Passed |
| PV09 | Two immediate callbacks on the same Confirm control produced [one receipt](a15-receipt-bn.png). [Home](a15-home-sold-bn.png) showed ৳100, ৳40 and one low-stock product. Cash was ৳60, North owed ৳40, South owed ৳0 and Stock showed five packets at the minimum. | Passed |
| PV10 | Home, [Reports and the scripted Ask reply](api26-insights-bn.png) agreed at ৳0 before and ৳100 after. The sample sync error and retry kept the same sale waiting. | Passed |
| PV11 | [Bangla review](large-review-bn.png), [Bangla confirmation](large-confirm-bn.png) and [English confirmation](large-confirm-en.png) remained readable at 200%. At 320 × 480 dp the longer product wrapped without text overflow and the confirmation button was reachable by scrolling. Quick actions and confirmation met the 48 dp height check. Android accessibility focus reached Confirm. Setup loading, empty, disabled, failed save, success, offline, waiting and retry states were exercised. | [23 December follow-up](TalkBack.md) passed with Google Bangla speech. The original voice skipped Bangla names. |
| PV12 | Two resets after confirmation each restored six packets and zero sales, cash, baki, low stock and pending work. Reports and Ask agreed. Reopening checkout showed a fresh picker, with no cart or customer. Language stayed selected. | Passed |

The shared theme and dimensions are unchanged. Relative luminance calculations gave 11.14∶1 for white on the primary button, 12.37∶1 for secondary button text, 9.41∶1 for the notice and 8.95∶1 on the ledger cover. These are selected color pairs. No full accessibility certification is implied.

## Reproduction

Run the [clean build commands](../../../scripts/README.md#android) with Gradle `--offline`, then the [device commands](../../../android/README.md#verify-the-interactive-preview). Install both APKs with `adb -s $serial install --user 0 -r` and the corresponding path. The optional captures use only the preview Compose root. All data is fictional.

- The clean build passed ktlint, 15 JVM tests and all three Android lint variants with zero errors and five existing warnings each. All 88 text entries matched across default, Bangla and English. Three translation regression tests, Git exclusions and all three APK identity and isolation checks passed. No signed release or hosted CI run.
- The preview APK SHA-256 was `9cccb9e5abab9c99112259a3b2e8e11beeb09fd583895b7f02e087a6cebbcc3e`. Both devices matched this file and the final test APK prefix `8339d845`. Only the preview and its instrumentation package were installed.
- Galaxy A15 SM-A155M, Android 16 API 36, 1080 × 2340 at 450 dpi, 100% text. All 13 tests passed starting in Bangla. After test-only scroll and capture changes, the sale, language and reset case passed again. The preview remained in Bangla.
- Disposable read-only `hisab_api26`, Android 8.0 Google APIs x86_64, 720 × 1280 at 320 dpi, animations off, airplane mode and no default network. All 13 tests passed at normal size and in separate English and Bangla runs at 200% text. Both enlarged runs included the focus check. The emulator has no TalkBack package. Only on this emulator, set `adb -s $serial shell settings put system font_scale 2.0` for enlarged-text runs and use the focus flag. The test requests touch exploration for its own automation service and restores its settings.
- The initial direct accessibility text lookup timed out on both devices. The revised emulator check follows the label to its clickable node and requests accessibility focus. The first enlarged English run assumed a scrolled dashboard count was still on screen. Scrolling to that figure fixed the assertion. The APK was unchanged.

These results cover one fictional day, whole packets and cash with optional baki. Setup, saves, sync errors, retry, the daily report and one Ask reply are simulations. No authorization, financial durability, real sync, query accuracy, full owner acceptance or research outcome was tested.
