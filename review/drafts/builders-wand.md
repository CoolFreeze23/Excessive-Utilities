# Roll back only the Builder's Wand placements that get denied

If a protection mod denies the middle block of a row, the two ends should still place and cost exactly two blocks.

The wand now uses the block item's placement rules and handles each placement event separately. Rolling back a denied block can't add another placement to the outer event. The client also checks for obstructions before reporting success.

I started with six gold blocks and denied the middle placement. The two ends should go down and leave four blocks in the hotbar.

![Minecraft before and after — Roll back only the Builder's Wand placements that get denied](../images/gameplay/builders-wand.gif)

[Still frame](../images/gameplay/builders-wand.png) · [Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>GameTest results</summary>

![Before — Rollback leaked into the outer event. After — The denied block stayed rolled back.](../images/builders-wand.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/6d214e20f81d621435aa141ff5b467cb06792a03) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/builders-wand) · [All proposals](../../PROPOSALS.md)
