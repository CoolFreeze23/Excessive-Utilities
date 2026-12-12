# Keep both halves of a crop together when using the Reversing Hoe

Clicking the top of a pitcher crop could leave the two halves at different ages.

The hoe now finds the lower half, checks permissions for both positions and updates them together. When the plant shrinks to one block, it removes only the matching top and restores any water there.

I used the hoe twice on the top half of the middle pitcher crop. Watch what’s left when it shrinks.

![Minecraft before and after — Keep both halves of a crop together when using the Reversing Hoe](../images/gameplay/reversing-hoe.gif)

[Still frame](../images/gameplay/reversing-hoe.png) · [Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — A pitcher crop could have two different ages. After — The hoe updates both halves together.](../images/reversing-hoe.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/308e0e6affd05d1a0da87a27b919e7b3d7b34f80) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/reversing-hoe) · [All proposals](../../PROPOSALS.md)
