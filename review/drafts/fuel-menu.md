# Keep ordinary fuel out of generator upgrade slots

The generator menu could briefly accept a piece of fuel in the speed upgrade slot before the server moved it back.

Item, fluid and mixed generators now check the speed upgrade tag on the client. Item inputs still accept items, and the server still decides which fuels work.

![Before — Fuel could briefly enter an upgrade slot. After — The client checks the speed upgrade tag.](../images/fuel-menu.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/fe31176a64276a2a518abce39fcffbb05e233fbc) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/fuel-menu) · [All proposals](../../PROPOSALS.md)
