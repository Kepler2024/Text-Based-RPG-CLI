package nl.rug.oop.rpg.NPC.Statue;

import nl.rug.oop.rpg.Core.Player;

/**
 * A statue that increases the player's attack damage when interacted with.
 */
public class RedStatue extends Statue {
    /**
     * Constructs a new RedStatue with the given name, description, health, and damage.
     *
     * @param name        the name of the statue
     * @param description a short description of the statue
     * @param health      the starting health of the statue
     * @param damage      the damage the statue deals per attack
     */
    public RedStatue(String name, String description, int health, int damage) {
        super(name, description, health, damage);
    }

    @Override
    public void inspect() {
        System.out.println(this.getDescription());
    }

    @Override
    public void applyEffect(Player player) {
        player.setDamage(player.getDamage() + 5);
        System.out.println("Your damage has increased by 5!");
    }

}
