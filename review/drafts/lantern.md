# Stop the Redstone Lantern from hiding adjacent faces

The lantern was treated like a solid cube for face culling. It now leaves the neighboring faces visible around its model and returns the usual sided result when clicked.

![Before — A lantern could hide its neighbor’s face. After — The faces around the lantern stay visible.](../images/lantern.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/fd9dc56f7a250af4751fa28a038436bf76f92b0c) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/lantern) · [All proposals](../../PROPOSALS.md)
