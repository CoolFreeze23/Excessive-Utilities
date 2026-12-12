# Keep Ender Lilies from duplicating when they teleport

The client and server could both try to move the same lily near water.

The server now handles the move and checks waterlogged blocks and moisture consistently. A mature lily also needs to reset successfully before an empty-hand harvest drops a pearl.

![Before — A moved lily could leave the old plant behind. After — A successful move leaves air in the old spot.](../images/lily.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/d836e9f6926044b62c326e3fda30619da60ee1b6) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/lily) · [All proposals](../../PROPOSALS.md)
