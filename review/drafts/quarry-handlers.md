# Reuse the Ender Quarry’s six output lookups

The quarry repeatedly asked the level for each adjacent inventory while pushing drops.

It now keeps a capability cache for each face and clears those caches on removal. Replacing a chest should redirect the next transfer to its replacement.

![Before — Each push looked up adjacent inventories again. After — The quarry caches the inventory lookup for each side.](../images/quarry-handlers.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/8447d455ce8fdcf07a39c3b14a9bebee44506db2) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/quarry-handlers) · [All proposals](../../PROPOSALS.md)
