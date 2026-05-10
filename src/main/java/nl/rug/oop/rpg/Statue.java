package nl.rug.oop.rpg;

public abstract class Statue extends NPC {
    /**
     * Constructs a new Enemy with the given name, description, health, and damage.
     *
     * @param name        the name of the enemy
     * @param description a short description of the enemy
     * @param health      the starting health of the enemy
     * @param damage      the damage the enemy deals per attack
     */
    public Statue(String name, String description, int health, int damage) {
        super(name, description, health, damage);
    }

    public abstract void applyEffect(Player player);

    public void interact(Player player) {
        System.out.println("You touched the statue and felt a mystyrious force.");
        applyEffect(player);
    }
}
