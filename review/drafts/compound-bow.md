# Let the Compound Bow draw without arrows

I took out the custom use and release methods. The game now handles both.

I used LivingGetProjectileEvent because the game checks the inventory twice. ArrowNockEvent covers the first check, but the second lookup can still come back empty.

The Compound Bow gets a temporary stack for ordinary arrows or an empty inventory. Special arrows still come from your inventory.

![Before — The lookup returned an empty stack. After — The lookup supplies a temporary stack and keeps the original intact.](../images/compound-bow.png)

[How I checked it](../TESTING.md#follow-up-checks)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/compare/157438031a58d9bdbd830011f42d591e39b75bf0...8fb3f142b2466155f9cef0e250152f091211c07f) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/compound-bow) · [All proposals](../../PROPOSALS.md)
