# Let Angel Blocks snap to the face you click

Clicking a wall with an Angel Block could put it right in front of your face. The midair placement hook was getting the first shot at every click.

Block clicks now go through regular placement. Right-clicking empty air still places a block out in front of you.

I clicked the middle brick in both runs.

![Minecraft before and after — Let Angel Blocks snap to the face you click](../images/gameplay/angel-block.gif)

[Still frame](../images/gameplay/angel-block.png) · [Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — A wall click could place the block in midair. After — The block snaps to the face you clicked.](../images/angel-block.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/66d9cb8d0ad8c981668da71a92a0041a8cabb148) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/angel-block) · [All proposals](../../PROPOSALS.md)
