package nl.rug.oop.rpg;

// TODO: The interaction menu should be augmented with 
// TODO: an option to select a Door to go through after looking around.
public class Door implements Inspectable{
    public String description;
    public Room destination;

    @Override
    public void inspect() {
        System.out.println(description);
    }

    public void interact(Player player) {
        player.currentRoom = destination;
    }


    public Door(String description){
        this.description = description;
    }
}