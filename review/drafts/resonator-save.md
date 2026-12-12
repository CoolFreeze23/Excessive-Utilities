# Write the Resonator owner once

The Resonator saved its owner again after the shared GP code had already written it. This removes the extra write and keeps the same saved key, so existing Resonators keep their owners.

![Before — The Resonator wrote its owner to the save twice. After — The shared GP code saves the owner once.](../images/resonator-save.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/17af42abed9e34bd12f0f90a215915d9ae5a2f31) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/resonator-save) · [All proposals](../../PROPOSALS.md)
