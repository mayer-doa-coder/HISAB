# Local checks

Use the repository root. Run the checks relevant to the change. The examples below use PowerShell with the [Android environment](../android/README.md) set for JDK 21. On Linux or macOS use `sh android/gradlew`, `npm` and `python3`.

## Files and privacy

```powershell
python scripts/check_git_exclusions.py
```

This exercises Git ignore rules with fictional path names and checks for already tracked files matching project exclusions. It never prints the names of tracked matches. Keep credentials, signing keys, real sales, consent records, identity links, restricted sources and sealed questions outside the repository. Ignore rules only match paths. They cannot detect sensitive content in other files or prevent a forced add. Review changes before staging.

## Android

Use Python 3 on the path as `python` on Windows or `python3` on Linux and macOS. Run the [Android workflow](../.github/workflows/README.md) locally from the repository root with these commands. Stop at any failure.

```powershell
.\android\gradlew.bat -p android --max-workers=2 clean check :app:lintDebug :app:lintPreview :app:lintRelease :app:assembleDebug :app:assemblePreview :app:assembleRelease :app:assemblePreviewAndroidTest
python scripts/check_android_identity.py
python scripts/test_android_translations.py -v
```

After the first successful dependency download, use `--offline` for a cached Gradle run. The preview test APK is compiled here. Run [Compose tests](../android/README.md#test-navigation-on-android-80) separately on a chosen device or select the optional emulator run in Actions. JUnit results are in `android/domain/build/reports/tests/test/index.html`.

For smaller changes, choose a focused check.

```powershell
.\android\gradlew.bat -p android ktlintCheck
.\android\gradlew.bat -p android checkTranslations
.\android\gradlew.bat -p android check :app:lintDebug :app:lintPreview :app:lintRelease
```

`ktlintCheck` checks Kotlin and Gradle Kotlin scripts. Use `ktlintFormat` to apply repairs and review the diff. The last command includes ktlint, translations, domain tests, app checks and all three lint variants. Inspect `android/app/build/reports/lint-results-debug.html`, `lint-results-preview.html` and `lint-results-release.html`. Lint errors fail the build. Warnings remain visible.

### PV04 translation checks

`python scripts/check_android_translations.py` runs the same [translation check](check_android_translations.py) without Gradle or an SDK. It compares text resource names across `values`, `values-bn` and `values-en` separately for each app source set. Add each string, plural or string-array to all three. A default or regional fallback cannot satisfy a missing language. Empty entries and duplicate keys also fail. Translation quality still needs human review.

`python scripts/test_android_translations.py -v` runs [PV04](../docs/Preview_Scenarios.md) on temporary copies. It requires separate failures naming `values-bn` and `values-en` and `string/app_name`, then a pass after each restoration. It also checks blank text and a key added only in another source set. The expected failures are part of the test. The suite must finish with `OK`.

## Isolated domain tests

Run these from the repository root with JDK 21 and Node 24. After Gradle has downloaded its tools, add `--offline` to run the Kotlin tests from the local cache.

```powershell
.\android\gradlew.bat -p android :domain:test
npm.cmd --prefix server test
```

Both suites read [the same synthetic examples](../research/fixtures/low-stock.csv). Check the Kotlin report at `android/domain/build/reports/tests/test/index.html` and the Node test summary in the terminal. No phone, running service or database is needed. See [application boundaries](../docs/Architecture.md) for the scope of these tests.

## Server

```powershell
npm.cmd --prefix server ci --ignore-scripts
npm.cmd --prefix server run check
```

Use the [server guide](../server/README.md) for formatting and lint commands. Repeat the locked install when the manifest or lock changes.

## Dependency changes

Ordinary checks consume the existing locks. When intentionally changing versions, review both the direct and transitive changes. Update the Android locks by resolving the affected classpaths and tools.

```powershell
.\android\gradlew.bat -p android --write-locks ktlintCheck :app:assembleDebug :app:assemblePreview :app:assembleRelease :app:assemblePreviewAndroidTest :app:lintDebug :app:lintPreview :app:lintRelease
.\android\gradlew.bat -p android --write-locks :domain:test :domain:dependencies --configuration runtimeClasspath
```

Check [ktlint's lock](../android/gradle.lockfile), the [app lock](../android/app/gradle.lockfile) and [domain lock](../android/domain/gradle.lockfile) into Git with the corresponding build files. Strict locking covers ktlint, app and domain compile and runtime classpaths, domain test classpaths and the JaCoCo agent. Include new variants in lock generation when introduced. Gradle and build plugins have separate explicit versions. For an intentional server change, regenerate [the npm lock](../server/package-lock.json) with `npm --prefix server install --package-lock-only --ignore-scripts`. Repeat the normal checks without updating locks.

## APK identity

After [assembling all three Android APKs](../android/README.md), run the following from the repository root with Python 3 and `ANDROID_HOME` set.

```sh
python scripts/check_android_identity.py
```

The script uses Android SDK Build-Tools 36.0.0 to read each APK. It checks the debug, preview and release package IDs, launch activity, default and localized labels, minimum SDK and target SDK. It checks that the fictional shop package, fixture names and sample resources occur only in preview. The preview must request no permissions beyond the package-specific AndroidX receiver permission. Expect a PASS line for each app APK. Device rendering, package availability and signing require separate checks.
