# Running the checks

## Follow-up checks

The original combined run below is a snapshot of the first proposals. I checked the two revised PRs separately on the 1.14.0 source at 36f9f757f38e47701603c888693a0e96ed0489e8.

* [PR #140](https://github.com/Berry-Club/Excessive-Utilities/pull/140) uses the inventory lookup event. The test covers an empty inventory, ordinary and special stacks, and an unrelated vanilla item.
* [PR #245](https://github.com/Berry-Club/Excessive-Utilities/pull/245) uses named NBT keys. The test checks a partial block and fractional FE, a save with neither field, and invalid values.

Both tests failed on the upstream build. Both passed with the revisions together. The Creative Chest test passed on both builds. I corrected that test to change only an extracted stack and leave the read-only view alone.

To repeat the checks, download [feedback-tests.patch](feedback-tests.patch) outside a fresh checkout at 36f9f757f38e47701603c888693a0e96ed0489e8. Run these commands from that checkout. The first run should report the two failures above.

~~~sh
git apply --index ../feedback-tests.patch
./gradlew runGameTestServer -PeuGameTestMode=all
git fetch https://github.com/CoolFreeze23/Excessive-Utilities.git ce39a238d8ce8c41d7295001d21fe8af88f8f00f 8fb3f142b2466155f9cef0e250152f091211c07f
git diff 157438031a58d9bdbd830011f42d591e39b75bf0 ce39a238d8ce8c41d7295001d21fe8af88f8f00f | git apply --index
git diff 157438031a58d9bdbd830011f42d591e39b75bf0 8fb3f142b2466155f9cef0e250152f091211c07f | git apply --index
./gradlew runGameTestServer -PeuGameTestMode=all
~~~

## Original combined run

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

## In-game captures

I ran Minecraft 1.21.1 with NeoForge twice, first at the upstream commit above and then with the combined changes. These are frames from local clients connected to their own integrated servers. Each run used a new flat world with the same seed. The shots compare the two builds together. They don’t isolate a single branch.

I scripted the setups and actions so both sides started with the same blocks, items and camera position. Some checks call the mod’s methods directly, like applying an effect or running a spread tick with a chosen random seed. For menus I used the in-game screens. The Crusher and Enchanter examples save and reload each machine’s own data. The Magnum Torch radius is set to two on both sides.

I paired nearby game ticks, cropped some views to make the text readable and added the Before and After labels. The GIFs hold the last frame briefly. Particle positions and the exact frame a client updates can vary. These clips show the visible part of each change. They aren’t performance measurements.

[Browse the screenshots and GIFs](images/gameplay/README.md)
