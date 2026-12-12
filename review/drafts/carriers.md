# Keep each level’s torch, chandelier and muffler positions safe to read

A level could hand back a missing position set during a spawn check. A scan could also run while the set was changing.

This initializes the sets on first use and guards iteration. The distance checks use the packed coordinates directly, with the same configured radii.

![Before — A scan could find a missing or changing set. After — Each level initializes and guards its own sets.](../images/carriers.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/ccd4f8f891c1eb4bd8cbf8e05e2842310cd29095) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/carriers) · [All proposals](../../PROPOSALS.md)
