# Android compatibility and test phones

Task 01.03 · 20 December 2026 · RQ2 · D-K1 · F06, F08, F14

[Roadmap](../HISAB_Build_Roadmap.md#p01--scope-and-research-preparation) · [Specification](../HISAB_Complete_Project_Research.md) §§4, 16.2, 18.1 and 21

The minimum is **Android 8.0 (API 26)**. The [app module](../android/app/build.gradle.kts) sets `minSdk = 26` and uses the §4 baseline of 36 for compile and target SDKs. Keep these settings when connecting the module in 02.01. Recheck platform requirements before release.

## Which devices to use

| Purpose | Candidate | Availability and next check |
|---|---|---|
| P02 first phone walkthrough | Samsung Galaxy A15 | Connected on 21 December 2026. SM-A155M, MT6789 chipset, 5.5 GiB RAM visible to Android, 4 GB memory extension, 106 GB data partition with 12 GB free, Android 16 (API 36), One UI 8.5, August 2026 patch. The 02.05 navigation checks passed. Use it for review 1 with the fictional shop. |
| P02 preview fallback | Local `hisab_test` emulator (Pixel 6 profile) | Two boot attempts timed out. Use the A15 or a verified emulator for the fictional shop UI. |
| Android 8.0 compatibility | Separate API 26 emulator or Android 8.0 phone | The `hisab_api26` emulator reports SDK 26 and ran the 02.05 setup and navigation checks on 20 December 2026. See [the handoff](PROGRESS.md). The full release run below remains for 15.03. |
| Low-end, first choice | Tecno Spark Go 2, 3 GB RAM / 64 GB storage | Access unconfirmed. |
| Low-end, second choice | Infinix Smart 10, 3 GB / 64 GB | Access unconfirmed. Use if the Tecno is unavailable. |
| Low-end, third choice | Redmi A5, 3 GB / 64 GB | Access unconfirmed. Use if both earlier models are unavailable. |
| Mid-range | Assess the available A15 using the specifications above | Classification pending. If unsuitable, identify a different borrowed phone and record the gap until then. |
| Modern | Separate physical phone | No model reported. Seek a free loan before 15.03. |

The A15 is the only phone reported so far. It does not replace the approved low-end models. Use owned or freely borrowed phones. Record the exact variant, physical RAM excluding memory extension, and why any earlier choice was unavailable. No substitution has been made. If a role is missing, report the gap. Keep any extra phone's results under its own name.

## Android 8.0 compatibility run

During P02 check the offline setup screen on API 26. The interactive preview uses fictional data. For **15.03** run the following with the release build and an isolated test shop. Keep the compatibility record separate from timings.

1. Record the image or device, API level, build revision, APK hash, date and fixture. Verify the release APK declares minimum SDK 26. Install and launch on API 26.
2. Check Bangla on first launch. Switch to English and back. Enroll online with authorized test access.
3. Start with one in-stock product priced at ৳100 and a test customer. Record starting stock and balances. Disconnect. Sell one unit with ৳60 cash and ৳40 baki. Confirm once. Record the sale ID and pending status.
4. Restart the app offline. Check the same sale is pending, stock fell by one, cash rose by ৳60 and the customer's baki rose by ৳40.
5. Reconnect, let sync finish and repeat sync. Verify one sale with the same ID and one set of ledger and stock effects locally and on the server. Check that the pending entry clears. Record each observed result, failure or blocked step. Any lost sale or duplicate effect fails the run.

## Physical benchmarks

Profile the selected low-end phone in **14.03**. Compare all three phones in **15.03** with the same release build, fixture versions, seeds and tasks. Follow §16.2 and D-K2–3 for small, medium, large and extreme shops. Compare low-end P95 against the limits for each of the first three sizes. Report extreme capacity separately.

Record model, variant, chipset, physical RAM, memory extension, total and free storage, Android version, OS build, patch level, low-RAM flag, app version, dataset counts, connectivity, charging, temperature, background load and tools. Exclude device identifiers and personal data.

For each timing scenario exclude five warmups and measure 30 trials. Preserve raw timings, failures and timeouts. Report median, nearest-rank P95 and interquartile range per phone and workload, separating online and offline runs. Mark incomplete series and untested phones explicitly. Never substitute emulator timings.

## Evidence from 01.03

Windows · main at `f1eab6d` plus working tree · 20 December 2026

- **Inventory.** `adb devices -l` listed zero connected devices at intake. `android emulator list` listed only `hisab_test`. `android sdk list` showed an installed API 36.1 image. `android sdk list --all 'system-images/android-26/*'` confirmed the separate image is available.
- **Preview emulator timed out.** The AVD configuration points to API 36.1 but `avdmanager list avd` reported API 0. With WHPX available, ran `emulator -avd hisab_test -port 5582 -read-only -no-snapshot -no-window -no-audio -no-boot-anim -no-metrics` for 115 seconds. Retried for 240 seconds with `-gpu swiftshader_indirect -feature -Vulkan` and tried `adb -s emulator-5582 reconnect`. ADB remained offline. Neither attempt confirmed boot or the runtime API level. Stopped both instances. In P02 verify a working target via `sys.boot_completed` and `ro.build.version.sdk` before installing.
- **Configuration passed in isolation.** Copied the app script unchanged into a temporary Gradle project with an empty application manifest, Google and Maven Central repositories, Gradle 9.4.1, Android Gradle Plugin 9.2.1 and JDK 21.0.10. The first offline attempt lacked cached Kotlin artifacts. After enabling dependency resolution in the temporary project, `gradle --offline --rerun-tasks :app:processReleaseMainManifest` passed. The merged manifest declared minimum 26 and target 36 as expected. These tool versions describe this check only.
- **Unrun.** The project has no runnable HISAB APK yet. Release artifact verification, API 26 behavior and physical benchmarks are pending. Preserve the app script when adding the P02 build files.
