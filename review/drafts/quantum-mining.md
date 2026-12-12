# Charge the Quantum Quarry for each block it mines

A fast quarry could finish a batch after running out of FE or room for drops.

The loop now checks both as it goes. Efficiency only speeds up new work, and saving keeps fractional progress and the mining position even when a filter rejects all the drops.

![Before — A batch could keep mining after power ran out. After — The quarry checks power and output space as it mines.](../images/quantum-mining.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/ef3ca81b69f3cd358eeafb108b606643a748f2cb) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/quantum-mining) · [All proposals](../../PROPOSALS.md)
