package nl.rug.oop.rpg;

public class NPC implements Inspectable, Interactable {

    protected final String name;
    private final String description;
    protected int damage;
    protected int health;

    public NPC(String name, String description, int health, int damage) {
        this.name = name;
        this.description = description;
        this.damage = damage;
        this.health = health;
    }

    public String getName() {
        return name;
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

}
