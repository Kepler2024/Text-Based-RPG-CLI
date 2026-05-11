package nl.rug.oop.rpg.Door;

import nl.rug.oop.rpg.Core.Player;

/**
 * A door that harms the player when they interact with it.
 */
public class EvilDoor extends Door {

    /**
     * Constructs a new EvilDoor with the given description.
     * 
     * @param description a short description of the door
     */
    public EvilDoor(String description) {
        super(description);
    }


    /**
     * Interacts with the door, causing the player to take damage.
     * 
     * @param player the player interacting with the door
     */
    @Override
    public void interact(Player player) {
        player.takeDamage(20);

        System.err.println("You have been hurt by the evil door! You lose 20 HP.");

        player.setCurrentRoom(destination);
    }
}