# Count a held ring once even when its charge changes

Charge is part of the stack data, so a changing charge could make the grid treat the same ring as a second consumer. The entry now tracks the player and ring type, checks both inventory and Curios, and keeps a copy for the display.

![Before — A charge change could count one ring twice. After — The grid tracks the player and ring type.](../images/gp-rings.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/08110bab355021e96ead8e97cd9329cd15db01f2) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/gp-rings) · [All proposals](../../PROPOSALS.md)

This builds on [gp-format](gp-format.md).
