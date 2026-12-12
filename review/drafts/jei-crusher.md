# Show the Crusher's secondary output chance as a percentage in JEI

A one-in-four chance showed up as 0.25% in JEI. The recipe stores a fraction, and the label was just adding a percent sign.

The display now converts it to 25% and centers the label under the output. The actual drop roll stays the same.

These three recipes all have a one-in-five chance of a second drop. JEI used to show 0.2% for that.

![Minecraft before and after — Show the Crusher's secondary output chance as a percentage in JEI](../images/gameplay/jei-crusher.png)

[Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — A one-in-four chance appeared as 0.25%. After — JEI shows the correct 25% chance.](../images/jei-crusher.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/eaf4f061cc6859c0a392235d055f7999ff4d556e) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/jei-crusher) · [All proposals](../../PROPOSALS.md)
