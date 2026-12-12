# Skip unloaded blocks during transfer node interactions

A node could inspect blocks across a chunk border even when the neighboring chunk wasn’t loaded.

These checks skip unavailable positions and pass along a missing neighbor where the recipe allows it. A full buffer can also skip the work of finding another result.

![Before — Nodes checked blocks in unloaded chunks. After — Nodes skip positions that are not loaded.](../images/node-chunks.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/6617783332ca2fdadb040e82643bdab30a4e54a8) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/node-chunks) · [All proposals](../../PROPOSALS.md)

This builds on [interaction-cache](interaction-cache.md).
