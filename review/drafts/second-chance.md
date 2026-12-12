# Trigger Second Chance on an actual death

A damage estimate could spend Second Chance on a hit the player survived.

The effect now checks the death event and saves a flag so it can only save you once per life, even if you get the effect again. Canceled deaths and damage that bypasses invulnerability are left alone.

![Before — A nonlethal hit could use up Second Chance. After — It triggers on death and saves you once per life.](../images/second-chance.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/e256e3a90ff243404e30d90c78e3e8395fa06c5c) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/second-chance) · [All proposals](../../PROPOSALS.md)
