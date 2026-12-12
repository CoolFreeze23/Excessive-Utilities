# Let empty drums stack with freshly crafted ones

An emptied drum could keep a blank tank component when picked up. That made it a different stack from an otherwise identical new drum.

The drum now writes the component only if there's fluid to save. A partly filled drum still carries its contents.

The barrel starts with a fresh Stone Drum. Adding an empty one from a broken drum now makes a stack of two.

![Minecraft before and after — Let empty drums stack with freshly crafted ones](../images/gameplay/drum-stack.gif)

[Still frame](../images/gameplay/drum-stack.png) · [Upstream vs. combined build](../TESTING.md#in-game-captures)

<details>
<summary>Code comparison</summary>

![Before — An emptied drum could keep a blank tank tag. After — Empty drums stack with freshly crafted ones.](../images/drum-stack.png)

</details>

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/44ddeecfd235c741aaaf429cb8a3e1c8d61b5cac) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/drum-stack) · [All proposals](../../PROPOSALS.md)
