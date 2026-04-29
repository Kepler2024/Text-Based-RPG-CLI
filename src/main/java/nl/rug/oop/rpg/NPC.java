package nl.rug.oop.rpg;

public class NPC implements Inspectable, Interactable {

  private String description;
  private int damage;
  private int health;

  public NPC(String description, int damage, int health) {
    this.description = description;
    this.damage = damage;
    this.health = health;
  }

    private String description;

    public NPC(String description) {
        this.description = description;
    }


    @Override
    public void inspect() {
        System.out.println(description);
    }


  @Override
  public void interact(Player player) {
    System.out.println("NPC says Hello");
  }

  public String getNPCDescription() {
    return description;
  }

  public int getDamage() {
    return damage;
  }

  public int getHealth() {
    return health;
  }

    @Override
    public void interact(Player player) {
        System.out.println("NPC says Hello");

    }

    public String getNPCDescription() {
        return description;
    }

}
