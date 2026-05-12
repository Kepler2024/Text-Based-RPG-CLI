package nl.rug.oop.rpg.NPC;

import lombok.Getter;
import lombok.Setter;
import nl.rug.oop.rpg.Core.Player;
import nl.rug.oop.rpg.Interface.Inspectable;
import nl.rug.oop.rpg.Interface.Interactable;
import nl.rug.oop.rpg.Quest.Quest;

import java.io.Serializable;

/**
 * Represents a non-player character that lives in a room.
 */
@Getter
@Setter
public class NPC implements Inspectable, Interactable, Serializable {

    private static final long serialVersionUID = 42L;

    /** The display name of the NPC. */
    protected final String name;
    /** A short description of the NPC. */
    private final String description;
    /** The damage the NPC deals per attack. */
    protected int damage;
    /** The current health of the NPC. */
    protected int health;
    /** The quest granted to the player on first interaction, if any. */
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
        if (quest != null) {
            player.addQuest(quest);
            quest = null; // A quest can only be granted once
        }
    }

}
