# Pause the Resonator when its output is blocked

A Resonator could keep reserving GP while it had nowhere to put the result.

The power check and the crafting loop now agree on whether the result fits. Free up the output slot and the recipe can continue.

![Before — A blocked output could still tie up GP. After — The Resonator checks for room before drawing GP.](../images/resonator-work.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/aeab035ee1dcdd578aedd37c59403cdbffdc51ee) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/resonator-work) · [All proposals](../../PROPOSALS.md)
