# Reject ambiguous Ender Marker layouts

The quarry could pick a pair of markers from an ambiguous layout or resume a saved position with no matching boundary. It now checks for a single marker on each axis and clears the old position when the boundary data is missing.

There’s an extra marker on the same axis. Check the quarry readout in chat. It now leaves the boundary unset.

![Minecraft before and after — Reject ambiguous Ender Marker layouts](../images/gameplay/quarry-boundaries.png)

[Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — Extra markers could give the quarry a false boundary. After — The quarry looks for one marker on each axis.](../images/quarry-boundaries.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/d7698b4563a1c10182b6d25bf7a26356f84e47d6) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/quarry-boundaries) · [All proposals](../../PROPOSALS.md)
