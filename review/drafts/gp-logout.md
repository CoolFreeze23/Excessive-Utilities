# Clear the GP readout when leaving a world

Joining a second world could briefly show the first world's usage, capacity and overload warning.

The client now clears both numbers on disconnect. The next world starts at zero until its own grid update arrives.

![Before — Old grid totals could appear in the next world. After — Both counters reset on disconnect.](../images/gp-logout.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/7af547bb38a0ae13b677678768da2286428229ca) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/gp-logout) · [All proposals](../../PROPOSALS.md)
