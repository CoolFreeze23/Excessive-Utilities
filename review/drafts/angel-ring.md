# Keep Angel Ring wings and flight in sync when swapping rings

With two rings equipped, taking one off could clear the wings for both. The renderer now draws the first visible pair, including cosmetic slots, and the server checks what's left equipped.

Losing the ring's flight bonus should also let you keep flying if another source still grants flight.

![Before — Removing the ring could disable other flight. After — Other sources of flight still work.](../images/angel-ring.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/13546cf154c79beb9f7808f4f4c4cdc96ac938c1) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/angel-ring) · [All proposals](../../PROPOSALS.md)

This builds on [gp-format](gp-format.md).
