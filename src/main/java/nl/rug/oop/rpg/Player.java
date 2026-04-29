package nl.rug.oop.rpg;

public class Player {
  private String name;
  private Room currentRoom;

  public Player(String name) {
    this.name = name;
  }

  public String getName() {
    return name;
  }

  public Room getCurrentRoom() {
    return currentRoom;
  }
}
