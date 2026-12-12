# Apply the filter in a flat node before moving anything

The filter slot accepted a filter, but the transfer loop could still pull a stack or fluid it excluded.

Both paths now check the filter before extraction. The menu and the node also share the rule for which type of filter belongs in the slot.

![Before — An excluded stack or fluid could still move. After — The filter runs before extraction.](../images/flat-filter.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/cf5cd6a8e2f4bc02db0c4b1f075a4c680c12c886) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/flat-filter) · [All proposals](../../PROPOSALS.md)
