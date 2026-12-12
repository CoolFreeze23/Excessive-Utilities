# Keep Ender Frequency receivers registered while their chunks are asleep

An unloaded receiver could disappear from rotation for good.

The network now skips it until its chunk is back and keeps the next receiver index in range as entries change. Clearing the frequency also removes the old setting from the stack.

![Before — Unloading a chunk could drop its receiver. After — The receiver rejoins rotation once loaded.](../images/frequency.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/86175ba62e60280f42a862b319e11bba83b10630) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/frequency) · [All proposals](../../PROPOSALS.md)
