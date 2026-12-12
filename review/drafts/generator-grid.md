# Check grid power before an upgraded generator takes fuel

An Overclocked Generator could burn coal on an empty grid because the whole burn fit in one tick.

A Furnace Generator could also hang on to GP after a second speed upgrade put it over budget. Both now check the cost before burning fuel and only use GP on ticks when they actually run.

I put eight coal in an upgraded generator with no GP. The new build leaves all eight in the slot.

![Minecraft before and after — Check grid power before an upgraded generator takes fuel](../images/gameplay/generator-grid.gif)

[Still frame](../images/gameplay/generator-grid.png) · [Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>GameTest results</summary>

![Before — The paused furnace held 2.06 GP. After — The furnace released its GP while paused.](../images/generator-grid.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/910fd1333dd64118766e2d35f5ff1a827efae351) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/generator-grid) · [All proposals](../../PROPOSALS.md)

This builds on [gp-idle](gp-idle.md).
