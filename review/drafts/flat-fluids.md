# Save fluid a flat node couldn’t deliver or put back

A tank can accept less fluid than it promised, and a drain-only source can refuse the refund.

The node now keeps that remainder through a reload or a break and replacement. It checks the current filter before retrying, so a lava-only filter won’t let buffered water through.

![Before — A rejected refund could lose the leftover fluid. After — The node saves the remainder across reloads.](../images/flat-fluids.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/94ac0b019a7577facbf98d793f9434ab6de83047) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/flat-fluids) · [All proposals](../../PROPOSALS.md)

This builds on [flat-filter](flat-filter.md).
