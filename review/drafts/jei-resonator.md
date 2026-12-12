# Give JEI the Resonator recipe ID

The Resonator category already had the recipe ID, but it never handed it to JEI.

It now returns the ID from the recipe holder so JEI and its integrations can identify the exact recipe, even when two recipes share an output.

![Before — The category omitted the recipe ID. After — JEI gets the ID from the recipe holder.](../images/jei-resonator.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/5b07b9ed5350fe8a53da219ab509bb8bbacb6728) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/jei-resonator) · [All proposals](../../PROPOSALS.md)
