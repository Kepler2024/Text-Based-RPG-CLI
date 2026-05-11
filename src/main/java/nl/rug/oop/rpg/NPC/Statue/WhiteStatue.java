package nl.rug.oop.rpg.NPC.Statue;

import nl.rug.oop.rpg.Core.Player;

/**
 * A statue that increases the player's maximum health when interacted with.
 */
public class WhiteStatue extends Statue {
    /**
     * Constructs a new WhiteStatue with the given name, description, health, and damage.
     *
     * @param name        the name of the statue
     * @param description a short description of the statue
     * @param health      the starting health of the statue
     * @param damage      the damage the statue deals per attack
     */
    public WhiteStatue(String name, String description, int health, int damage) {
        super(name, description, health, damage);
    }

    @Override
    public void inspect() {
        System.out.println(this.getDescription());
    }

    @Override
    public void applyEffect(Player player) {
        player.setMaxHealth(player.getMaxHealth() + 20);
        player.setHealth(player.getHealth() + 20);
        System.out.println("Your maximum health has increased by 20!");
    }

}
