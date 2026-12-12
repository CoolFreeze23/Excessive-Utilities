# Show a machine's GP draw in Jade

When a machine stopped working, it was hard to tell from its tooltip whether the grid was overloaded.

Jade now shows the draw for active consumers and adds a red warning if the owner's grid is overloaded. Generators and Resonators keep their existing tooltips so the same info doesn't show up twice.

![Before — The tooltip could hide a grid overload. After — Jade shows active draw and warns of overload.](../images/gp-jade.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/c513be02c1e91127a960032de45fd6e3f8556bf6) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/gp-jade) · [All proposals](../../PROPOSALS.md)
