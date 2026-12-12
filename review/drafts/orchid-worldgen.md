# Skip sections that can’t grow Red Orchids

The generator scanned whole sections even when they contained no redstone ore.

It now checks the section palette first and only looks at candidate blocks in the configured height range. The placement checks still run on the actual ore.

![Before — The generator searched sections with no redstone ore. After — It skips sections without redstone ore.](../images/orchid-worldgen.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/1d84308f5ac70cf7ba810cf348ec05f65050e552) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/orchid-worldgen) · [All proposals](../../PROPOSALS.md)
