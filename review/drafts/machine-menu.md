# Reject invalid machine slot clicks on the client

The client let you put items in slots the server would immediately reject, making them jump back into your inventory.

Machine menus now check their output, upgrade, book and filter slots locally. Try putting a regular block in a Crusher upgrade slot or a book in the Quantum Quarry's marker slot.

![Before — Invalid items could jump back out of upgrade slots. After — The menu rejects those items before they go in.](../images/machine-menu.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/9fc1374442b0542b09ae29228ff3a0a0955ea9c8) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/machine-menu) · [All proposals](../../PROPOSALS.md)
