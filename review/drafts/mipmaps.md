# Keep the unused Kikoku sheath out of the block atlas

One unused 18 by 87 pixel sprite was enough to drop the entire atlas to mip level zero.

The atlas filter now skips just the Kikoku sheath. The texture stays in the resources, and other sprites can use the configured mipmap level.

![Before — One unused sprite could disable mipmaps for the atlas. After — The atlas skips just the Kikoku sheath.](../images/mipmaps.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/fcac29f49718b703b200c657b76cb7fe125b59cb) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/mipmaps) · [All proposals](../../PROPOSALS.md)
