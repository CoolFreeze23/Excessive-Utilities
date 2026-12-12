# Keep Soul Rend recovery consistent across reloads

Partway through recovery, Soul Rend switched to a temporary max-health modifier. Reloading at that point could wipe out the remaining penalty.

Each recovery step now saves the modifier until it reaches zero. The hit cooldown also handles the game clock moving backwards.

![Before — Reloading could erase the remaining health penalty. After — Each recovery step saves the remaining penalty.](../images/soul-rend.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/630ab5a302ed5b4045bae6a34a761a3d9e121542) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/soul-rend) · [All proposals](../../PROPOSALS.md)
