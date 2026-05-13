package nl.rug.oop.rpg.NPC.Enemy;

import nl.rug.oop.rpg.Interface.Attackable;
import java.util.Random;
import nl.rug.oop.rpg.Core.*;
import nl.rug.oop.rpg.NPC.NPC;

/**
 * Represents a hostile NPC the player can fight.
 */
public class Enemy extends NPC implements Attackable {

    /** Probability (0..1) that this enemy's attack misses. */
    private double missChance = 0.1;
    /** Probability (0..1) of landing a critical hit. */
    private double criticalChance = 0.1;
    /** Multiplier applied to damage on a critical hit. */
    private double criticalMultiplier = 1.5;
    /** RNG used to roll crit / miss for attacks. */
    private final Random RANDOM = new Random();

    /**
     * Constructs a new Enemy with the given name, description, health, and damage.
     *
     * @param name        the name of the enemy
     * @param description a short description of the enemy
     * @param health      the starting health of the enemy
     * @param damage      the damage the enemy deals per attack
     */
    public Enemy(String name, String description, int health, int damage) {
        super(name, description, health, damage);
    }

    /**
     * Reduces the enemy's health by the given amount, clamping it at zero.
     *
     * @param damage the amount of damage to apply
     */
    @Override
    public void takeDamage(int damage) {
        health -= damage;

        if (health < 0) {
            health = 0;
        }

        System.out.println(name + " has " + health + " health remaining.");
    }

    @Override
    public void inspect() {
        System.out.println(this.getDescription());
    }

    /**
     * Rolls a single attack: checks for miss, computes a randomized damage value within
     * the given variance, applies the difficulty multiplier, and applies a crit on a successful crit roll.
     *
     * @param criticalChance probability (0..1) of a critical hit
     * @param missChance     probability (0..1) of missing entirely
     * @param variance       fractional damage spread (e.g. 0.1 = ±10%)
     * @param mult           damage multiplier for this attack type
     * @return the resulting attack outcome
     */
    private AttackResult calculateAttack(double criticalChance, double missChance, double variance, float mult) {

        if (RANDOM.nextDouble() < missChance) {
            return new AttackResult(0, true, false);
        }
        double baseDamage = damage * mult * Settings.getInstance().getDifficultyMultiplier();
        double lowerBound = baseDamage * (1 - variance);
        double upperBound = baseDamage * (1 + variance);
        int finalDamage = (int) (lowerBound + (upperBound - lowerBound) * RANDOM.nextDouble());

        if (RANDOM.nextDouble() < criticalChance) {
            finalDamage = (int) (finalDamage * this.criticalMultiplier);
            return new AttackResult(finalDamage, false, true);
        } else {
            return new AttackResult(finalDamage, false, false);
        }
    }

    /**
     * Prints a human-readable message for this enemy's attack result.
     *
     * @param r the attack outcome to describe
     */
    private void printAttackResult(AttackResult r) {
        if (r.isMissed()) {
            System.out.println("missed!");
        } else if (r.isCritical()) {
            System.out.println("CRIT! " + this.name + " dealt " + r.getDamage() + " damage.");
        } else {
            System.out.println(this.name + " dealt " + r.getDamage() + " damage.");
        }
    }

    /**
     * Attacks the given target, dealing damage scaled by the current difficulty multiplier.
     *
     * @param target the attackable entity to deal damage to
     */
    public void attack(Attackable target) {
        AttackResult r = calculateAttack(criticalChance, missChance, 0.1, 1.0f);
        printAttackResult(r);
        if (!r.isMissed()) {
            target.takeDamage(r.getDamage());
        }
    }

    /**
     * Returns whether the enemy is still alive.
     *
     * @return true if the enemy's health is above 0, false otherwise
     */
    @Override
    public boolean isAlive() {
        return health > 0;
    }

    /**
     * Runs the combat loop between this enemy and the given player.
     *
     * @param player the player engaging this enemy
     */
    @Override
    public void interact(Player player) {
        Battle battle = new Battle(player, this);
        battle.start();
    }
}
