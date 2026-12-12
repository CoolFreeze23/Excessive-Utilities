# Forget the old Quantum Quarry target when the marker changes

Switching markers while paused could save the new marker alongside the old mining target.

The quarry now remembers the pending change across reloads and clears the old target before the pause checks. Removing a marker also counts as a change.

![Before — The old mining target survived the reload. After — The quarry discarded the old target.](../images/quantum-biome.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/4e762c866769733eaa80f002df770eac5628a8a7) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/quantum-biome) · [All proposals](../../PROPOSALS.md)
