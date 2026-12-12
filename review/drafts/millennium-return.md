# Handle a missing return dimension in the Last Millennium

A trip back could fail if the saved dimension ID was invalid or a pack had removed that dimension.

The portal now checks the ID and level before using them. When the saved destination is gone, it sends the player to the Overworld spawn.

![Before — A missing dimension could block the trip home. After — The portal falls back to the Overworld spawn.](../images/millennium-return.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/64109ed59b8c99ea0277a6b7acfaa2c3fb9d3d75) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/millennium-return) · [All proposals](../../PROPOSALS.md)
