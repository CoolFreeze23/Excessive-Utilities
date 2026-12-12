# Check Magmatic Generator inputs against loaded fuel recipes

A small amount of valid fuel could get turned away because the tank checked whether there was enough for a whole burn.

The tank now checks the fluid type against the loaded recipes. A partial fill can go in, and the generator still waits for enough fuel before starting.

![Before — A small amount of valid fuel could fail the check. After — The tank checks fuel type even for a partial fill.](../images/magmatic.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/cf69a1ccd2a3b71c00c3b15a0057532200693220) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/magmatic) · [All proposals](../../PROPOSALS.md)
