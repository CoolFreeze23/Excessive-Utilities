# Use the same number format for GP sources and drains

Some grid entries printed raw decimals while others used a different precision.

A shared formatter keeps up to two decimal places and uses the existing translated position text. A whole number should still read as a whole number.

Look at the Creative Mill line. Its output goes from 10000.0 to 10,000. The new total above it comes from the separate Power Manager change.

![Minecraft before and after — Use the same number format for GP sources and drains](../images/gameplay/gp-format.png)

[Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — GP entries used different decimal precision. After — One formatter keeps up to two decimal places.](../images/gp-format.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/18f267031e5e5b2b918d65e302bcbeb19c21a878) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/gp-format) · [All proposals](../../PROPOSALS.md)
