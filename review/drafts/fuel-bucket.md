# Return the bucket when a furnace generator burns lava

The generator consumed the whole lava bucket.

It now leaves an empty bucket in the input slot and allows automation to take that bucket out. A hopper still can’t pull the unburned fuel out of the same slot.

Watch the input slot just as the lava starts burning.

![Minecraft before and after — Return the bucket when a furnace generator burns lava](../images/gameplay/fuel-bucket.gif)

[Still frame](../images/gameplay/fuel-bucket.png) · [Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — Burning lava also consumed the bucket. After — The empty bucket stays in the input slot.](../images/fuel-bucket.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/05dd56c98fc6704a2b66ca457d86752a25aa334b) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/fuel-bucket) · [All proposals](../../PROPOSALS.md)
