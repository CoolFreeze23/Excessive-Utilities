# Match partially used Division Sigils in JEI recipes

Using one charge could make a sigil look like a different ingredient to JEI.

Recipe lookups now group sigils by whether they're activated, depleted or inverted. Two activated sigils should find the same recipes even if one only has a single use left.

![Before — One spent charge could change the recipe lookup. After — Lookups use the sigil’s activation state.](../images/jei-sigil.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/26022895396896f72e38a8edeb242efd63102ccf) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/jei-sigil) · [All proposals](../../PROPOSALS.md)
