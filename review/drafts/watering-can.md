# Water farmland directly and handle single clicks from fake players

A machine using a watering can once couldn't hold the button down like a player. A fake player can now water the clicked area in one use, subject to the existing breakage settings.

Farmland that gets watered goes straight to full moisture. Players see local splashes and automated uses send one burst.

Same stretch of dry farmland and the same watering time. The darker rows on the right are hydrated.

![Minecraft before and after — Water farmland directly and handle single clicks from fake players](../images/gameplay/watering-can.gif)

[Still frame](../images/gameplay/watering-can.png) · [Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — Watering relied on a random tick. After — Watered farmland goes straight to full moisture.](../images/watering-can.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/8dae3beb6cc08f72885e289312ac1df6136aa0a7) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/watering-can) · [All proposals](../../PROPOSALS.md)
