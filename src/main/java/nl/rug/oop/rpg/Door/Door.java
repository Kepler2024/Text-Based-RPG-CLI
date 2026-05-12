package nl.rug.oop.rpg.Door;

import nl.rug.oop.rpg.Core.Player;
import nl.rug.oop.rpg.Core.Room;
import nl.rug.oop.rpg.Interface.Inspectable;
import nl.rug.oop.rpg.Interface.Interactable;

import java.io.Serializable;

/**
 * Represents a door connecting one room to another.
 */
public class Door implements Inspectable, Interactable, Serializable {
    private static final long serialVersionUID = 42L;
    /**
     * The room this door leads to.
     */
    protected Room destination;
    /**
     * A short textual description of the door.
     */
    private String description;

    /**
     * Constructs a new Door with the given description.
     *
     * @param description a short description of the door
     */
    public Door(String description) {
        this.description = description;
    }

    /**
     * Returns the description of this door.
     *
     * @return the door's description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of this door.
     *
     * @param description the new description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Returns the room this door leads to.
     *
     * @return the door's destination room
     */
    public Room getDestination() {
        return destination;
    }

    /**
     * Sets the room this door leads to.
     *
     * @param target the room that this door should lead to
     */
    public void setDestination(Room target) {
        destination = target;
    }

    @Override
    public void inspect() {
        System.out.println(description);
    }

    @Override
    public void interact(Player player) {
        player.setCurrentRoom(destination);

        System.out.println("\nYou go through the door!");
        destination.inspect();
        System.err.println("");

    }
}
