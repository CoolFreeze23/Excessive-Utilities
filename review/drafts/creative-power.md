# Skip neighbors that can’t accept energy

The Creative Energy Source called receiveEnergy on output-only connections every tick. It now checks canReceive first. A machine with an input still gets the same offer.

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/8db0ee764f4941eae0e29c48bbc21275331aaf43) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/creative-power) · [All proposals](../../PROPOSALS.md)
