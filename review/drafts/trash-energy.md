# Don’t let the Energy Trash Can accept a negative amount

The Energy Trash Can echoed a negative transfer request back as an accepted amount. It now returns zero for that request and still accepts the full amount of a normal transfer.

![Before — The can could report accepting a negative FE amount. After — A negative request returns zero.](../images/trash-energy.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/78c1023af7ad1d3211746bf6ec7e88458006cebe) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/trash-energy) · [All proposals](../../PROPOSALS.md)
