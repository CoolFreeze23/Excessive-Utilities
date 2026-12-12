# Keep the Unstable Ingot timer running on the cursor

Picking up a freshly crafted ingot with the mouse paused its countdown. The server now checks the cursor stack too.

The ingot records the crafting menu when a player makes it, so opening a crafting table later can't give an automated ingot a new origin. The tooltip also uses a consistent decimal point.

![Before — Holding an ingot on the cursor paused its countdown. After — The countdown continues while you hold it.](../images/unstable-ingot.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/aa1ec596199fefe048566f5257aeb63990687676) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/unstable-ingot) · [All proposals](../../PROPOSALS.md)
