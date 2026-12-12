# Count bookshelves as soon as an Enchanter loads

An Enchanter could sit idle until its next bookshelf scan or hold onto progress from another recipe.

This checks the shelves and recipe on load. It only counts upgrade power while the recipe has enough FE, enchanting power and room for its output.

I saved and reloaded the Enchanter with bookshelves in place. Watch when the first enchanted ingot appears.

![Minecraft before and after — Count bookshelves as soon as an Enchanter loads](../images/gameplay/enchanter-work.gif)

[Still frame](../images/gameplay/enchanter-work.png) · [Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — A fresh load could leave the Enchanter idle. After — The first scan checks shelves and the recipe.](../images/enchanter-work.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/76e5a0bd7c305b34aaea093ed04c6d6b501264ce) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/enchanter-work) · [All proposals](../../PROPOSALS.md)
