# Keep an Ender Porcupine from forwarding a request back into itself

Two linked Porcupines could send an inventory, tank or energy request around in a loop.

Each forwarded call now has a guard that clears even if the target throws. The cached target is invalidated when the offset changes, so the next call goes to the new block.

![Before — Linked Porcupines could pass a request in circles. After — A Porcupine stops a request that loops back.](../images/porcupine.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/746e03413fb2f7412dabce82945a9dd11e09f9ae) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/porcupine) · [All proposals](../../PROPOSALS.md)
