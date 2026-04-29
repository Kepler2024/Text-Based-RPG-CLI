package nl.rug.oop.rpg;

import java.util.ArrayList;
import java.util.List;

public class Room implements Inspectable {
    public String description;

    public ArrayList<Door> doors = new ArrayList<>();
    public ArrayList<NPC> npcs = new ArrayList<>();

    public Room(String description, ArrayList<Door> doors) {
        this.description = description;
        this.doors = doors;
    }

    public void addDoor(Door door) {
        doors.add(door);
    }

    @Override
    public void inspect() {
        System.out.println("You see:" + description + "The room has " + doors.size() + " doors.");
    }

    public void addNPC(NPC npc) {
        npcs.add(npc);
    }

    public ArrayList<NPC> getNPCs() {
        return npcs;
    }
}
