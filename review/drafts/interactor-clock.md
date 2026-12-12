# Carry the remaining cooldown into the next machine action

An upgraded Mechanical User or Miner could lose part of a tick every time its cooldown ran out.

The next cooldown now includes the overshoot, with a floor at zero. It keeps the configured delay without accumulating a long backlog.

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/024992172433147b921d209d5773e148d26179e6) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/interactor-clock) · [All proposals](../../PROPOSALS.md)
