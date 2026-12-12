# Release the Peaceful Table’s fake player when its level unloads

The table kept its own fake player around after the level closed.

It now uses the shared factory and releases that level’s entries on unload. The table still uses the same profile and loot rules.

![Before — The table kept a fake player after the level closed. After — The level releases its fake players on unload.](../images/peaceful.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/fc74302fa5a283cf410a65cf13183529d060be37) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/peaceful) · [All proposals](../../PROPOSALS.md)
