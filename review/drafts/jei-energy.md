# Stop large generator fuel totals from overflowing in JEI

High-output fuels could show a negative FE total because the rate and duration were multiplied as 32-bit numbers.

JEI now does that calculation in 64 bits and keeps the full result for overclocked fuels too. This only affects the displayed total.

![Before — A large fuel total could wrap below zero. After — The calculation uses 64-bit multiplication.](../images/jei-energy.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/7691221ecd1f89836d2d9e70b3fe0e1fc3a5e273) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/jei-energy) · [All proposals](../../PROPOSALS.md)
