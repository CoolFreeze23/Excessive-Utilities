# Avoid creating curse data just to check a mob

Reading the curse flag used to create an attachment even on ordinary mobs.

The check now reads existing data, and clearing a curse removes the attachment. Applying the same curse again replaces its modifiers without adding another copy.

![Before — Reading a mob’s curse could create new data. After — The check reads only existing curse data.](../images/curse.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/6c66bdb96a59c514f698d87a396d06cdd34a04a8) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/curse) · [All proposals](../../PROPOSALS.md)
