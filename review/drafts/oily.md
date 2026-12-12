# Only boost fire damage on entities with Oily

The fire damage hook could apply the multiplier to a mob with no Oily effect.

It now checks the effect on the target first. Set two otherwise identical mobs on fire with Oily on just one and only that one should take the extra damage.

In each pair, only the cow on the right has Oily. Both take the same base fire hit, and the untreated cow should survive.

![Minecraft before and after — Only boost fire damage on entities with Oily](../images/gameplay/oily.gif)

[Still frame](../images/gameplay/oily.png) · [Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — All mobs could take extra fire damage. After — Only mobs with Oily take extra fire damage.](../images/oily.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/86e6218782bbc50557da20a5f7c53767c890c9f0) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/oily) · [All proposals](../../PROPOSALS.md)
