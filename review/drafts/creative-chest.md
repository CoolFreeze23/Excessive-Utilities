# Handle empty slots and invalid pulls in the Creative Chest

Automation could request an invalid slot or a nonpositive amount from the chest.

Those requests now return an empty stack. Reading or extracting the selected item leaves the template in place.

![Before — Invalid requests could reach the template. After — Invalid slots or amounts return an empty stack.](../images/creative-chest.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/579f7cc75e5abb42c25da2a7d4427cc64fbd5618) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/creative-chest) · [All proposals](../../PROPOSALS.md)
