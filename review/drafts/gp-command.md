# Use online player names first in grid commands

An online grid member could show up as a UUID in kick suggestions if their name was missing from the profile cache.

The command now checks the connected player list first. Offline members still use the cache, and you can still enter a UUID directly.

![Before — An online member could appear as a UUID. After — The command checks connected players first.](../images/gp-command.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/ffa7027f0e2123e785306d0084fd6f8668d9e7a4) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/gp-command) · [All proposals](../../PROPOSALS.md)
