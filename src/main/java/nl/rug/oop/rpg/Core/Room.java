package nl.rug.oop.rpg.Core;

import java.io.Serializable;
import java.util.ArrayList;

import lombok.Getter;
import nl.rug.oop.rpg.Door.Door;
import nl.rug.oop.rpg.Interface.Inspectable;
import nl.rug.oop.rpg.NPC.Enemy.Enemy;
import nl.rug.oop.rpg.NPC.NPC;

/**
 * Represents a room in the game world that may contain doors and NPCs.
 */
public class Room implements Inspectable, Serializable {

    /**
     * Serial version UID for serialization.
     */
    private static final long serialVersionUID = 42L;

    /**
     * A short textual description of the room.
     */
    private String description;

    /**
     * The list of doors that lead out of this room.
     */
    private ArrayList<Door> doors;

    /**
     * The list of NPCs currently present in this room.
     */
    @Getter
    private ArrayList<NPC> npcs = new ArrayList<NPC>();

    /**
     * The chest in this room (if any).
     */
    @Getter
    private Chest chest = null;

    /**
     * Whether the chest has appeared in this room.
     */
    private boolean chestAppeared = false;

    /**
     * Constructs a new Room.
     *
     * @param description short description of the room
     * @param doors       list of doors in the room
     * @param npcs        list of NPCs in the room
     */
    public Room(String description, ArrayList<Door> doors, ArrayList<NPC> npcs) {
        this.description = description;
        this.doors = doors;
        this.npcs = npcs;
    }

    /**
     * Returns the room description.
     *
     * @return room description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the room description.
     *
     * @param description new room description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Returns the list of doors.
     *
     * @return list of doors
     */
    public ArrayList<Door> getDoors() {
        return doors;
    }

    /**
     * Adds a door to the room.
     *
     * @param door door to add
     */
    public void addDoor(Door door) {
        doors.add(door);
    }

    /**
     * Adds an NPC to the room.
     *
     * @param npc NPC to add
     */
    public void addNPC(NPC npc) {
        npcs.add(npc);
    }

    /**
     * Removes an NPC from the room.
     *
     * @param npc NPC to remove
     */
    public void removeNPC(NPC npc) {
        npcs.remove(npc);
    }

    /**
     * Prints the room description.
     */
    @Override
    public void inspect() {
        System.out.println(
                "\nYou see: " + description 
        );
        System.out.println("The room has " + doors.size() + " doors.");
    }

    /**
     * Sets the chest for this room.
     *
     * @param chest the chest to add to this room
     */
    public void setChest(Chest chest) {
        this.chest = chest;
    }

    /**
     * Returns the list of enemies in this room.
     *
     * @return list of enemies
     */
    public ArrayList<Enemy> getEnemies() {
        ArrayList<Enemy> enemies = new ArrayList<>();
        for (NPC npc : npcs) {
            if (npc instanceof Enemy enemy) {
                enemies.add(enemy);
            }
        }
        return enemies;
    }

    /**
     * Checks if all enemies in this room have been defeated.
     *
     * @return true if all enemies are defeated, false otherwise
     */
    public boolean areAllEnemiesDefeated() {
        ArrayList<Enemy> enemies = getEnemies();
        for (Enemy enemy : enemies) {
            if (enemy.getHealth() > 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Makes a chest appear in this room and notifies the player.
     */
    public void spawnChest() {
        if (!chestAppeared && chest != null) {
            chestAppeared = true;
            System.out.println("\nA treasure chest has appeared! Use 'Look around' to interact with it.");
        }
    }

    /**
     * Returns whether the chest has appeared.
     *
     * @return true if chest appeared, false otherwise
     */
    public boolean hasChestAppeared() {
        return chestAppeared;
    }
}