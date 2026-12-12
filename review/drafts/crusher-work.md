# Keep Crusher progress with the recipe that earned it

A reload or an input change could leave the Crusher with progress from another recipe.

It now checks the cached recipe when it loads and clears progress when the recipe changes. A full output or too little FE also stops it from reserving GP.

![Before — A new recipe could inherit old progress. After — A recipe change clears the previous progress.](../images/crusher-work.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/013f63f081aa48c417ce5fd9cd71f099284be262) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/crusher-work) · [All proposals](../../PROPOSALS.md)
