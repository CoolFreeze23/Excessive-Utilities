# Skip empty space when looking for wireless FE receivers

The transmitter walked the whole search area even when only a few machines were nearby.

This narrows the search to candidate positions and checks them in the original order. The same receivers still get first dibs on the last bit of FE.

![Before — The transmitter checked every spot in range. After — It checks likely receivers in the original order.](../images/wireless.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/2f736d7f0c3d18637fddccdd4716d9cdf8ff89a8) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/wireless) · [All proposals](../../PROPOSALS.md)
