# Keep partial Ender Quarry work across a reload

The quarry used to lose partial progress and the fraction of FE it still owed when the chunk reloaded.

Both values now use named NBT constants alongside the other quarry keys. I kept the saved names the same. Older saves without those keys start at zero.

![Before — The save missed the partial work and FE remainder. After — The save kept 0.75 block of work and 0.25 FE.](../images/quarry-progress.png)

[How I checked it](../TESTING.md#follow-up-checks)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/compare/157438031a58d9bdbd830011f42d591e39b75bf0...ce39a238d8ce8c41d7295001d21fe8af88f8f00f) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/quarry-progress) · [All proposals](../../PROPOSALS.md)
