# Stop using a block’s inventory once the block is gone

A menu could keep talking to an old inventory after the block was replaced. These containers now use Minecraft’s usual distance and block entity checks.

Open a machine, break it and place another at the same spot. The old menu should lose access.

I removed the Mini Chest with the menu open. The new build closes the menu as soon as the chest is gone.

![Minecraft before and after — Stop using a block’s inventory once the block is gone](../images/gameplay/container-range.gif)

[Still frame](../images/gameplay/container-range.png) · [Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — A menu could stay linked to a replaced block. After — The menu checks the current block and distance.](../images/container-range.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/eba5eefc6335d9ec44a1ac9b157d721573625bf6) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/container-range) · [All proposals](../../PROPOSALS.md)
