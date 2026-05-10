package nl.rug.oop.rpg;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Represents the player character controlled by the user.
 */
public class Player implements Attackable, Serializable {
    private static final long serialVersionUID = 42L;
    /**
     * The display name of the player.
     * -- GETTER --
     * Returns the name of the player.
     *
     */
    @Getter
    private final String name;
    /**
     * The base damage the player deals per attack.
     */
    private int damage;
    /**
     * The maximum health of the player.
     * -- GETTER --
     * Returns the maximum health of the player.
     *
     */
    private int maxHealth;
    /**
     * The room the player is currently in.
     * -- SETTER --
     * Sets the room the player is currently in.
     * <p>
     * <p>
     * -- GETTER --
     * Returns the room the player is currently in.
     *
     */
    @Getter
    @Setter
    private Room currentRoom;
    /**
     * The current health of the player.
     */
    private int health;
    /**
     * The items the player is carrying.
     */
    @Getter
    private ArrayList<Item> inventory = new ArrayList<>();
    /**
     * Whether the player has an active shield blocking the next hit.
     */
    private boolean shieldActive = false;

    /**
     * -- GETTER --
     * Returns the quests the player need to complete.
     */
    @Getter
    private ArrayList<Quest> quests = new ArrayList<>();

    /**
     * Constructs a new Player with the given name, health, and damage.
     *
     * @param name   the name of the player
     * @param health the starting health of the player
     * @param damage the damage the player deals per attack
     */
    public Player(String name, int health, int damage) {
        this.name = name;
        this.health = health;
        this.maxHealth = health;
        this.damage = damage;
    }

    /**
     * Returns the current health of the player.
     *
     * @return the player's current health
     */
    @Override
    public int getHealth() {
        return health;
    }

    /**
     * Sets the player's current health.
     *
     * @param health the new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }

    /**
     * Returns the maximum health of the player.
     *
     * @return the player's maximum health
     */
    public int getMaxHealth() {
        return maxHealth;
    }

    /**
     * Sets the player's maximum health.
     *
     * @param maxHealth the new maximum health value
     */
    public void setMaxHealth(int maxHealth) {
        this.maxHealth = maxHealth;
    }

    /**
     * Returns the damage value of the player.
     *
     * @return the player's damage
     */
    @Override
    public int getDamage() {
        return damage;
    }

    /**
     * Sets the player's damage value.
     *
     * @param damage the new damage value
     */
    public void setDamage(int damage) {
        this.damage = damage;
    }

    /**
     * Reduces the player's health by the given damage amount.
     * If a shield is active, the attack is blocked instead and the shield is
     * deactivated.
     * Health cannot drop below 0.
     *
     * @param damage the amount of damage to apply
     */
    @Override
    public void takeDamage(int damage) {
        if (shieldActive) {
            System.out.println("Shield blocked the attack!");
            shieldActive = false;
            return;
        }
        health -= damage;

        if (health < 0) {
            health = 0;
        }

        System.out.println("You have " + health + " health remaining.");
    }

    /**
     * Returns whether the player is still alive.
     *
     * @return true if the player's health is above 0, false otherwise
     */
    @Override
    public boolean isAlive() {
        return health > 0;
    }

    /**
     * Adds an item to the player's inventory and prints a message to System.out.
     *
     * @param item the item to add
     */
    public void addItem(Item item) {
        inventory.add(item);
        System.out.println("You received: " + item.getName());
    }

    /**
     * Prints the contents of the player's inventory to System.out.
     */
    public void showInventory() {
        System.out.println("Inventory: ");
        for (int i = 0; i < inventory.size(); i++) {
            System.out.println("(" + i + ")" + inventory.get(i).getName());
        }
    }

    /**
     * Heals the player by the given amount and prints a message to System.out.
     *
     * @param amount the amount of health to restore
     */
    public void heal(int amount) {
        health += amount;

        if (health > maxHealth) {
            health = maxHealth;
        }
    }

    /**
     * Attacks the given target, dealing damage scaled by the current difficulty
     * multiplier.
     *
     * @param target the attackable entity to deal damage to
     */
    @Override
    public void attack(Attackable target) {
        // Will include other multipliers in the future
        int finalDamage = (int) (damage);
        System.out.println("You dealt " + finalDamage + " damage.");
        target.takeDamage(finalDamage);
    }

    /**
     * Searches the player's inventory for a Shield item.
     *
     * @return the ShieldItem if found, or null if the player has no shield
     */
    public Item getShield() {
        for (Item item : inventory) {
            if (item instanceof ShieldItem) {
                return item;
            }
        }
        return null;
    }

    /**
     * Activates the player's shield, causing the next incoming attack to be
     * blocked.
     */
    public void activateShield() {
        shieldActive = true;
    }

    /**
     * Adds a quest to the player's quest list.
     *
     * @param quest the quest to add
     */
    public void addQuest(Quest quest) {
        quests.add(quest);
        System.out.println("New quest added: " + quest.getName());
    }
}
