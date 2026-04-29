package nl.rug.oop.rpg;

public class Enemy extends NPC implements Attackable {

  public Enemy(String description, int damage, int health) {
    super(description, damage, health);
  }

}
