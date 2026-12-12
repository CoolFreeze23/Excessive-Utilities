# Reset furnace progress when the smelting recipe changes

Switching the input could carry progress over to a different recipe.

The furnace now clears an empty input’s cache and compares recipe IDs before keeping the progress. Swapping to another stack for the same recipe still works.

I swapped raw iron for raw gold mid-smelt. Watch the white part of the arrow reset on the right.

![Minecraft before and after — Reset furnace progress when the smelting recipe changes](../images/gameplay/furnace.gif)

[Still frame](../images/gameplay/furnace.png) · [Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — A different recipe could inherit smelting time. After — Progress stays only if the recipe ID matches.](../images/furnace.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/7aee274b054c3d726340ab855937a24ee6b37868) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/furnace) · [All proposals](../../PROPOSALS.md)
