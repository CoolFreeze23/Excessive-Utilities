# Give both unfinished transfer filters block and item models

The Transfer Filter and Transfer Pipe Filter were still registered without models, so loading resources produced missing-model warnings.

They now use simple cubes with existing node and pipe textures, including in the inventory. This only gives the placeholders something to render.

![Before — Both filters showed the missing model. After — Each filter uses its own textures.](../images/filter-models.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/29cefdbbb5c13f35df971ee10e0f938ce11a2dda) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/filter-models) · [All proposals](../../PROPOSALS.md)
