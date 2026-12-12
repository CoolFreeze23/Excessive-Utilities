# Show Grid Power when looking at nodes and generators

Looking at a transfer node or generator didn't bring up the GP readout. Some machines also showed it in the world but lost it as soon as you picked them up.

The held-item list now follows the block list, with extra entries for things like the Eye of Redstone and speed upgrades.

Pointing at this idle Furnace Generator now shows 0 / 0 GP beside the crosshair.

![Minecraft before and after — Show Grid Power when looking at nodes and generators](../images/gameplay/gp-hud.png)

[Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — Nodes and generators could miss the GP display. After — The HUD also recognizes these machines.](../images/gp-hud.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/f739e451566984fc0323ccc35de1298cb7b94ca5) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/gp-hud) · [All proposals](../../PROPOSALS.md)
