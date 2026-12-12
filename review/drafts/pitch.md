# Leave sound pitch alone until the server config is ready

The sound hook could ask for the cursed pitch setting too early during startup. It now returns the original pitch until the config is available, then uses the configured reduction as usual.

![Before — The sound hook could read the config too early. After — Pitch stays unchanged until the config loads.](../images/pitch.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/ba87a8a0f8a95bf025ccf3696b6c332876086c68) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/pitch) · [All proposals](../../PROPOSALS.md)
