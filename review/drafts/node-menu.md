# Handle transfer nodes disappearing while their menus open

Breaking a fluid or flat node just as someone opened it could crash the client. Missing targets now invalidate the menu, and the fluid display can draw an empty tank in the meantime.

The menus also check filter types and reject duplicate frequency or conflicting search upgrades before the server has to correct the slot.

![Before — Opening a missing node could crash the client. After — The menu closes if its node is gone.](../images/node-menu.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/d9ae4788bf6d649234463a270b7c0dc874b4775b) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/node-menu) · [All proposals](../../PROPOSALS.md)

This builds on [flat-filter](flat-filter.md).
