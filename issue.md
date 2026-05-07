# Bugs to fix:

- All mvn checks

- Gameplay:

- [x] When input non-digit character, the game will crash. (e.g. "a", "!", etc.) --Game
- [x] When "Looking for a way out", Door.inspect() is not used. --Game
- [ x] When "Looking for company", NPC.inspect() is not used. --Game
- [ ] When input non-digit character, the combat will crash. --Enemy

- Combat:
- [ ] The multiplyer actually weakens player's attack when setting to easy mode. I think the multiplyer should only affect the enemy's attack. --Player
- [ ] There are "attack" and "attackEnemy", totally 2 attacking methods in Player class, one is with multilyer and one is with shield, the latter is not used at all, should be combined. --Player, Enemy.interact()

- Inventory:
- [ ] When using Elixir, the orders of the instruction are incorrect, should "Use" first and then Heal.
- [ ] When using Elixir, there are duplicate instructions informing the healed HP.
