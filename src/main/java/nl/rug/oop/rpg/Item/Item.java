package nl.rug.oop.rpg.Item;

import nl.rug.oop.rpg.Core.Player;
import nl.rug.oop.rpg.Interface.Inspectable;

import java.io.Serializable;

/**
 * Base class for items the player can carry and use.
 */
public abstract class Item implements Inspectable, Serializable {
    private static final long serialVersionUID = 42L;
    /**
     * A short textual description of the item.
     */
    private String description;
    /**
     * The display name of the item.
     */
    private String name;

    /**
     * Constructs a new Item with the given name and description.
     *
     * @param name        the name of the item
     * @param description a short description of the item
     */
    public Item(String name, String description) {
        this.name = name;
        this.description = description;
    }

    /**
     * Prints the description of this item to System.out.
     */
    @Override
    public void inspect() {
        System.out.println(description);
    }

    /**
     * Returns the name of this item.
     *
     * @return the item's name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the description of this item.
     *
     * @return the item's description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Uses this item, applying its effect to the given player.
     * The item should be removed from the player's inventory after use.
     *
     * @param player the player that is using this item
     */
    public abstract void use(Player player);
}
