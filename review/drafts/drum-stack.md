# Let empty drums stack with freshly crafted ones

An emptied drum could keep a blank tank component when picked up. That made it a different stack from an otherwise identical new drum.

The drum now writes the component only if there's fluid to save. A partly filled drum still carries its contents.

![Before — An emptied drum could keep a blank tank tag. After — Empty drums stack with freshly crafted ones.](../images/drum-stack.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/44ddeecfd235c741aaaf429cb8a3e1c8d61b5cac) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/drum-stack) · [All proposals](../../PROPOSALS.md)
