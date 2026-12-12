# Play the heart animation when Love starts

Refreshing Love on an animal could keep restarting the heart effect.

This sends the animation when the animal first enters love mode and extends the timer without shortening an existing one. Baby animals are skipped.

This shows the hearts when Love first kicks in. The timer change is easier to see in the code.

![Minecraft before and after — Play the heart animation when Love starts](../images/gameplay/love.gif)

[Still frame](../images/gameplay/love.png) · [Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — Love could cut a longer timer down to 10 ticks. After — Refreshing Love keeps the longer timer.](../images/love.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/c5332c3a00f812aedbce2ff732b09788b899347a) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/love) · [All proposals](../../PROPOSALS.md)
