# Allow one Ender Frequency item per upgrade slot

The menu and the node could disagree on how many frequency items fit in one slot. Both now use a limit of one, including when automation inserts the item.

I tried putting eight transmitters in the same upgrade slot. One goes in and the other seven stay in my inventory.

![Minecraft before and after — Allow one Ender Frequency item per upgrade slot](../images/gameplay/frequency-limit.gif)

[Still frame](../images/gameplay/frequency-limit.png) · [Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — Automation and the menu could disagree. After — Both allow one frequency item per slot.](../images/frequency-limit.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/ea6110b0f658d6c9e6d30eb5f269306242b2c826) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/frequency-limit) · [All proposals](../../PROPOSALS.md)
