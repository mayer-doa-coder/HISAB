# Continuous integration

The [Android checks workflow](android.yml) runs on pull requests and pushes to `main` that change Android sources, the shared low-stock fixture, Android check scripts, formatting rules or the workflow itself. It can also be started from **Actions → Android checks → Run workflow**. The workflow must be in GitHub for hosted runs. Local verification is described in [Android checks](../../scripts/README.md#android).

The standard Ubuntu runner uses JDK 21, Android SDK 36, Build-Tools 36.0.0 and Python 3. Each run cleans generated output, checks both translations, runs ktlint, Android lint and JUnit tests, builds debug, preview, unsigned release and preview test APKs and verifies all three identities and preview isolation. The PV04 regression tests remove keys only in disposable copies. A failing step stops the job.

Select **Run the Compose suite on an Android 8.0 emulator** for an on-demand device run. This uses the same isolated preview as [local device checks](../../android/README.md#test-navigation-on-android-80). Routine runs compile the instrumentation suite. Physical device checks and owner reviews remain separate.

The job uses read-only repository access, synthetic fixtures and no signing secrets, deployments or artifact uploads. Keep the project at $0. Server automation stays deferred with 02.04 and the remaining part of 02.08.
