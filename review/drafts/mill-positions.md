# Reuse the positions that mills check every tick

The Water and Lava Mills rebuilt the same list of neighbors each time they checked for fluid. They now walk fixed positions directly.

The Fire and Dragon Egg Mills also keep the position they check. Each mill still reads the current block or fluid every time.

![Before — Mills rebuilt the list of neighbors on every check. After — Mills reuse positions and read the current fluid.](../images/mill-positions.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/13a2dc6b893b61a9520f34f95a858fcb6bed2781) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/mill-positions) · [All proposals](../../PROPOSALS.md)
