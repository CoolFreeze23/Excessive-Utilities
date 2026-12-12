# Keep the rest of a burn tick when the generator fills up

With room for 1 FE, the generator could spend a 40 FE burn tick and lose the other 39. It now saves the remainder, even across a reload, and fills the buffer from it before spending more fuel.

![Before — Spent another tick for the remaining 39 FE. After — Kept the 39 FE through a reload.](../images/generator-carry.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/d5efa0b46b3b547ad47196f4ea3a007ab93af411) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/generator-carry) · [All proposals](../../PROPOSALS.md)
