# Draw the actual range of Magnum Torches and Chandeliers

The old box made the corners look protected even though the spawn check uses distance from the center.

Both overlays now draw three circles around the block to show the radius. The Chandelier also has a narrower selection shape. The protection radius itself stays the same.

Both worlds use a two-block radius. The circles show where protection ends.

![Minecraft before and after — Draw the actual range of Magnum Torches and Chandeliers](../images/gameplay/protection-overlay.png)

[Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — The box made unprotected corners look safe. After — Three circles show the actual protection radius.](../images/protection-overlay.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/690729cadbebcb59c16d1e0a160844866c7c2763) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/protection-overlay) · [All proposals](../../PROPOSALS.md)
