package nl.rug.oop.rpg.NPC;

import nl.rug.oop.rpg.Core.Battle;
import nl.rug.oop.rpg.Core.Player;
import nl.rug.oop.rpg.Core.Settings;
import nl.rug.oop.rpg.Interface.Attackable;

/**
 * Represents a hostile NPC the player can fight.
 */
public class Enemy extends NPC implements Attackable {

    private double missChance = 0.1; // 10% chance to miss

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
     * Attacks the given target, dealing damage scaled by the difficulty multiplier.
     *
     * @param target the attackable entity to deal damage to
     */
    public void attack(Attackable target) {
        float totalMultiplier = Settings.getInstance().getDifficultyMultiplier();

        int finalDamage = (int) (damage * totalMultiplier);

        System.out.println(name + " dealt " + finalDamage + " damage.");

        target.takeDamage(finalDamage);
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
