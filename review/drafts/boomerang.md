# Remember a Magical Boomerang's flight across chunk reloads

Reloading a chunk mid-throw could lose the return trip and enchantments. The boomerang now saves the thrown stack, flight time, return state and targets it's already hit.

It also checks your offhand when it gets back, uses Zoomerang speed from launch and skips repeat plant scans while it's in the same block.

![Before — A reload could interrupt the return flight. After — The saved flight resumes with the same stack.](../images/boomerang.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/005d615f03bba6fb479196f6f06b4e7f853792a1) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/boomerang) · [All proposals](../../PROPOSALS.md)
