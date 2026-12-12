# Include colored building blocks in the common dyed item tags

A pack could recognize a colored block in the world and miss the same block in a recipe.

The item tags now follow the block tags for all 16 colors. Colored glowstone and redstone lamps also join the general dyed block list. Recipes using those tags can pick up the added items.

![Before — A block’s dye tag could be missing on its item. After — Item tags follow the block tags for all 16 colors.](../images/dyed-tags.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/18d290fb81468299453d0468165d0b36f76eddf5) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/dyed-tags) · [All proposals](../../PROPOSALS.md)
