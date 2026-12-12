# Format Red Coal's GP cost like the other grid entries

Red Coal printed the raw cost in the furnace entry, so even a whole number could show up with a trailing decimal.

It now uses the shared GP formatter. The furnace coordinates stay in the message, and the actual power cost and burn time stay the same.

The Red Coal entry now reads 4 instead of 4.0. The top line comes from the separate Power Manager change.

![Minecraft before and after — Format Red Coal's GP cost like the other grid entries](../images/gameplay/red-coal.png)

[Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — Whole GP costs could show a trailing decimal. After — The furnace entry drops unnecessary decimal places.](../images/red-coal.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/d480ede6896eb9b12ab52253be56b8d15d83381c) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/red-coal) · [All proposals](../../PROPOSALS.md)

This builds on [gp-format](gp-format.md).
