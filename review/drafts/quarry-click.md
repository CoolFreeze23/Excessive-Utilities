# Use sided interaction results for Ender Quarry clicks

The quarry returned the same interaction result on the server and the client.

It now uses the sided result for a handled click. The status message and the boundary search still work the same way.

![Before — Both client and server returned success. After — The server now consumes the click.](../images/quarry-click.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/82bf59bfd77326aacd142aa32e41a4db7b5f03ab) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/quarry-click) · [All proposals](../../PROPOSALS.md)
