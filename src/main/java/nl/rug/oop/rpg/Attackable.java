package nl.rug.oop.rpg;

public interface Attackable {
    int getDamage();

    int getHealth();

    void takeDamage(int damage);

    boolean isAlive();

    void attack(Attackable target);

    void die();
}
