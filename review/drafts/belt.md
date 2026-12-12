# Check headroom before a conveyor lifts an entity

A step up could shove a mob into the ceiling.

The belt now checks the entity’s whole bounding box at the new height first. Try the same step with a low ceiling and then with the ceiling removed.

![Before — A step up could push a mob into the ceiling. After — The belt checks for headroom before lifting.](../images/belt.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/cf84cdb87def0bb9f86c4566ff907fdf2abb32b8) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/belt) · [All proposals](../../PROPOSALS.md)
