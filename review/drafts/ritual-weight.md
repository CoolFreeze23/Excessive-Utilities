# Refresh inversion enemy weights when the data map changes

The ritual could keep the old enemy weights after a datapack reload.

The cached weights now clear when the entity type data map updates. The next ritual uses the updated entries and skips any that don’t create a mob.

![Before — Old enemy weights could survive a datapack reload. After — The next ritual reads the updated weights.](../images/ritual-weight.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/6de21e707c870bef16298a505981a5c217b91c1e) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/ritual-weight) · [All proposals](../../PROPOSALS.md)
