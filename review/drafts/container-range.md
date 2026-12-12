# Stop using a block’s inventory once the block is gone

A menu could keep talking to an old inventory after the block was replaced. These containers now use Minecraft’s usual distance and block entity checks.

Open a machine, break it and place another at the same spot. The old menu should lose access.

![Before — A menu could stay linked to a replaced block. After — The menu checks the current block and distance.](../images/container-range.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/eba5eefc6335d9ec44a1ac9b157d721573625bf6) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/container-range) · [All proposals](../../PROPOSALS.md)
