# Remove effects before the active effect list starts ticking

Purging could change the list while Minecraft was iterating over it.

The server now removes the other effects at the start of the entity tick. This also gives a one-tick dose a chance to work before it expires.

![Before — Purging removed effects while the game read the list. After — The server clears other effects at the start of a tick.](../images/purging.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/607eae733481b7614e3130ae1536c8f482b85c27) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/purging) · [All proposals](../../PROPOSALS.md)
