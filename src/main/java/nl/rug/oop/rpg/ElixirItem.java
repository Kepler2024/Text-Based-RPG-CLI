package nl.rug.oop.rpg;

/**
 * A class to create the elixirs gained by the user.
 */

public class ElixirItem extends Item {

    /**
     * Constructs a new Elixir item.
     */
    public ElixirItem() {
        super("Elixir", "Heals 1HP");
    }

    /**
     * A method to let the user use the elixir gained.
     *
     * @param player is the player object
     */

    public void use(Player player) {
        player.heal(1);
        System.out.println("You used an elixir!");
    }
}
