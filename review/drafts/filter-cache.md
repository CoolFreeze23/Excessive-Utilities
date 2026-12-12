# Put a limit on nested filters and refresh matches when tags reload

A filter inside another filter could keep recursing, and a cached tag match could outlive a datapack reload.

Item and fluid filters now cap recursion and keep a bounded cache. Reloading tags clears old answers, so changing a tag takes effect without replacing the filter.

![Before — Filters could keep old matches after a tag reload. After — Reloading tags clears item and fluid matches.](../images/filter-cache.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/b0efd2796651a463e14900acf75f44d144912b4d) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/filter-cache) · [All proposals](../../PROPOSALS.md)
