package nl.rug.oop.rpg;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Represents the player character controlled by the user.
 */
public class Player implements Attackable {
    /** The display name of the player. */
    private final String name;
    /** The base damage the player deals per attack. */
    private final int damage;
    /** The room the player is currently in. */
    private Room currentRoom;
    /** The current health of the player. */
    private int health;
    /** The items the player is carrying. */
    private ArrayList<Item> inventory = new ArrayList<>();
    /** Whether the player has an active shield blocking the next hit. */
    private boolean shieldActive = false;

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
        this.damage = damage;
    }

    /**
     * Returns the name of the player.
     *
     * @return the player's name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the room the player is currently in.
     *
     * @return the player's current room
     */
    public Room getCurrentRoom() {
        return currentRoom;
    }

    /**
     * Sets the room the player is currently in.
     *
     * @param room the room to move the player to
     */
    public void setCurrentRoom(Room room) {
        this.currentRoom = room;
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
     * Returns the damage value of the player.
     *
     * @return the player's damage
     */
    @Override
    public int getDamage() {
        return damage;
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
        System.out.println("You gained " + amount + " health!");
    }

    /**
     * Attacks the given target, dealing damage scaled by the current difficulty
     * multiplier.
     *
     * @param target the attackable entity to deal damage to
     */
    @Override
    public void attack(Attackable target) {
        float totalMultiplier = Settings.getDifficultyMultiplier();
        int finalDamage = (int) (damage * totalMultiplier);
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
            if (item.getName().equals("Shield")) {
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
     * Returns the player's inventory.
     *
     * @return the list of items in the player's inventory
     */
    public ArrayList<Item> getInventory() {
        return inventory;
    }

    /**
     * Attacks the given enemy, then allows the player to optionally use a shield
     * before the enemy Hit back. Handles the full single-turn combat exchange.
     *
     * @param enemy the enemy to attack
     */
    @SuppressWarnings("resource")
    public void attackEnemy(Enemy enemy) {
        Scanner scanner = new Scanner(System.in);
        attack(enemy);

        if (!enemy.isAlive()) {
            System.out.println("You have defeated " + enemy.getName() + "!");
            heal(1);
            addItem(new ElixirItem());
            return;
        }

        Item shield = getShield();
        if (shield != null) {
            System.out.println("Do you want to use a shield? (yes/no)");
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("yes")) {
                shield.use(this);
                inventory.remove(shield);
            }
        }

        enemy.attack(this);

        if (!isAlive()) {
            System.out.println("You have been defeated by " + enemy.getName() + "!");
        }
    }
}
