# Reuse the crosshair target for the GP display

Minecraft already knows what you're pointing at. The GP overlay was tracing the same line again every frame.

It now reads the current block hit and skips misses and entity hits. Holding an item that shows GP still works even when you're looking at the sky.

![Before — The overlay repeated the ray trace each frame. After — It uses the block already under the crosshair.](../images/gp-hit.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/b7fc0fd74759d66e256c14cf36b66d944cbe2c91) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/gp-hit) · [All proposals](../../PROPOSALS.md)
