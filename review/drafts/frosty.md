# Correct the time units in the Frosty Generator recipe comments

The snow recipes describe their burn times in seconds, but the helper takes ticks. A snow block lasts 20 ticks, or one second.

This fixes the three comments and leaves the recipe values alone.

![Before — The comments mixed up ticks and seconds. After — The comments match the unchanged burn times.](../images/frosty.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/627de17b177db6c6c09e888ad6a9f82972a1644a) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/frosty) · [All proposals](../../PROPOSALS.md)
