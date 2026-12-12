# Running the checks

I built each branch with Java 21 and `gradlew.bat build --no-daemon`, with the Gradle build cache enabled. The release build and gameplay suite used all the changes together. The combined clean build passed, along with 86 NeoForge GameTests and 74 JUnit tests. The builds still have warnings, including deprecated APIs.

To reproduce the combined run, use a clean, disposable checkout at `157438031a58d9bdbd830011f42d591e39b75bf0`. Download the two patch files from this folder and save them outside the checkout. The first is a test fixture that reconciles overlapping edits across the proposals. The second adds the test harness. Neither patch file is part of a feature PR.

```sh
git apply --index ../combined-for-tests.patch
./gradlew clean build --no-daemon --no-build-cache
git apply --index ../test-overlay.patch
./gradlew test runGameTestServer --no-daemon --no-build-cache --continue -PeuGameTestMode=all "-PeuGameTestReport=$PWD/server-tests.xml"
```

On Windows, use `.\gradlew.bat` for the Gradle commands. The test harness is only for this checkout. Build the regular mod before adding the harness.

[Back to the proposals](../PROPOSALS.md)
