# Refresh world interaction lookups when recipes change

Transfer nodes kept looking up the same world interaction recipes.

This keeps item and fluid lookups together with reload hooks on both sides. Changing a datapack should update the result without a restart.

![Before — Nodes repeated the same recipe lookups. After — Cached results refresh when recipes reload.](../images/interaction-cache.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/3da03a6b5b5355027a2f62c99ee45f47647490bf) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/interaction-cache) · [All proposals](../../PROPOSALS.md)
