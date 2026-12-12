# Remove idle blocks from the grid’s active lists

A block could stay in the producer or consumer list after its contribution dropped to zero.

It now leaves the list when idle and rejoins when it starts working again. Check the list with a mill running, then stop it.

![Before — Idle machines could stay on the grid list. After — Machines leave the list when their GP drops to zero.](../images/gp-idle.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/149457c5530f644e4a8f4f267cd497101f1dc258) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/gp-idle) · [All proposals](../../PROPOSALS.md)

This builds on [gp-snapshot](gp-snapshot.md).
