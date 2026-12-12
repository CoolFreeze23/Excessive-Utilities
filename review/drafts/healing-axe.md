# Only charge health when the Healing Axe does something

Clicking a full-health animal could hurt you even though it gained nothing. The axe now checks how much health the target actually got back.

Against undead mobs, damage scales with the attack cooldown and you only pay for a hit that lands. Creative players skip the health cost.

![Before — A failed hit on an undead mob could cost health. After — Only a successful hit costs health in survival.](../images/healing-axe.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/563dda0b84f18e8d9b99c3ed4511811d9247b81b) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/healing-axe) · [All proposals](../../PROPOSALS.md)
