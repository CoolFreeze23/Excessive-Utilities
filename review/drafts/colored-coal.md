# Look up colored coal fuels without walking every color

The burn-time event went through every colored coal block even for unrelated items.

It now builds the item set once and checks membership. Each matching block still burns for 16,000 ticks.

![Before — Each lookup walked the list of colors. After — One set lookup checks for a matching block.](../images/colored-coal.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/deb3ead90641e747fb34ac85486ddb7fbf5de232) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/colored-coal) · [All proposals](../../PROPOSALS.md)
