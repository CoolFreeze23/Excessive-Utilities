# Show the Redstone Clock as off when powered

An external redstone signal stops the clock, but the model made it look like the clock was running.

The powered states now use the off model. Flip a lever next to the clock and the texture should follow the pause. Pulse timing stays the same.

![Before — A powered clock looked like it was running. After — The same powered clock shows the off texture.](../images/clock.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/466d3cab940684df6096d312950990a634aa9537) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/clock) · [All proposals](../../PROPOSALS.md)
