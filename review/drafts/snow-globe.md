# Stop checking biomes once the Magical Snow Globe is ready

A finished globe kept looking for more biomes every ten seconds. The client was doing the same lookup too.

Only the server checks for new biomes now, and a completed globe skips that work. An unfinished globe still checks at the same interval.

![Before — A finished globe kept checking for new biomes. After — The search stops when the globe is complete.](../images/snow-globe.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/d854fa547ada274fc1286fb8f26b557debb667a3) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/snow-globe) · [All proposals](../../PROPOSALS.md)
