# Reject bottles with no potion in the Potion Generator

The input slot could take an item that looked like a potion but had no base potion to burn. It now checks the item type and potion contents up front, so an unusable bottle won’t sit in the slot.

I tried putting four plain glass bottles in the fuel slot. They now stay in my inventory.

![Minecraft before and after — Reject bottles with no potion in the Potion Generator](../images/gameplay/potion-fuel.gif)

[Still frame](../images/gameplay/potion-fuel.png) · [Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — A bottle with no base potion could sit in the slot. After — The slot only accepts bottles with a base potion.](../images/potion-fuel.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/221235041bd07d8d89e33b7e4135f3402b3e6cd5) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/potion-fuel) · [All proposals](../../PROPOSALS.md)
