# Tell JEI the actual size of shaped crafting recipes

The custom crafting extensions passed ingredients to JEI without the width and height of the pattern.

Each extension now reports both dimensions from the recipe, including Division Sigil and Unstable Ingot crafts. A narrow pattern should keep its original layout in the crafting grid.

![Before — JEI received ingredients without the grid size. After — Each recipe reports its width and height.](../images/jei-shaped.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/bca3a519afd929ce3256b6b715e66c581cf1ca42) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/jei-shaped) · [All proposals](../../PROPOSALS.md)
