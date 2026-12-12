# Drop a flat transfer node once, on the face it was using

Removing a flat node twice could run its drop code twice. The first removal now drops the node and its filter at the attached face. Later removal calls leave those drops alone.

![Before — Removing a flat node could repeat its drop. After — The node drops once on its mounting face.](../images/flat-drops.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/2694d90b351ed4bca2368efb7aa63187578bb8aa) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/flat-drops) · [All proposals](../../PROPOSALS.md)
