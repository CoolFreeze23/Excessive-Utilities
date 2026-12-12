# Print one Portable Scanner readout per mob

Scanning a mob could fill chat with two copies of its data. Entity scans now follow the block scanner's lead and print from the server only.

If the regular save call declines to write the entity, the scanner falls back to reading its data without the ID.

![Before — Scanning a mob could print its data twice. After — Only the server sends the scan to chat.](../images/scanner.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/239c9f1c6cbc90a56d1a12262b2ef9cc8824a823) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/scanner) · [All proposals](../../PROPOSALS.md)
