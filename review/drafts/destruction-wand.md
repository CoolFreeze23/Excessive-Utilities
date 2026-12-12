# Keep one failed break from disabling the Destruction Wand

One exception during a wand use could leave the wand disabled for everyone. The recursion guard now tracks each player separately and always clears when the break finishes.

Extra blocks go through the server's regular break handling. The wand skips the original block and stops if the tool breaks.

![Before — A failed break could lock everyone’s wand. After — Each player’s guard clears after the attempt.](../images/destruction-wand.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/57042a1a024da3518fc94842ddcc0eea96156326) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/destruction-wand) · [All proposals](../../PROPOSALS.md)
