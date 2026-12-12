# Stop transfer nodes using a broken pipe route

Breaking a middle pipe or blocking a face could leave a node sending through the old path.

The search now rechecks the route after a connection change or chunk unload. An invalid path sends the search back to the node before another transfer.

![Before — A node could still send through a broken pipe. After — The node checks the route before sending again.](../images/route.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/ac9290a9c71490f7a2479cb73456a714caf0f39a) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/route) · [All proposals](../../PROPOSALS.md)
