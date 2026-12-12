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

## Reading the comparisons

The model and tooltip pictures are from the Minecraft client. I rendered the same view in an isolated copy of the upstream build and the combined build. The tooltip check loads each build’s generated item tag in the client.

The GameTest comparisons show a failing check on an earlier test build and the passing result on the combined build. The test name is at the bottom of each image. A passing result covers the scenario shown.

The source views use actual lines from each branch and its parent. The numbers at the left are the original line numbers. Long lines wrap to fit.
