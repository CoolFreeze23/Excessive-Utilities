# Leave the uncollected part of a stack on the ground

An Ender Collector could keep working with an item entity that was already gone. It now skips empty or removed entities and inserts a copy.

If storage only has room for part of the stack, the rest stays on the ground. It also skips unloaded targets.

![Before — A collector could process an item that was gone. After — It skips removed items and leaves any remainder.](../images/collector-pickup.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/d421db82108561151125a5191d72bd9f348d3a1c) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/collector-pickup) · [All proposals](../../PROPOSALS.md)
