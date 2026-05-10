package nl.rug.oop.rpg;

import java.io.Serializable;
import java.util.ArrayList;

import nl.rug.oop.rpg.Door.Door;

/**
 * Represents a room in the game world that may contain doors and NPCs.
 */
public class Room implements Inspectable, Serializable {
    private static final long serialVersionUID = 42L;
    /**
     * A short textual description of the room.
     */
    private String description;

    /**
     * The list of doors that lead out of this room.
     */
    private ArrayList<Door> doors = new ArrayList<>();

    /**
     * The list of NPCs currently present in this room.
     */
    private ArrayList<NPC> npcs = new ArrayList<>();

    /**
     * Constructs a new Room with the given description, list of doors, and list of NPCs.
     *
     * @param description a short description of the room
     * @param doors       the list of doors in this room
     * @param npcs        the list of NPCs present in this room
     */
    public Room(String description, ArrayList<Door> doors, ArrayList<NPC> npcs) {
        this.description = description;
        this.doors = doors;
        this.npcs = npcs;
    }

    /**
     * Returns the list of doors in this room.
     *
     * @return the room's list of doors
     */
    public ArrayList<Door> getDoors() {
        return doors;
    }

    /**
     * Adds a door to this room.
     *
     * @param door the door to add
     */
    public void addDoor(Door door) {
        doors.add(door);
    }

    /**
     * Prints the room's description and the number of doors to System.out.
     */
    @Override
    public void inspect() {
        System.out.println("You see: " + description + " The room has " + doors.size() + " doors.");
    }

    /**
     * Adds an NPC to this room.
     *
     * @param npc the NPC to add
     */
    public void addNPC(NPC npc) {
        npcs.add(npc);
    }

    /**
     * Removes an NPC from this room.
     *
     * @param npc the NPC to remove
     */
    public void removeNPC(NPC npc) {
        npcs.remove(npc);
    }

    /**
     * Returns the list of NPCs currently in this room.
     *
     * @return the room's list of NPCs
     */
    public ArrayList<NPC> getNPCs() {
        return npcs;
    }

    /**
     * Returns the description of this room.
     *
     * @return the room's description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of this room.
     *
     * @param description the new description
     */
    public void setDescription(String description) {
        this.description = description;
    }
}