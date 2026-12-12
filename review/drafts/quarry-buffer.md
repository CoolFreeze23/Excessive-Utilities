# Keep the drops a neighboring inventory refuses

An inventory can promise space for ten ingots and take only three.

The quarry used to remove all ten. Both quarries now subtract the amount that actually went in, leaving the other seven in the buffer for the next attempt.

![Before — The quarry could remove more than a chest accepted. After — The buffer keeps anything the chest refuses.](../images/quarry-buffer.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/05eba37b2c50538dd5b77a4b4461cfc5657b4af4) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/quarry-buffer) · [All proposals](../../PROPOSALS.md)
