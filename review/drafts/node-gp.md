# Count a transfer node’s GP before the next machine runs

Two idle transfer nodes could wake up and spend the same unit of GP.

Each node now checks what the grid has already charged it, registers its cost as soon as it moves something and releases it on an idle tick. With 1 GP and a speed upgrade in each node, the second one waits its turn.

![Before — Multiple machines spent the same GP. After — The next machine waited for free GP.](../images/node-gp.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/3dc763d1b8d6d3bcf4cf3a035b96c5704e7e407f) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/node-gp) · [All proposals](../../PROPOSALS.md)

This builds on [gp-idle](gp-idle.md).
