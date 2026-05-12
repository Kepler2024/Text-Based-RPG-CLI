package nl.rug.oop.rpg.NPC.Statue;

import nl.rug.oop.rpg.Core.Player;
import nl.rug.oop.rpg.NPC.NPC;

/**
 * Abstract base class for statues that bestow an effect on the player when
 * interacted with.
 */
public abstract class Statue extends NPC {
    /** True once this statue has been triggered; further interactions are ignored. */
    protected boolean used = false;

    /**
     * Constructs a new Statue with the given name, description, health, and damage.
     *
     * @param name        the name of the statue
     * @param description a short description of the statue
     * @param health      the starting health of the statue
     * @param damage      the damage the statue deals per attack
     */
    public Statue(String name, String description, int health, int damage) {
        super(name, description, health, damage);
    }

    /**
     * Applies this statue's specific effect to the given player.
     *
     * @param player the player receiving the effect
     */
    public abstract void applyEffect(Player player);

    /**
     * Triggers the statue's effect on the given player.
     *
     * @param player the player interacting with the statue
     */
    @Override
    public void interact(Player player) {
        if (used) {
            System.out.println("You touched again, but nothing happened.");
        } else {
            System.out.println("You touched the statue and felt a mysterious force.");
            applyEffect(player);
            used = true;
        }
    }
}
