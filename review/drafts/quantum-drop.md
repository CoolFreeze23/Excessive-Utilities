# Drop the Quantum Quarry’s contents when it breaks

Breaking the quarry could take its installed items and buffered drops with it.

It now drops the contents when the block is removed. A state change on the same block leaves the inventory alone.

I broke a Quantum Quarry with eight stacks in its buffer. The stored items now land on the floor.

![Minecraft before and after — Drop the Quantum Quarry’s contents when it breaks](../images/gameplay/quantum-drop.gif)

[Still frame](../images/gameplay/quantum-drop.png) · [Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — Breaking the quarry could erase its inventory. After — The quarry drops its contents when removed.](../images/quantum-drop.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/e04e798a96cf83af0d55740c580e6ea0c3bd0e2c) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/quantum-drop) · [All proposals](../../PROPOSALS.md)
