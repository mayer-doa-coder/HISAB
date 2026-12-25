# Build the HISAB app

Open this directory in Android Studio or use the wrapper from the repository root. The app opens on shop setup in Bangla, including on English phones. Tap **English** or **বাংলা** on setup, or use **More → Settings** inside the shop. The choice persists across restarts and applies only to HISAB. Debug and release stop at setup until enrollment exists. Only HISAB Preview opens the resettable fictional shop.

The [shared text component](app/src/main/java/io/github/mayerdoacoder/hisab/ui/theme/HisabText.kt) uses bundled Noto Sans Bengali for Bangla and ৳, and Merriweather for Latin words and Western digits. See [font licenses](../docs/Identity_and_Licenses.md#fonts-and-dependencies). Open `TypographySample` in [Compose Previews](app/src/preview/java/io/github/mayerdoacoder/hisab/ui/Previews.kt) to inspect the PV02 examples without entering a shop.

The [app](app/build.gradle.kts) hosts Compose and depends on the [plain Kotlin domain](domain/build.gradle.kts). Both target JVM 17 bytecode using JDK 21. The [isolated tests](../scripts/README.md#isolated-domain-tests) exercise the business rules separately from the launcher.

## Tools

Use JDK 21, Android SDK Platform 36, Build-Tools 36.0.0 and Platform-Tools. Set `JAVA_HOME` to the JDK and `ANDROID_HOME` to the SDK. The first build needs internet access for Gradle and dependencies. No server, service credentials or global Gradle installation are required.

| Tool | Version in use |
|---|---|
| Android Studio bundled JDK | 21.0.10 |
| Gradle wrapper | 9.4.1 |
| Android Gradle Plugin | 9.2.1 with built-in Kotlin 2.2.10 |
| Compose compiler and Kotlin serialization plugins | 2.2.10 |
| Activity Compose and Material 3 | 1.12.0 and 1.4.0 |
| AppCompat | 1.7.1 |
| Navigation 3 | 1.0.1, which brings Compose UI 1.9.5 |
| Android SDK | Platform 36 revision 2, minimum 26, target 36 |
| SDK tools | Build-Tools 36.0.0, Platform-Tools 36.0.2 |
| Local verification | Windows, Git 2.52.0.windows.1, Python 3.14.2, Android CLI 1.1.17205650 |

The wrapper distribution checksum is pinned in [gradle-wrapper.properties](gradle/wrapper/gradle-wrapper.properties). Compare the distribution and wrapper JAR with [Gradle's published checksums](https://gradle.org/release-checksums/).

## Build and check

For a clean verification run, see [Android checks](../scripts/README.md#android). The Gradle `check` task requires Python 3 for translation checks. The commands below build the three app variants and verify their identities.

PowerShell with standard Android Studio paths, starting in the repository root. Adjust the two paths if installed elsewhere. These assignments apply to this terminal session.

```powershell
$env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"
$env:ANDROID_HOME = "$env:LOCALAPPDATA\Android\Sdk"
.\android\gradlew.bat -p android :app:assembleDebug :app:assemblePreview :app:assembleRelease
python scripts/check_android_identity.py
```

On macOS or Linux with the same SDK packages and environment variables, use the shell wrapper.

```sh
sh android/gradlew -p android :app:assembleDebug :app:assemblePreview :app:assembleRelease
python3 scripts/check_android_identity.py
```

| Build | Application ID | Output relative to the repository root |
|---|---|---|
| Debug | `io.github.mayerdoacoder.hisab.debug` | `android/app/build/outputs/apk/debug/app-debug.apk` |
| Preview | `io.github.mayerdoacoder.hisab.preview` | `android/app/build/outputs/apk/preview/app-preview.apk` |
| Unsigned release | `io.github.mayerdoacoder.hisab` | `android/app/build/outputs/apk/release/app-release-unsigned.apk` |

The [identity check](../scripts/README.md#apk-identity) expects হিসাব or HISAB for debug and release and হিসাব প্রিভিউ or HISAB Preview for preview. Preview uses the local debug signing key. Keep the unsigned release artifact local. Release signing and distribution belong to P16.

## Run the preview

With one authorized Android 8.0 or newer phone or a running emulator, install the preview APK and open **HISAB Preview**. From PowerShell at the repository root, use the following commands.

```powershell
& "$env:ANDROID_HOME\platform-tools\adb.exe" devices
& "$env:ANDROID_HOME\platform-tools\adb.exe" install -r android/app/build/outputs/apk/preview/app-preview.apk
```

For English instructions, tap **English** on the red cover. Tap **Start sample setup**. The first attempt is always interrupted. Tap **Try again** to open the sample shop. **More → Leave shop** returns to setup. No account, OTP or server is required. The sample-data notice stays visible on setup and in the shop. The preview keeps a single fictional day while the shop is open.

### Try the sample sale

1. In **Home** or **Sales**, tap **New Sale** and select **চা Premium 100g**. Keep one packet. Enter **60** or **৬০** as cash. The screen shows ৳40 left to pay. Increase the cash payment or record that amount as baki.
2. Tap **Set ৳40 as baki** and choose **Rahim · North**. Review the sale. Try **Cancel sale** or **Try a failed save** to see that neither changes any balance. The language switch also works during checkout.
3. Confirm once. Home and Sales show ৳100. Baki shows ৳40 for North and ৳0 for South. Stock shows five packets and a low-stock warning. In **More**, tap **Reports** and **Ask Hisab** to compare today’s totals.
4. In **Sales**, try **Show a sync error**, then retry. The example returns to waiting for connection. This never sends data.

The preview accepts whole packets within the six-packet example, cash and optional baki. Other payment methods, stock shortages, separate ledger entries, custom questions, other dates and PDF export are outside this walkthrough. There is no real financial save or sync.

### Reset the fictional shop

Before selling, open **Stock** and tap **Show low-stock example**. The count changes from six packets to five, and Home shows one low-stock product. This separate example changes the displayed count. A sale still starts from six. The example controls disappear after a sale. Open **More** and tap **Reset sample shop**. Home should show zero sales, baki and low-stock products. Stock returns to six packets and both customers have zero balances. Reset again to check the same result. The language stays selected. Each application ID has its own language setting.

### Verify PV05 isolation

Run the [clean checks](../scripts/README.md#android), then the [preview instrumentation suite](#verify-pv02-on-a-selected-device). The suite checks the package, sample notices, two reset cycles and absence of app databases. For optional synthetic screenshots, pass `-e capturePV05 true` to the instrumentation command. The preview cache holds `stock-bn.png`, `baki-bn.png`, `reset-bn.png` and `home-en.png` when starting in Bangla. The language suffixes reverse when starting in English.

Review [preview sources](app/src/preview) and the [standard setup gate](app/src/standard/kotlin/io/github/mayerdoacoder/hisab/ui/setup/RememberSetupState.kt) when adding endpoints, permissions or storage. Package checks cover known markers. Recheck isolation against the signed release in 16.01.

## Test navigation on Android 8.0

The `hisab_api26` emulator on the development PC uses `system-images;android-26;google_apis;x86_64`, 720×1280 at 320 dpi and 2 GB RAM. If `sdkmanager` stalls on that image, download `x86_64-26_r16.zip` from Google's repository and check its published SHA-1. Start the emulator in its own window, then run the tests with one device connected.

```powershell
& "$env:ANDROID_HOME\emulator\emulator.exe" -avd hisab_api26 -no-snapshot
.\android\gradlew.bat -p android :app:connectedPreviewAndroidTest
```

For an offline check, turn on airplane mode and confirm that `adb shell dumpsys connectivity` reports `Active default network: none`. Changing the airplane setting alone leaves Wi-Fi on.

Open [Previews.kt](app/src/preview/java/io/github/mayerdoacoder/hisab/ui/Previews.kt) in Android Studio to see setup and Home on a small phone in both languages and at 200% text.

## Verify PV03 language persistence

The [shared action](app/src/main/java/io/github/mayerdoacoder/hisab/ui/components/LanguageAction.kt) changes only the AndroidX app locale. AppCompat restores it on Android 8–12 via [automatic storage](app/src/main/AndroidManifest.xml). Android 13 and newer also expose the two [supported languages](app/src/main/res/xml/locales_config.xml) in system app settings. With no selection, [MainActivity](app/src/main/java/io/github/mayerdoacoder/hisab/MainActivity.kt) defaults to Bangla.

Use the preview APK on a disposable offline emulator. Set `$serial` to its ID from `adb devices`. Choose English during setup. Once the screen changes, run these commands. Check that setup reopens in English. Enter the sample shop, open **More → Settings**, switch to Bangla and confirm the More tab stays selected. Repeat the commands and check for Bangla.

```powershell
$id = "io.github.mayerdoacoder.hisab.preview"
adb -s $serial shell dumpsys connectivity | Select-String "Active default network"
adb -s $serial shell am force-stop $id
adb -s $serial shell am start -W -a android.intent.action.MAIN -c android.intent.category.LAUNCHER -f 0x10200000 -n "$id/io.github.mayerdoacoder.hisab.MainActivity"
```

Force-stop ends the temporary preview session. Only the language is stored. The [navigation suite](app/src/androidTest/java/io/github/mayerdoacoder/hisab/SetupNavigationTest.kt) also checks that switching preserves the interrupted retry, shop, selected tab and zero totals. The [checkout suite](app/src/androidTest/java/io/github/mayerdoacoder/hisab/SampleCheckoutTest.kt) repeats PV03 with a selected item, customer and payment amounts, then checks PV06–PV12.

### Verify the interactive preview

Use the same preview and test APKs as the [device test instructions](#verify-pv02-on-a-selected-device). With the chosen device unlocked, run the full suite or select checkout. The optional capture flag writes only the fictional Compose UI into the preview cache. Use the optional focus flag on the disposable emulator only. It temporarily requests touch exploration for the instrumentation service and checks accessibility focus on the confirmation button.

```powershell
$runner = "io.github.mayerdoacoder.hisab.preview.test/androidx.test.runner.AndroidJUnitRunner"
adb -s $serial shell am instrument --user 0 -w -e capturePV10 true $runner
adb -s $serial shell am instrument --user 0 -w -e class io.github.mayerdoacoder.hisab.SampleCheckoutTest $runner
# Disposable emulator only
adb -s $serial shell am instrument --user 0 -w -e capturePV10 true -e focusPV11 true $runner
```

On a disposable emulator repeat checkout in both languages with 200% text. The compact test also constrains a long product name to 320 × 480 dp. Check spoken feedback and one-handed reach separately. See the [verification record](../docs/evidence/02.10/README.md).

## Verify PV02 on a selected device

Use a disposable English-language emulator without HISAB installed to check the first launch. Install the preview APK, open it and check for **হিসাব** with the **English** button. Switch languages and follow setup through the retry. The shop heading should be **Sample Store** in English and **নমুনা স্টোর** in Bangla. Use a separate device for an update check without clearing its data.

The commands below run the navigation and [typography tests](app/src/androidTest/java/io/github/mayerdoacoder/hisab/TypographyTest.kt). Set `$serial` to the chosen device from `adb devices`. The optional `capturePV02` argument saves only the synthetic text sample in the preview app cache. Check the PNG for legible letters, intact `100g`, ৳১০০ and ৳100.

```powershell
.\android\gradlew.bat -p android :app:assemblePreview :app:assemblePreviewAndroidTest
adb -s $serial install -r android/app/build/outputs/apk/preview/app-preview.apk
adb -s $serial install -r android/app/build/outputs/apk/androidTest/preview/app-preview-androidTest.apk
adb -s $serial shell am instrument -w -e capturePV02 true io.github.mayerdoacoder.hisab.preview.test/androidx.test.runner.AndroidJUnitRunner
python -c "import subprocess,sys; from pathlib import Path; Path(sys.argv[2]).write_bytes(subprocess.check_output(['adb','-s',sys.argv[1],'exec-out','run-as','io.github.mayerdoacoder.hisab.preview','cat','cache/pv02.png']))" $serial "$env:TEMP\hisab-pv02.png"
```
