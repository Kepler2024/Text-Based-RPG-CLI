package nl.rug.oop.rpg;

public class Door implements Inspectable, Interactable {
    private String description;
    private Room destination;

    public Door(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Room getDestination() {
        return destination;
    }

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
        player.addItem(new ShieldItem());
    }
}
