package nl.rug.oop.rpg;

import java.io.Serializable;

import lombok.Setter;

/**
 * Represents a non-player character that lives in a room.
 */
public class NPC implements Inspectable, Interactable, Serializable {

    private static final long serialVersionUID = 42L;

    /**
     * The display name of the NPC.
     */
    protected final String name;
    /**
     * A short textual description of the NPC.
     */
    private final String description;
    /**
     * The damage the NPC deals per attack.
     */
    protected int damage;
    /**
     * The current health of the NPC.
     */
    protected int health;
    /**
     * A Quest given to the player
     * -- SETTER --
     * Sets the quest this NPC will grant to the player on interaction.
     *
     * @param quest the quest to assign to this NPC
     */
    @Setter
    private Quest quest;

    /**
     * Constructs a new NPC with the given name, description, health, and damage.
     *
     * @param name        the name of the NPC
     * @param description a short description of the NPC
     * @param health      the starting health of the NPC
     * @param damage      the damage the NPC deals per attack
     */
    public NPC(String name, String description, int health, int damage) {
        this.name = name;
        this.description = description;
        this.health = health;
        this.damage = damage;

    }

    /**
     * Returns the name of the NPC.
     *
     * @return the NPC's name
     */
    public String getName() {
        return name;
    }

    /**
     * <<<<<<< HEAD
     * Prints the description of the NPC.
     */
    @Override
    public void inspect() {
        System.out.println(getDescription());
    }

    /**
     * Handles interaction between this NPC and the given player.
     * By default, the NPC simply greets the player.
     *
     * @param player the player interacting with this NPC
     */
    @Override
    public void interact(Player player) {
        System.out.println("NPC says Hello");
        if (quest != null) {
            player.addQuest(quest);
            quest = null; // A quest can only be granted once
        }
    }

    /**
     * =======
     * >>>>>>> e454c5c (refactor: remove and readd ins and int function)
     * Returns the damage value of the NPC.
     *
     * @return the NPC's damage
     */
    public int getDamage() {
        return damage;
    }

    /**
     * Returns the current health of the NPC.
     *
     * @return the NPC's current health
     */
    public int getHealth() {
        return health;
    }

    /**
     * Returns the description of the NPC.
     *
     * @return the NPC's description
     */
    public String getDescription() {
        return description;
    }

}
