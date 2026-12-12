# Keep Crusher progress with the recipe that earned it

A reload or an input change could leave the Crusher with progress from another recipe.

It now checks the cached recipe when it loads and clears progress when the recipe changes. A full output or too little FE also stops it from reserving GP.

I saved and reloaded the Crusher partway through grinding poppies. With its progress restored, the first dye comes out sooner.

![Minecraft before and after — Keep Crusher progress with the recipe that earned it](../images/gameplay/crusher-work.gif)

[Still frame](../images/gameplay/crusher-work.png) · [Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — A new recipe could inherit old progress. After — A recipe change clears the previous progress.](../images/crusher-work.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/013f63f081aa48c417ce5fd9cd71f099284be262) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/crusher-work) · [All proposals](../../PROPOSALS.md)
