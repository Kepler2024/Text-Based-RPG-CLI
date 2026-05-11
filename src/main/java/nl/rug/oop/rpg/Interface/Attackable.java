package nl.rug.oop.rpg.Interface;

/**
 * Marks an entity that can engage in combat: it can attack and be attacked.
 */
public interface Attackable {
    /**
     * Returns the damage value of this entity.
     *
     * @return the entity's damage
     */
    int getDamage();

    /**
     * Returns the current health of this entity.
     *
     * @return the entity's current health
     */
    int getHealth();

    /**
     * Reduces this entity's health by the given amount.
     *
     * @param damage the amount of damage to apply
     */
    void takeDamage(int damage);

    /**
     * Returns whether this entity is still alive.
     *
     * @return true if the entity is alive, false otherwise
     */
    boolean isAlive();

    /**
     * Attacks the given target.
     *
     * @param target the attackable entity to deal damage to
     */
    void attack(Attackable target);

}
