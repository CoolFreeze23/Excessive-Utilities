# Respect the biome blacklist when setting a Biome Marker

The marker could record a biome even when the pack had blacklisted it.

It now checks the biome tag before writing to the stack. Trying it in a blocked biome should leave the marker as it was, including any biome you already picked.

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/ace978f8481579822eff9b22476c8d202e633aad) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/biome-marker) · [All proposals](../../PROPOSALS.md)
