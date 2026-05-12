package nl.rug.oop.rpg.Item;

import nl.rug.oop.rpg.Core.Player;

/**
 * A weapon that can be found in chests and used to upgrade the player's damage.
 */
public class Weapon extends Item {
    /**
     * The damage value of this weapon.
     */
    private final int weaponDamage;

    /**
     * Constructs a new Weapon with the given name, description, and damage.
     *
     * @param name          the name of the weapon
     * @param description   a description of the weapon
     * @param weaponDamage  the damage this weapon deals
     */
    public Weapon(String name, String description, int weaponDamage) {
        super(name, description);
        this.weaponDamage = weaponDamage;
    }

    /**
     * Swaps this weapon with the player's current weapon.
     *
     * @param player the player using this weapon
     */
    @Override
    public void use(Player player) {
        player.swapWeapon(weaponDamage);
        System.out.println("You equipped: " + getName());
    }

    /**
     * Returns the damage value of this weapon.
     *
     * @return the weapon damage
     */
    public int getWeaponDamage() {
        return weaponDamage;
    }
}
