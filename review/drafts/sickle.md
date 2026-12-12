# Use the sickle's enchantments for nearby drops

Nearby blocks were broken without the sickle, so their drops could ignore the tool you were holding.

The extra harvest now goes through the player's normal break checks. The sickle skips the original block, charges durability for each successful extra break and stops when it wears out.

![Before — Nearby drops could ignore the sickle in your hand. After — Extra blocks use the player's normal break checks.](../images/sickle.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/4f6bd01fe55ad978a6dad0a6bd2472b1fd906b91) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/sickle) · [All proposals](../../PROPOSALS.md)
