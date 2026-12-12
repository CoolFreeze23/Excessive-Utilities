# Keep filter toggles in sync when editing from the offhand

Changing a filter setting could leave the button showing its previous state, especially with the filter in your offhand.

The item and fluid menus now sync the flags through menu data. Fluid filters can also go inside other fluid filters, and both menus reject the filter you're currently editing.

![Before — An offhand toggle could show the old value. After — Menu data keeps the button and filter in sync.](../images/filter-menu.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/bebed5fb81ceed06cc2813605820bb2b9a2714db) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/filter-menu) · [All proposals](../../PROPOSALS.md)
