# Check the actual fluid ingredient in mixed fuel recipes

The mixed fuel check copied the stack and set its amount to 99,999 mB just to see if the fluid matched.

It now checks the recipe’s fluid ingredient directly. The item requirement and actual fuel cost stay the same.

![Before — The fuel check used a copy set to 99,999 mB. After — The recipe checks the fluid type directly.](../images/liquid-fuel.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/14ac03ffcc42c85f9a9922095d68c8072dd04676) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/liquid-fuel) · [All proposals](../../PROPOSALS.md)
