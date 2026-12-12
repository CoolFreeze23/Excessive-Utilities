# Keep Cursed Earth fire from replacing a neighbor’s cover

If the fire picked a nearby block with a slab above it, the center could turn to dirt instead.

The spread check now uses the selected block’s position, respects existing cover and skips unloaded neighbors. The normal chance for already burning earth to decay stays in place.

I used the same spread roll with a slab over the neighboring block. Watch the dirt under the fire on the left.

![Minecraft before and after — Keep Cursed Earth fire from replacing a neighbor’s cover](../images/gameplay/earth-fire.gif)

[Still frame](../images/gameplay/earth-fire.png) · [Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — Spread could turn the wrong block into dirt. After — The check uses the chosen neighbor’s position.](../images/earth-fire.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/17ed3f957f2ef48ffab212a3c6603399c15997a9) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/earth-fire) · [All proposals](../../PROPOSALS.md)
