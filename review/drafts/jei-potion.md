# Only check potions when listing Potion Generator fuels in JEI

Building the fuel list ran the brewing lookup on every item JEI knew about, even blocks and tools.

The category now filters for potion items first, then groups the results by brewing steps. The separate water bottle entry stays in the list.

![Before — The brewing lookup ran on unrelated items. After — The category filters for potions first.](../images/jei-potion.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/8290e8ab06a0b5c5b5e922f1291cdf37a956d69d) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/jei-potion) · [All proposals](../../PROPOSALS.md)
