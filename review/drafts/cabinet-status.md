# Show Filing Cabinet contents above the hotbar

Right-clicking a cabinet printed a bare number in chat. Checking a few in a row made it hard to tell which count belonged to which item.

The action bar now shows the item, count and capacity together. Empty cabinets show how much they'll hold.

I clicked a cabinet with 192 iron ingots. The count moves out of chat and appears above the hotbar with the item name and capacity.

![Minecraft before and after — Show Filing Cabinet contents above the hotbar](../images/gameplay/cabinet-status.png)

[Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — Chat showed a number without the item name. After — The hotbar shows the item, count and capacity.](../images/cabinet-status.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/50462f0337f28b9e0199be1321305919b7c7e8fb) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/cabinet-status) · [All proposals](../../PROPOSALS.md)
