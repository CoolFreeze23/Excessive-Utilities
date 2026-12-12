# Reuse a flat node’s source handler for the current tick

A flat node looked up its source to see whether it should break, then fetched it again to transfer.

It now uses the same handler for both checks and leaves unloaded positions alone. Looking up a node also checks its block position and facing.

![Before — One tick could look up the same source twice. After — Both checks use the same handler for that tick.](../images/flat-source.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/e5c6836f2bc2b8c2a035da9bba73b904b05acb00) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/flat-source) · [All proposals](../../PROPOSALS.md)
