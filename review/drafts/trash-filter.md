# Check the Trash Can’s filter before taking a stack from the menu

The disposal slot could take an item that the installed filter rejected.

It now checks the same filter before accepting the stack. An empty filter slot still lets ordinary items through, and a filter item won’t go into the disposal slot.

The filter allows cobblestone. The eight diamonds now stay in your inventory.

![Minecraft before and after — Check the Trash Can’s filter before taking a stack from the menu](../images/gameplay/trash-filter.gif)

[Still frame](../images/gameplay/trash-filter.png) · [Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — Items could bypass the filter in the disposal slot. After — The slot checks the filter before taking an item.](../images/trash-filter.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/84214a727deaff04b1866d2bc3615d84b252168e) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/trash-filter) · [All proposals](../../PROPOSALS.md)
