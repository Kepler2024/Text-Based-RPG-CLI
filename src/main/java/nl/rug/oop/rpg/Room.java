package nl.rug.oop.rpg;

import java.util.ArrayList;

public class Room implements Inspectable {
    private String description;

    private ArrayList<Door> doors = new ArrayList<>();

    private ArrayList<NPC> npcs = new ArrayList<>();

    public Room(String description, ArrayList<Door> doors, ArrayList<NPC> npcs) {
        this.description = description;
        this.doors = doors;
        this.npcs = npcs;
    }

    public ArrayList<Door> getDoors() {
        return doors;
    }

    public void addDoor(Door door) {
        doors.add(door);
    }

    @Override
    public void inspect() {
        System.out.println("You see: " + description + " The room has " + doors.size() + " doors.");
    }

    public void addNPC(NPC npc) {
        npcs.add(npc);
    }

    public void removeNPC(NPC npc) {
        npcs.remove(npc);
    }

    public ArrayList<NPC> getNPCs() {
        return npcs;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
