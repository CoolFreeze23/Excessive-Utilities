# Respect unbreakable blocks when the Mechanical User left-clicks

Some left-click modes could try to break a protected or unbreakable block.

They now use the same hardness and blacklist checks before the fake player breaks anything. The inventory cleanup also runs if an interaction throws.

![Before — Some click modes tried to break unbreakable blocks. After — The Mechanical User checks hardness before breaking.](../images/user-break.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/d5b13977ef846b53e2ca3eb0836b487d7394c91d) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/user-break) · [All proposals](../../PROPOSALS.md)
