# Register item model properties during client setup

Reloading models also registered the same item properties again. That included the filled lasso, broken watering can and bow pull stages.

Registration now runs once through the client setup queue. The model checks themselves stay the same across resource reloads.

![Before — Every model reload registered item properties again. After — The client registers them once during setup.](../images/properties.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/c5de2e64724d2ee999d2dcd5e17f848a3ef65ebd) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/properties) · [All proposals](../../PROPOSALS.md)
