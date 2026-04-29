package nl.rug.oop.rpg;

public class Player implements Attackable {
  private String name;
  private Room currentRoom;
  private int health;
  private int damage;

  public Player(String name) {
    this.name = name;
  }

  public String getName() {
    return name;
  }

  public Room getCurrentRoom() {
    return currentRoom;
  }

  public void setCurrentRoom(Room room) {
    this.currentRoom = room;
  }

  @Override
  public int getHealth() {
    return health;
  }

  @Override
  public int getDamage() {
    return damage;
  }
}
