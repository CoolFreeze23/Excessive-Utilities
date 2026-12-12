# Keep the Mechanical User and Miner cooldown from going negative

With enough speed upgrades, adding the base delay back could still leave the cooldown below zero. That let the deficit build up from one action to the next.

This keeps the existing timing calculation and stops the counter at zero.

![Before — A reset could leave the cooldown below zero. After — The cooldown stops at zero after a reset.](../images/interactor-clock.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/024992172433147b921d209d5773e148d26179e6) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/interactor-clock) · [All proposals](../../PROPOSALS.md)
