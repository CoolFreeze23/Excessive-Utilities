# Refresh grid totals when a member starts or stops working

Two machines could see different answers about available GP in the same tick.

Adding or removing a contribution now invalidates the shared total. The regular tick also reuses its lookup tables and calculates one result per grid.

![Before — Each tick replaced the saved grid total. After — Unchanged grids keep the same snapshot.](../images/gp-snapshot.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/5de76f1fcaad0f361ee9c45d1df76439406457b0) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/gp-snapshot) · [All proposals](../../PROPOSALS.md)
