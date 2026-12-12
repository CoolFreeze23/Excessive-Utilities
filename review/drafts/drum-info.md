# Show fluid and capacity on drums and their item tooltips

It was hard to tell two partly filled drums apart in the inventory.

Hover over a drum or right-click it with both hands empty to see what's inside and how many mB it holds. Empty drums still show their capacity, and Creative Drums read as infinite.

This Stone Drum has 4,000 mB of water in it. The hover text now shows that along with its 16,000 mB capacity.

![Minecraft before and after — Show fluid and capacity on drums and their item tooltips](../images/gameplay/drum-info.png)

[Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Model or tooltip close-up</summary>

![Before — An empty drum showed only its name. After — The tooltip shows 0 of 16,000 mB.](../images/drum-info.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/5eea087e2210965809505e9f1b6acf3261e1d2d2) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/drum-info) · [All proposals](../../PROPOSALS.md)
