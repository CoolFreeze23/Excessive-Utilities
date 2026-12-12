# Keep crafting leftovers in slots after the Division Sigil

Putting the sigil before an ingredient with a container item could cost you that container. The recipe stopped as soon as it found the sigil.

It now visits the rest of the grid and returns one sigil. A regular charged sigil spends a use, while an inverted one comes back unchanged.

![Before — The sigil could skip containers in later slots. After — Every slot gets checked for remaining items.](../images/division-crafting.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/16993745205ce79e24d042955952f43b30f1bbde) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/division-crafting) · [All proposals](../../PROPOSALS.md)
