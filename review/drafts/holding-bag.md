# Open the Bag of Holding with the same slots on both sides

The server opened a bag, but the client saw a regular double chest. They disagreed on which slots you could move.

The bag now sends its ID and the hand you used to its own menu. Try opening it offhand and shift-clicking the selected hotbar slot. That slot should be usable while the bag stays put.

![Before — The client treated the bag as a double chest. After — Both sides use the bag’s own menu and slots.](../images/holding-bag.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/a0aedfe5822b7d5b592975b0baba23236945be8f) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/holding-bag) · [All proposals](../../PROPOSALS.md)
