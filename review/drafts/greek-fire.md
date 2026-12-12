# Let Greek Fire relight after the fire cooldown

Minecraft can use a negative fire timer during cooldown. Checking only for zero left some targets unlit. The server now handles nonpositive timers and still skips fire-immune targets.

The cow starts with a fire timer of −10 ticks. Greek Fire now lights it during that cooldown.

![Minecraft before and after — Let Greek Fire relight after the fire cooldown](../images/gameplay/greek-fire.gif)

[Still frame](../images/gameplay/greek-fire.png) · [Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — A negative cooldown could block relighting. After — Zero and negative timers both allow relighting.](../images/greek-fire.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/e99ebe4b89474418db6bceaa23936dda0d154909) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/greek-fire) · [All proposals](../../PROPOSALS.md)
