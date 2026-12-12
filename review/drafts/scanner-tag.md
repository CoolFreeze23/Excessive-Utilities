# Mark the Scanner block as unfinished

The Scanner block was missing the warning shown on the other unfinished items.

It now uses the same tag, so the tooltip can flag it in the inventory. This only applies to the block. The handheld Portable Scanner is a separate item.

Hovering over the Scanner now shows the red warning in the inventory.

![Minecraft before and after — Mark the Scanner block as unfinished](../images/gameplay/scanner-tag.png)

[Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Model or tooltip close-up</summary>

![Before — The Scanner block lacked an unfinished item warning. After — The Scanner now carries the unfinished item tag.](../images/scanner-tag.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/81dd5707e5b6bb8389d937039c2866d3b1310adf) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/scanner-tag) · [All proposals](../../PROPOSALS.md)
