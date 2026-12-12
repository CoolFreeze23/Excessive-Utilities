# Don’t load a blank mimic into Creative Harvest

An unset mimic used to be read as a block state when the save had no mimic data.

The loader now checks for the compound first. Setting a mimic also reports the interaction on the correct side, so the client and server agree on the click.

![Before — Loading assumed the mimic tag existed. After — The loader checks the tag before reading it.](../images/creative-harvest.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/0cc19339188f0e92ba1de6f0fa9f9fedac949e06) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/creative-harvest) · [All proposals](../../PROPOSALS.md)
