# Check Magmatic Generator inputs against loaded fuel recipes

The fluid input could accept something the generator couldn’t burn.

It now checks the loaded Magmatic recipes, including fluids a pack adds, and rejects ordinary item inputs. Try a tank with lava and one with an unrelated fluid.

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/cf69a1ccd2a3b71c00c3b15a0057532200693220) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/magmatic) · [All proposals](../../PROPOSALS.md)
