# Show total GP usage at the top of the Power Manager readout

You had to add up the individual entries to see how close the grid was to its limit.

The first line now shows usage and capacity, with a red warning when the grid is overloaded. The headings, entries and empty-grid message also use translation keys.

The first line now shows how much of the three solar panels’ power the grid is using.

![Minecraft before and after — Show total GP usage at the top of the Power Manager readout](../images/gameplay/power-manager.png)

[Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — You had to add up the grid entries yourself. After — The first line shows GP usage and capacity.](../images/power-manager.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/409ce0e0a97d5699ee084caa64ad35810f681634) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/power-manager) · [All proposals](../../PROPOSALS.md)

This builds on [gp-format](gp-format.md).
