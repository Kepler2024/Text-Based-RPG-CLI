package nl.rug.oop.rpg;

import com.sun.jdi.connect.Connector;

import java.util.LinkedList;

public class NPC implements Inspectable, Interactable {
    public String description;


    @Override
    public void inspect() {
        System.out.println(description);
    }


    @Override
    public void interact(Player player) {
        System.out.println("NPC says Hello");

    }
}
