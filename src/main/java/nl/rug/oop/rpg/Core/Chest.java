package nl.rug.oop.rpg.Core;

import java.io.Serializable;

import nl.rug.oop.rpg.Interface.Interactable;
import nl.rug.oop.rpg.Item.Weapon;

/**
 * Represents a treasure chest containing a weapon.
 */
public class Chest implements Interactable, Serializable {
    private static final long serialVersionUID = 42L;

    /**
     * The weapon contained in this chest.
     */
    private Weapon weapon;

    /**
     * Whether this chest has been opened.
     */
    private boolean opened = false;

    /**
     * Constructs a new Chest with the given weapon.
     *
     * @param weapon the weapon in this chest
     */
    public Chest(Weapon weapon) {
        this.weapon = weapon;
    }

    /**
     * Opens the chest and allows the player to take the weapon.
     *
     * @param player the player opening this chest
     */
    @Override
    public void interact(Player player) {
        if (opened) {
            System.out.println("The chest is already empty.");
            return;
        }
        System.out.println("You found a chest! Inside is: " + weapon.getName());
        System.out.println("Description: " + weapon.getName() + " (Damage: " + weapon.getWeaponDamage() + ")");
        opened = true;
    }

    /**
     * Returns the weapon in this chest.
     *
     * @return the weapon
     */
    public Weapon getWeapon() {
        return weapon;
    }

    /**
     * Checks if the chest has been opened.
     *
     * @return true if opened, false otherwise
     */
    public boolean isOpened() {
        return opened;
    }
}
