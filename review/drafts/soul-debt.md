# Reapply Soul Fragment health changes on respawn

Keeping soul debt through death could leave your max health out of sync with the saved fragment count. Respawning now reapplies the configured result and caps current health at the new maximum.

A temporary health boost also can't let you spend your last point of base health. A failed absorption leaves the fragment in your hand.

![Before — Respawn could leave max health out of sync with debt. After — Max health reflects your saved debt on respawn.](../images/soul-debt.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/1d71796f2ace8b742786ae664fd72b2e57ea6901) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/soul-debt) · [All proposals](../../PROPOSALS.md)
