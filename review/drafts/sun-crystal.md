# Send fewer updates while a dropped Sun Crystal charges

A Sun Crystal in daylight copied its whole item stack back to the dropped entity every charging tick.

It still gains one charge per tick, but only sends an updated copy every ten charges and when it fills. A full charge still takes 600 ticks of sunlight.

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/e8538af67a67c3da0db2905da41e8069aa62984d) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/sun-crystal) · [All proposals](../../PROPOSALS.md)
