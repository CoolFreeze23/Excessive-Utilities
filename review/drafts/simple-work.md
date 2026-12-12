# Reuse one recipe during a machine tick

A speed upgrade could make a machine repeat the same recipe lookup several times a tick.

It now shares the lookup between the GP check and the crafting loop. Each step still checks the input, energy and available output space.

![Before — A speed upgrade could repeat the same recipe lookup. After — Power and crafting checks share one lookup per tick.](../images/simple-work.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/9039d5042dcb79a6bd5148a72180ad7abfae88d2) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/simple-work) · [All proposals](../../PROPOSALS.md)
