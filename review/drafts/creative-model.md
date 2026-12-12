# Fix missing faces on the Creative Chest

Placing a solid block alongside a Creative Chest could hide parts of the chest that should still be visible.

The model now only culls faces that touch the block boundary. The underside of the latch also uses the existing top texture instead of the missing bottom reference.

Look under the latch. The purple and black patch is gone.

![Minecraft before and after — Fix missing faces on the Creative Chest](../images/gameplay/creative-model.png)

[Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Model or tooltip close-up</summary>

![Before — The latch referenced a missing bottom texture. After — The underside uses the existing top texture.](../images/creative-model.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/f6402d6481169df3e9818b1e82daf720b74bf24a) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/creative-model) · [All proposals](../../PROPOSALS.md)
