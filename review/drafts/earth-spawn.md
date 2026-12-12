# Check the space above Cursed Earth before spawning a mob

Some spawn checks ran at the ground block instead of the spot where the mob would appear.

The checks now use the actual spawn position and test for collisions. Riders that spawn with the mob get the curse too.

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/0d31bde720cadee0ec0a1fb39de7b60dbe4eb330) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/earth-spawn) · [All proposals](../../PROPOSALS.md)
