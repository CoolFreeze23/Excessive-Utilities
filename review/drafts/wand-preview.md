# Skip blocked and unbreakable targets in wand previews

The outline could promise a placement inside a mob or highlight a block your tool couldn't harvest.

The Builder's Wand preview now checks the hand, hit position and available blocks. The Destruction Wand skips block entities and checks the held tool. If neither can act, the regular outline stays visible.

![Before — The outline could include blocks you cannot break. After — The preview skips blocks your tool cannot harvest.](../images/wand-preview.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/a06c56713c3f9de1867b85f279327842bd90cde2) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/wand-preview) · [All proposals](../../PROPOSALS.md)

This builds on [builders-wand](builders-wand.md).
