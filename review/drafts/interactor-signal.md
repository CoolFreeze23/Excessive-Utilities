# Read the redstone signal when placing a Mechanical User or Miner

Placing the block beside an already powered wire could leave it waiting for the next neighbor update.

It now reads that signal during placement. Try placing it next to a lever that’s already on.

![Before — A new machine could miss an existing signal. After — It reads redstone power during placement.](../images/interactor-signal.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/3771227183c3e4c8ffeae024cbf160d6767a34a0) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/interactor-signal) · [All proposals](../../PROPOSALS.md)
