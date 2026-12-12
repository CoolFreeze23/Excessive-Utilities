# Stop a Manual Mill when the player leaves

A mill could keep counting someone who’d disconnected, died or changed dimensions.

It now checks the player on the server before starting and while cranking. Spectators and fake players can’t keep the mill going.

![Before — A disconnected player could keep a mill running. After — The mill stops counting disconnected players.](../images/manual-mill.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/2c6645a98fa58ea944070b7f9f28d63a6e88a906) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/manual-mill) · [All proposals](../../PROPOSALS.md)
