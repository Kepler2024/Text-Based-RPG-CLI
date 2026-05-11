package nl.rug.oop.rpg.Interface;

import nl.rug.oop.rpg.Core.Player;

/**
 * Marks an object the player can interact with in the game world.
 */
public interface Interactable {

    /**
     * Performs this object's interaction with the given player.
     *
     * @param player the player initiating the interaction
     */
    void interact(Player player);

}
