# Check grid power before an upgraded generator takes fuel

An Overclocked Generator could burn coal on an empty grid because the whole burn fit in one tick.

A Furnace Generator could also hang on to GP after a second speed upgrade put it over budget. Both now check the cost before burning fuel and only use GP on ticks when they actually run.

![Before — The paused furnace held 2.06 GP. After — The furnace released its GP while paused.](../images/generator-grid.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/910fd1333dd64118766e2d35f5ff1a827efae351) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/generator-grid) · [All proposals](../../PROPOSALS.md)

This builds on [gp-idle](gp-idle.md).
