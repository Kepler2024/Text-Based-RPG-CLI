package nl.rug.oop.rpg.Core;

import java.io.Serializable;
import java.util.ArrayList;

import lombok.Getter;
import lombok.Setter;
import nl.rug.oop.rpg.Interface.Attackable;
import nl.rug.oop.rpg.Item.Item;
import nl.rug.oop.rpg.Item.ShieldItem;
import nl.rug.oop.rpg.Quest.Quest;
import java.util.Random;

/**
 * Represents the player character controlled by the user.
 */
@Getter
@Setter
public class Player implements Attackable, Serializable {
    private static final long serialVersionUID = 42L;

    private final String name;
    private int damage;
    private int maxHealth;
    private Room currentRoom;
    private int health;

    private boolean defending = false;

    /**
     * The items the player is carrying.
     */
    @Getter
    private ArrayList<Item> inventory = new ArrayList<Item>();
    /**
     * Whether the player has an active shield blocking the next hit.
     */
    private boolean shieldActive = false;

    private ArrayList<Quest> quests = new ArrayList<>();
    private final Random RANDOM = new Random();
    private double criticalChance = 0.1;
    private double criticalMultiplier = 1.5;
    private double missChanceLight = 0.05;
    private double missChanceHeavy = 0.25;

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
        System.out.println("You gained " + amount + " health!");
    }

    private AttackResult calculateAttack(double criticalChance, double missChance, double variance, float mult) {

        if (RANDOM.nextDouble() < missChance) {
            return new AttackResult(0, true, false);
        }
        double baseDamage = damage * mult;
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

    private void printAttackResult(AttackResult r) {
        if (r.isMissed()) {
            System.out.println("missed!");
        } else if (r.isCritical()) {
            System.out.println("CRIT! You dealt " + r.getDamage() + " damage.");
        } else {
            System.out.println("You dealt " + r.getDamage() + " damage.");
        }
    }

    /**
     * Attacks the given target, dealing damage scaled by the current difficulty
     * multiplier.
     *
     * @param target the attackable entity to deal damage to
     */
    public void attackLight(Attackable target) {
        AttackResult r = calculateAttack(criticalChance, missChanceLight, 0.1, 0.7f);
        printAttackResult(r);
        if (!r.isMissed()) {
            target.takeDamage(r.getDamage());
        }
    }

    /**
     * Attacks the given target Heavily, dealing damage scaled by the current
     * difficulty
     * multiplier.
     *
     * @param target the attackable entity to deal damage to
     */
    public void attackHeavy(Attackable target) {
        AttackResult r = calculateAttack(criticalChance, missChanceHeavy, 0.2, 1.5f);
        printAttackResult(r);
        if (!r.isMissed()) {
            target.takeDamage(r.getDamage());
        }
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

    /**
     * Returns the class name of the player.
     *
     * @return the player's class name
     */
    public String getClassName() {
        return "Player";
    }

    /**
     * Returns a description of the player's class.
     *
     * @return the player's class description
     */
    public String getClassDescription() {
        return "Standard Player";
    }

    /**
     * Swaps the player's weapon, changing their damage value.
     *
     * @param newDamage the new damage value
     */
    public void swapWeapon(int newDamage) {
        System.out.println("You swap your weapon! Damage increased from " + 
                damage + " to " + newDamage);
        this.damage = newDamage;
    }
}
