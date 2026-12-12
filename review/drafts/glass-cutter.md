# Return the Glass Cutter without skipping later crafting slots

Once a recipe found the cutter, it stopped checking the rest of the grid for leftover items.

It now visits every slot, returns one cutter with the next point of wear and keeps an unbreakable cutter intact. A cutter on its last use still wears out.

![Before — Finding the cutter stopped the slot scan. After — The recipe checks the rest of the grid too.](../images/glass-cutter.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/0c16257494d5f6fa4c65c8dd0097068c6286129c) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/glass-cutter) · [All proposals](../../PROPOSALS.md)
