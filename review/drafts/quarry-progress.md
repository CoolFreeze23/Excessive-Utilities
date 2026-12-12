# Keep partial Ender Quarry work across a reload

Saving halfway through a block used to lose that progress and the fraction of FE still owed.

The quarry now saves both numbers. A tick that only changes the fraction still marks the chunk for saving.

![Before — Reloading lost partial work and fractional FE. After — The save keeps both the progress and the FE remainder.](../images/quarry-progress.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/b43406994f02506e6740682fa114b1d3cba1dc00) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/quarry-progress) · [All proposals](../../PROPOSALS.md)
