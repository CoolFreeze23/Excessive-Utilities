# Turn the Ender Collector model upside down when facing down

The up and down variants shared the same rotation, so you couldn't tell them apart.

The blockstate generator now flips the downward model 180 degrees. Mounting a collector on the ceiling should look right whether it's enabled or disabled.

![Before — The downward model still faced up. After — The ceiling mount flips the model 180°.](../images/collector-face.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/97d8d3caba63a0a9abd521796e5c4383b61a441a) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/collector-face) · [All proposals](../../PROPOSALS.md)
