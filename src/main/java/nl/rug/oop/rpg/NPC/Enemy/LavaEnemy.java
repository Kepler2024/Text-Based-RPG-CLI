package nl.rug.oop.rpg.NPC.Enemy;

import nl.rug.oop.rpg.Interface.Attackable;

/**
 * Special enemy for the Lava Room where the environment deals damage.
 */
public class LavaEnemy extends Enemy {
    /**
     * Damage taken per turn from lava exposure.
     */
    private static final int LAVA_DAMAGE = 2;

    /**
     * Constructs a new LavaEnemy.
     *
     * @param name        the name of the enemy
     * @param description a short description of the enemy
     * @param health      the starting health of the enemy
     * @param damage      the damage the enemy deals per attack
     */
    public LavaEnemy(String name, String description, int health, int damage) {
        super(name, description, health, damage);
    }

    @Override
    public void attack(Attackable target) {
        System.out.println("\nThe " + name + " attacks you while you're exposed to the lava!");
        System.out.println("You take " + LAVA_DAMAGE + " damage from the lava!");

        target.takeDamage(LAVA_DAMAGE);

        if (target.isAlive()) {
            super.attack(target);
        }
    }

}
