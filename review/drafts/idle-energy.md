# Save FE changes while a machine is idle

Charging an idle Crusher, Enchanter or Quantum Quarry could leave the chunk marked as already saved.

The energy port now flags real transfers in either direction. Simulated requests and zero FE transfers leave the save flag alone.

![Before — Charging did not schedule a save. After — The transfer marked the block for saving.](../images/idle-energy.png)

*I used Gemini and Codex for the code and write-up.*

[Diff](https://github.com/CoolFreeze23/Excessive-Utilities/commit/38191277851423041baf3a388a918b3e87923c05) · [Branch](https://github.com/CoolFreeze23/Excessive-Utilities/tree/proposal/idle-energy) · [All proposals](../../PROPOSALS.md)
