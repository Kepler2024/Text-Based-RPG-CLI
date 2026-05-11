package nl.rug.oop.rpg.Core;

import nl.rug.oop.rpg.Door.Door;
import nl.rug.oop.rpg.Interface.Inspectable;
import nl.rug.oop.rpg.NPC.NPC;

import java.io.Serializable;
import java.util.ArrayList;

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
    private ArrayList<NPC> npcs;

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
     * Returns the list of NPCs.
     *
     * @return list of NPCs
     */
    public ArrayList<NPC> getNPCs() {
        return npcs;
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
                "You see: " + description + " The room has " + doors.size() + " doors."
        );
    }
}