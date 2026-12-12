# Reuse the four squares in the Tesseract animation

The item renderer built a list and four new square objects every time it drew the Tesseract.

It now keeps the sizes, depths and colors in reusable arrays. The animation also wraps the angle at full precision so long-running worlds don't lose the small steps between frames.

![Before — Every frame created a list and four new squares. After — The renderer reuses the same arrays each frame.](../images/tesseract.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/8a271b36cea354af565e3e9ba4ea860c629e42b7) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/tesseract) · [All proposals](../../PROPOSALS.md)
