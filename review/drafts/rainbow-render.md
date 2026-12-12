# Keep Rainbow Generator rays visible at the edge of the screen

Looking slightly away from the generator could make the rays disappear while they were still in view.

The renderer now accounts for the configured ray length and width. It also wraps the animation time before converting to a float so the colors keep changing smoothly in older worlds.

![Before — Visible rays could vanish as you turned away. After — The renderer includes the rays in its visibility check.](../images/rainbow-render.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/887bfa86b74bd30dfea6354b8e149c6f0de5054c) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/rainbow-render) · [All proposals](../../PROPOSALS.md)
