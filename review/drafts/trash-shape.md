# Give the Trash Chest a chest-sized outline

The Trash Chest’s selection box didn’t follow the model. The outline now sits one pixel in from each side and stops at 14 pixels high. The disposal behavior stays the same.

The crosshair is in the same place. Look for the thin black selection line across the front of the lid.

![Minecraft before and after — Give the Trash Chest a chest-sized outline](../images/gameplay/trash-shape.png)

[Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — The Trash Chest outline narrowed below the lid. After — The sides line up with the lid from top to bottom.](../images/trash-shape.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/068057ca78d2946f29cf0f66c1a6e99897109c54) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/trash-shape) · [All proposals](../../PROPOSALS.md)
