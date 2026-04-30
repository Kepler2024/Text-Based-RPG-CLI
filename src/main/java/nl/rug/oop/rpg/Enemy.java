package nl.rug.oop.rpg;

public class Enemy extends NPC implements Attackable {

    public Enemy(String description, int damage, int health) {
        super(description, damage, health);
    }

    @Override
    public void takeDamage(int damage) {
        health -= damage;
    }

    @Override
    public void attack(Attackable target) {
        target.takeDamage(damage);
    }

    @Override
    public boolean isAlive() {
        return health > 0;
    }

    @Override
    public void die() {
        if (!isAlive()) {
            System.out.println("Enemy has died.");
        }
    }
}
