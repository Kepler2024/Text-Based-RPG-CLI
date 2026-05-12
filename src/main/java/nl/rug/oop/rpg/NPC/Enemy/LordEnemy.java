package nl.rug.oop.rpg.NPC.Enemy;

import nl.rug.oop.rpg.Interface.Attackable;

import java.util.Random;

/**
 * Represents a powerful enemy with a chance to enter a furious state, allowing for multiple consecutive attacks.
 */
public class LordEnemy extends Enemy {
    /**
     * The maximum number of consecutive attacks the Lord can perform in a fury state.
     */
    private static final int MAX_FURY_COUNT = 3;
    /**
     * The chance (as a decimal) that the Lord enters a fury state on attack.
     */
    private static final double FURY_CHANCE = 0.67;
    /**
     * The chance (as a decimal) that the Lord will continue its fury state after each attack.
     */
    private static final double FURY_CONSECUTIVE_CHANCE = 0.40;

    /**
     * A random number generator for determining fury state chances.
     */
    private final Random random = new Random();

    /**
     * Constructs a new LordEnemy with the given name, description, health, and damage.
     *
     * @param name        the name of the LordEnemy
     * @param description a short description of the LordEnemy
     * @param health      the health of the LordEnemy
     * @param damage      the damage of the LordEnemy
     */
    public LordEnemy(String name, String description, int health, int damage) {
        super(name, description, health, damage);
    }

    /**
     * Attacks the given target, with a chance to enter a fury state for multiple attacks.
     *
     * @param target the attackable entity to deal damage to
     */
    @Override
    public void attack(Attackable target) {

        // Check if fury starts
        if (random.nextDouble() < FURY_CHANCE) {

            System.out.println("\nThe Evil Lord enters a furious state!");

            int furyCount = 0;

            while (furyCount < MAX_FURY_COUNT && target.isAlive()) {

                super.attack(target);
                furyCount++;

                if (furyCount >= MAX_FURY_COUNT || !target.isAlive()) {
                    break;
                }

                if (random.nextDouble() >= FURY_CONSECUTIVE_CHANCE) {
                    System.out.println("The Evil Lord's fury subsides." + "(Combo: " + furyCount + ")");
                    break;
                }
            }

        } else {
            super.attack(target);
        }
    }
}