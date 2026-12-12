# Reset furnace progress when the smelting recipe changes

Switching the input could carry progress over to a different recipe.

The furnace now clears an empty input’s cache and compares recipe IDs before keeping the progress. Swapping to another stack for the same recipe still works.

![Before — A different recipe could inherit smelting time. After — Progress stays only if the recipe ID matches.](../images/furnace.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/7aee274b054c3d726340ab855937a24ee6b37868) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/furnace) · [All proposals](../../PROPOSALS.md)
