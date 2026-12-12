# Keep Opinium Cores spinning smoothly in older worlds

After enough ticks, converting the entire world age to a float loses the small changes between frames.

The core's rotations repeat every 360 ticks, so the renderer now keeps just that part of the clock before adding the frame time. Rotation speeds stay the same.

![Before — Long world times lost precision between frames. After — The rotation uses just the current 360-tick cycle.](../images/core-render.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/a1253b34343f083e6c412fee75f3e3d13f09209b) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/core-render) · [All proposals](../../PROPOSALS.md)
