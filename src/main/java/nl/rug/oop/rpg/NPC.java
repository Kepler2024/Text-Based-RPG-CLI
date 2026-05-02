package nl.rug.oop.rpg;

public class NPC implements Inspectable, Interactable {

    protected final String name;
    private final String description;
    protected int damage;
    protected int health;

    /**
     * Constructs a new NPC with the given name, description, health, and damage.
     *
     * @param name        the name of the NPC
     * @param description a short description of the NPC
     * @param health      the starting health of the NPC
     * @param damage      the damage the NPC deals per attack
     */
    public NPC(String name, String description, int health, int damage) {
        this.name = name;
        this.description = description;
        this.damage = damage;
        this.health = health;
    }

    /**
     * Returns the name of the NPC.
     *
     * @return the NPC's name
     */
    public String getName() {
        return name;
    }

    /**
     * Prints the description of the NPC to System.out.
     */
    @Override
    public void inspect() {
        System.out.println(description);
    }

    /**
     * Handles interaction between this NPC and the given player.
     * By default, the NPC simply greets the player.
     *
     * @param player the player interacting with this NPC
     */
    @Override
    public void interact(Player player) {
        System.out.println("NPC says Hello");
    }

    /**
     * Returns the description of the NPC.
     *
     * @return the NPC's description
     */
    public String getNPCDescription() {
        return description;
    }

    /**
     * Returns the damage value of the NPC.
     *
     * @return the NPC's damage
     */
    public int getDamage() {
        return damage;
    }

    /**
     * Returns the current health of the NPC.
     *
     * @return the NPC's current health
     */
    public int getHealth() {
        return health;
    }

}