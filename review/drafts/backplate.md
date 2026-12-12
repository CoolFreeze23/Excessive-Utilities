# Keep pipes off the back of a transfer node

A pipe could show an arm going straight into the side a node was mounted on.

Both connection checks now look at the node’s mounting face. A pipe on that face stays disconnected, while a pipe on the side still connects.

![Before — Pipes could connect to the mounting face of a node. After — The mounting face stays disconnected.](../images/backplate.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/1a29d67509da59af6601d65cea838c3b8df76e5b) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/backplate) · [All proposals](../../PROPOSALS.md)

This builds on [pipe-border](pipe-border.md).
