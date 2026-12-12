# Keep lamps lit when repainting them

Changing a lamp's color rebuilt it from the default state, which could switch it off. The brush now copies over properties the new block shares with the old one.

It also checks build permissions, reports successful recolors correctly and removes the duplicate wool entries from the brush tag.

![Before — Repainting a lit lamp could switch it off. After — The brush keeps the lamp lit when it changes color.](../images/paintbrush.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/8a015292c14806cba0ebca0294c3e5f8d1e21b3c) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/paintbrush) · [All proposals](../../PROPOSALS.md)
