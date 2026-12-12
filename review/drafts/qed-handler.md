# Expose the QED inventory to item pipes

The QED had an item handler but never registered it for neighboring blocks.

This connects that handler to the item capability. A pipe can now use the QED’s existing slot rules without opening its menu.

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/e70bcdf6bc719eaa7bc722350bf279d555fef3a4) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/qed-handler) · [All proposals](../../PROPOSALS.md)
