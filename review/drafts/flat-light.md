# Light flat transfer nodes from the face they're attached to

A flat node could look almost black on a well-lit block because the renderer sampled light inside the block.

It now samples one block out from the mounting face and uses the node's actual facing for the rotation. Try the same node on opposite sides of a chest.

![Before — The renderer sampled inside the solid block. After — It samples the exposed side of the mounting face.](../images/flat-light.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/007d4cb71bab8604ed89ebd4f6abd96f6299f331) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/flat-light) · [All proposals](../../PROPOSALS.md)
