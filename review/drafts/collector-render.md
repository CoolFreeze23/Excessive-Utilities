# Use the crosshair to pick which Ender Collector shows its range

Every collector being rendered was tracing the player's line of sight separately.

They now share Minecraft's existing crosshair result. Only the collector you're actually pointing at draws its range, and a miss skips the outline entirely.

![Before — Each collector traced the line of sight again. After — Collectors share the current crosshair target.](../images/collector-render.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/f06dc2ba53df064e9bb23e9098d68376f240a52c) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/collector-render) · [All proposals](../../PROPOSALS.md)
