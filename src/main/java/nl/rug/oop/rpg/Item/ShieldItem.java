package nl.rug.oop.rpg.Item;

import nl.rug.oop.rpg.Core.Player;

/**
 * A shield item that blocks the next incoming enemy attack.
 */
public class ShieldItem extends Item {
    /**
     * Constructs a new Shield item.
     */
    public ShieldItem() {
        super("Shield", "Blocks one enemy attack");
    }

    /**
     * Lets the user use the shieled gained.
     *
     * @param player the player that is using this item
     */
    @Override
    public void use(Player player) {
        player.activateShield();
        System.out.println("Shield activated");
    }
}
