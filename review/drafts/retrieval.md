# Keep a retrieval node in retrieval mode after reload

The node stored its mode separately from the block, so an old or missing save flag could turn a receiver into a sender.

The placed block now determines the mode. This also works when a pack places the block without a player.

![Before — An old save flag could turn a receiver into a sender. After — The placed block determines the node's mode.](../images/retrieval.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/362d03706cc488e3c7b5ad310d0f0746333fd9c4) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/retrieval) · [All proposals](../../PROPOSALS.md)
