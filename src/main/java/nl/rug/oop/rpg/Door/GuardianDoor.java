package nl.rug.oop.rpg.Door;

import nl.rug.oop.rpg.Core.Player;
import nl.rug.oop.rpg.Core.Room;
import nl.rug.oop.rpg.NPC.Enemy.Enemy;
/**
 * A door that is guarded by enemies.
 */

public class GuardianDoor extends Door {

    /**
     * Constructs a new GuardianDoor with the given description.
     *
     * @param description a short description of the door
     *                    s
     */
    public GuardianDoor(String description) {
        super(description);
    }

    /**
     * Interacts with the door, checking if all enemies in the current room are defeated.
     *
     * @param player the player interacting with the door
     */
    @Override
    public void interact(Player player) {
        Room currentRoom = player.getCurrentRoom();

        // Check if player has defeated all enemies in the current room
        boolean hasEnemies = currentRoom.getNpcs().stream().anyMatch(npc -> npc instanceof Enemy);

        if (hasEnemies) {
            System.out.println("The door is blocked! You must defeat all enemies first.");
            return;
        }

        player.setCurrentRoom(destination);
    }
}