package nl.rug.oop.rpg;

import java.util.ArrayList;

public abstract class Item implements Inspectable {
    private String description;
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