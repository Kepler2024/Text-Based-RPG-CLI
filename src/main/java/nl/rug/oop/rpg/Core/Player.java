package nl.rug.oop.rpg.Core;

import lombok.Getter;
import lombok.Setter;
import nl.rug.oop.rpg.Interface.Attackable;
import nl.rug.oop.rpg.Item.Item;
import nl.rug.oop.rpg.Quest.Quest;
import java.util.Random;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Represents the player character controlled by the user.
 */
@Getter
@Setter
public class Player implements Attackable, Serializable {
    private static final long serialVersionUID = 42L;

    /** The display name of the player. */
    private final String name;
    /** Base damage the player deals per attack (modified by equipped weapon). */
    private int damage;
    /** The maximum health of the player. */
    private int maxHealth;
    /** The room the player is currently in. */
    private Room currentRoom;
    /** Current health of the player; cannot drop below 0. */
    private int health;

    /** True while the player is in defend stance (next hit is halved). */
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

    /** The quests the player still needs to complete. */
    private ArrayList<Quest> quests = new ArrayList<>();
    /** RNG used to roll crit / miss for attacks. */
    private final Random RANDOM = new Random();
    /** Probability (0..1) of landing a critical hit on an attack. */
    private double criticalChance = 0.1;
    /** Multiplier applied to damage on a critical hit. */
    private double criticalMultiplier = 1.5;
    /** Probability (0..1) that a light attack misses. */
    private double missChanceLight = 0.05;
    /** Probability (0..1) that a heavy attack misses. */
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
        if (defending) {
            damage /= 2;
            System.out.println("You defended against the attack, reducing damage to " + damage + "!");
            defending = false;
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

    /**
     * Rolls a single attack: checks for miss, computes a randomized damage value within
     * the given variance, and applies a crit multiplier on a successful crit roll.
     *
     * @param criticalChance probability (0..1) of a critical hit
     * @param missChance     probability (0..1) of missing entirely
     * @param variance       fractional damage spread (e.g. 0.1 = ±10%)
     * @param mult           damage multiplier for this attack type (e.g. 0.7 light, 1.5 heavy)
     * @return the resulting attack outcome
     */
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

    /**
     * Prints a human-readable message for the given attack result.
     *
     * @param r the attack outcome to describe
     */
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

    /**
     * Enters defend stance: heals a small amount of health and halves the next incoming hit.
     */
    public void defend() {
        this.defending = true;
        System.out.println("You raised your guard and catch your breath...");
        int healAmount = (int) (this.maxHealth * 0.1);
        this.heal(healAmount);
    }
}
