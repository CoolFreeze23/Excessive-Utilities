# Count bookshelves as soon as an Enchanter loads

An Enchanter could sit idle until its next bookshelf scan or hold onto progress from another recipe.

This checks the shelves and recipe on load. It only counts upgrade power while the recipe has enough FE, enchanting power and room for its output.

![Before — A fresh load could leave the Enchanter idle. After — The first scan checks shelves and the recipe.](../images/enchanter-work.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/76e5a0bd7c305b34aaea093ed04c6d6b501264ce) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/enchanter-work) · [All proposals](../../PROPOSALS.md)
