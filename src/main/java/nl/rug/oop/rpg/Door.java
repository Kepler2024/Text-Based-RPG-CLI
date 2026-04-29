package nl.rug.oop.rpg;

public class Door implements Inspectable, Interactable {
    public String description;
    public Room destination;

    public Door(String description) {
        this.description = description;
    }

    @Override
    public void inspect() {
        System.out.println(description);
    }

    @Override
    public void interact(Player player) {
        player.setCurrentRoom(destination);
    }
}
