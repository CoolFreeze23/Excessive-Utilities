# Keep pipe connections when the next chunk unloads

A neighbor update could erase a pipe arm or a wrench setting just because the next chunk wasn’t loaded.

The pipe now keeps that face and schedules a check for later. If the neighbor really is gone once it’s loaded, the arm disappears.

![Before — The pipe lost its connections. After — The pipe kept the unloaded faces.](../images/pipe-border.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/4ae0925a889c8fb9b23944de3458fa1e54235437) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/pipe-border) · [All proposals](../../PROPOSALS.md)
