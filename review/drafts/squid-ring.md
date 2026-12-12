# Stop spare Flying Squid Rings from stacking their boost

Two charged rings could both kick in on the same tick. The first one to give you a boost now handles that tick, and the spare can recharge.

Recharge is spread over the configured interval so a long refill time can't round every tick down to zero.

![Before — Two rings could both boost you on the same tick. After — One ring boosts you while the spare can recharge.](../images/squid-ring.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/45692250a365234a917df8b5edaa43c9109d316e) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/squid-ring) · [All proposals](../../PROPOSALS.md)
