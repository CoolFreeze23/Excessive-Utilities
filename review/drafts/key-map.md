# Protect the shared jump key map in singleplayer

In singleplayer the client and integrated server can touch the same map of players holding jump. The old weak map allowed those reads and writes to race.

The map now synchronizes access and still lets old player references be collected.

![Before — Two threads could race on the same player map. After — The shared map synchronizes access.](../images/key-map.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/0a82fc2210c1412b14f8498df724320134952104) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/key-map) · [All proposals](../../PROPOSALS.md)
