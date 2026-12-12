# Check that a lassoed mob fits before letting it out

A release spot could look clear at ground level while the mob's head was inside a block. The lasso now checks the whole mob and keeps it stored if the space is blocked or its UUID is already loaded.

Capture also respects the boss and lasso tags, detaches riders and leads, and explains when a hostile mob has too much health.

I tried releasing the cow under the plank, then on open ground. The lasso now holds on to it until there’s enough room.

![Minecraft before and after — Check that a lassoed mob fits before letting it out](../images/gameplay/lasso.gif)

[Still frame](../images/gameplay/lasso.png) · [Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — A mob could get stuck in a low ceiling. After — The lasso checks that the whole mob fits.](../images/lasso.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/19a1d9aa172faf87d844a15ce8b13a105488ccdf) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/lasso) · [All proposals](../../PROPOSALS.md)
