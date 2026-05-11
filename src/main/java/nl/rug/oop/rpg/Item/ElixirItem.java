package nl.rug.oop.rpg.Item;

import nl.rug.oop.rpg.Core.Player;

/**
 * A class to create the elixirs gained by the user.
 */

public class ElixirItem extends Item {
    /**
     * The amount of health this elixir restores.
     */
    private final int healAmount = 20;

    /**
     * Constructs a new Elixir item.
     */
    public ElixirItem() {
        super("Elixir", "A mysterious elixir that restores a small amount of health when used.");
    }

    /**
     * A method to let the user use the elixir gained.
     *
     * @param player is the player object
     */

    @Override
    public void use(Player player) {
        player.heal(healAmount);

        System.out.println("You healed " + healAmount + " HP and feel refreshed!");
        System.out.println("Your current health is: " + player.getHealth() + "/" + player.getMaxHealth());
    }
}
