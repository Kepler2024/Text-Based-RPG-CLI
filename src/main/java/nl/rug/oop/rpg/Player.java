package nl.rug.oop.rpg;

public class Player implements Attackable {
    private final String name;
    private final int damage;
    private Room currentRoom;
    private int health;

    public Player(String name, int health, int damage) {
        this.name = name;
        this.health = health;
        this.damage = damage;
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

    @Override
    public void takeDamage(int damage) {
        health -= damage;
    }

    @Override
    public boolean isAlive() {
        return health > 0;
    }

    @Override
    public void attack(Attackable target) {
        target.takeDamage(damage);
    }

    @Override
    public void die() {
        if (!isAlive()) {
            System.out.println("Game Over!");
        }
    }
}
