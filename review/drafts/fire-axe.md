# Follow diagonal branches when felling a tree with the Fire Axe

A branch touching the trunk at a corner could stay floating after the rest of the tree came down.

The axe now follows diagonal connections and uses the player's normal break checks for the extra logs. It skips the original log and uses Opinium for its attack attributes to match the axe tier.

Breaking the bottom log now takes the two diagonal branches with it.

![Minecraft before and after — Follow diagonal branches when felling a tree with the Fire Axe](../images/gameplay/fire-axe.gif)

[Still frame](../images/gameplay/fire-axe.png) · [Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — Logs touching at a corner could stay in the air. After — The search follows diagonal branches.](../images/fire-axe.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/269692965cf64b72d32f697a022671df3f1fa52b) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/fire-axe) · [All proposals](../../PROPOSALS.md)
