# Count nearby crystals when the QED first starts

A newly loaded QED could wait for the next periodic scan before it noticed a crystal.

It now scans on its first tick and skips unloaded positions. After that it keeps the existing 60-tick schedule.

![Before — A loaded QED waited for the next crystal scan. After — The QED checks for crystals on its first tick.](../images/qed-crystals.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/0c1d6ba1d2ef84f23054054d6850b6d74ea50513) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/qed-crystals) · [All proposals](../../PROPOSALS.md)
