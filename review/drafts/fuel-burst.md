# Keep the rest of an overclocked fuel burst when the buffer fills

The Overclocked Generator could consume fuel with room for only part of the energy.

It now waits until an ordinary burst fits. If a modded fuel is worth more than the entire buffer, the generator saves the remaining FE and delivers it as space opens up.

![Before — A burst could exceed the space left in the buffer. After — The generator waits or saves the excess FE.](../images/fuel-burst.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/75117a1215f6a0e6a34ab46f4fb2dcefcf6aec44) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/fuel-burst) · [All proposals](../../PROPOSALS.md)
