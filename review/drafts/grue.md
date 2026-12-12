# Guard the Deep Dark damage timer when the interval is zero

A zero interval could reach the timer calculation.

This checks the setting first and skips creative and spectator players. With a positive interval, survival players in the dark still take damage on the configured schedule.

![Before — A zero interval could reach the timer calculation. After — The timer checks the interval first.](../images/grue.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/d0c466e57ece2eb4bdc0ae41db108c6a910f6330) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/grue) · [All proposals](../../PROPOSALS.md)
