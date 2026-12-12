# Count a successful transfer even when a creative buffer stays full

The node inferred success from how much its buffer shrank.

A creative upgrade can send resources without shrinking that buffer. Item, fluid and energy transfers now report whether the destination accepted anything, including transfers over an Ender Frequency.

![Before — An unchanged buffer looked like a failed transfer. After — The node checks what the receiver accepted.](../images/node-output.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/794f7b88ff089646749df0e074b7837440ac255d) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/node-output) · [All proposals](../../PROPOSALS.md)
