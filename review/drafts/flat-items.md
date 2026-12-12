# Keep items when a flat node’s target changes its mind

A partial insertion could lose items if the source rejected the refund.

The node now checks what it actually pulled and returns leftovers to the source. Anything the source won’t take goes on the ground at the node.

![Before — A partial insert could lose the rest of a stack. After — Rejected items go back or drop at the node.](../images/flat-items.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/f7bd238d0a68b7fc4fba3ec1567d58a95d386e9e) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/flat-items) · [All proposals](../../PROPOSALS.md)

This builds on [flat-drops](flat-drops.md).
