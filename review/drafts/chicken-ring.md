# Make the Chicken Wing Ring catch falls reliably on servers

The server could miss a fall because it was checking the wrong movement value. It now uses the player's reported movement and skips players who are already flying.

Carrying a spare ring should only drain one per tick. Slow recharge settings also work now, even when a single tick restores less than one charge.

![Before — The server could miss a fall. After — The ring checks the player’s reported motion.](../images/chicken-ring.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/0b2833a57585784762f5bdd34c964d23e82beec1) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/chicken-ring) · [All proposals](../../PROPOSALS.md)
