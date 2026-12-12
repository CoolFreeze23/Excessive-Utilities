# Skip stone when the Ender Quarry already replaces blocks with stone

With stone as the replacement, the quarry could roll drops for a block that was already stone.

It now moves past an identical state before calculating loot. The World Hole upgrade still uses air.

![Before — The quarry targeted its own replacement. After — The quarry skipped the matching block.](../images/quarry-replacement.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/3e5f5240700b1f6ff9273894f26c24934dce066b) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/quarry-replacement) · [All proposals](../../PROPOSALS.md)
