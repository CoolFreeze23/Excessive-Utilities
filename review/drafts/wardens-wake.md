# Skip the Warden’s Wake drop if the Warden is already gone

The digging goal can stop after the Warden has already been removed. That path could create another drop. The hook now checks the removal reason before spawning the item.

![Before — A removed Warden could still drop another item. After — The drop only spawns if the Warden is still present.](../images/wardens-wake.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/32a1005a6ba7dfa2d7a8a3b0c9f865152d604e24) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/wardens-wake) · [All proposals](../../PROPOSALS.md)
