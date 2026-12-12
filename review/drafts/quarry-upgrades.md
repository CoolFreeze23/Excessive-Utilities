# Stop Ender Quarry upgrades from following a loop of parents

A broken chain of upgrades could lead back to itself.

The lookup now remembers visited positions and stops at a depth limit. Placing an upgrade also clears a failed link before trying another neighbor.

![Before — An upgrade chain could loop back on itself. After — The lookup stops when it sees the same upgrade twice.](../images/quarry-upgrades.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/8f2589fde7cbbfa3a474515419732b6827e245e7) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/quarry-upgrades) · [All proposals](../../PROPOSALS.md)
