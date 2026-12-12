# Reset the jump key on disconnect

Leave a server while holding jump and the client can still think it already sent that key press when you reconnect.

Clearing the saved key state on logout lets the first press in the next session reach the server again.

![Before — A held key could look pressed after reconnecting. After — Logout clears the last recorded key state.](../images/key-reset.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/9441c10aeb831315a848d78233571978e790dd60) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/key-reset) · [All proposals](../../PROPOSALS.md)
