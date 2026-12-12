# Start at the first Ender Quarry block and resume long scans safely

Starting a scan could skip the first block inside the boundary. The quarry now checks it first, limits the search to 4,096 positions per tick and resumes at the first unchecked position.

The scan reuses the upgrade and tool data. It only awards drops and spends FE when the block actually changes.

![Before — A scan could skip the first block in the boundary. After — The quarry checks the first block before moving on.](../images/quarry-mining.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/9afa98b38bf1a51110e209d7a4d756d6da7ccf15) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/quarry-mining) · [All proposals](../../PROPOSALS.md)

This builds on [quarry-replacement](quarry-replacement.md).
