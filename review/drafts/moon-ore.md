# Let Moon Stone ore drop its nighttime loot after the first night

The loot tables checked ticks 13,000 through 23,000 against the age of the world. Once the first night passed, that window never came around again.

Both stone and deepslate variants now repeat the check every 24,000 ticks. The same hours apply each night.

![Before — The night drop check only worked on the first night. After — The same hours count every night.](../images/moon-ore.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/82ee757dd9d90198c27b87c5dfcecdd961ad65b7) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/moon-ore) · [All proposals](../../PROPOSALS.md)
