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

        if (health < 0) {
            health = 0;
        }

        System.out.println("You have " + health + " health remaining.");
    }

    @Override
    public boolean isAlive() {
        return health > 0;
    }

    @Override
    public void attack(Attackable target) {
        float totalMultiplier = Settings.getDifficultyMultiplier();
        int finalDamage = (int) (damage * totalMultiplier);
        System.out.println("You dealt " + finalDamage + " damage.");
        target.takeDamage(finalDamage);
    }

    // @Override
    // public void die() {
    // if (!isAlive()) {
    // System.out.println("Game Over!");
    // }
    // }

    public void attackEnemy(Enemy enemy) {
        enemy.takeDamage(damage);
        System.out.println("You attacked " + enemy.getName() + " for " + damage + " damage.");
        if (enemy.isAlive()) {
            System.out.println(enemy.getName() + " has " + enemy.getHealth() + " health remaining.");
        } else {
            System.out.println("You have defeated " + enemy.getName() + "!");
        }
        this.takeDamage(enemy.getDamage());
        System.out.println(enemy.getName() + " attacked you for " + enemy.getDamage() + " damage.");
        if (isAlive()) {
            System.out.println("You have " + health + " health remaining.");
        } else {
            System.out.println("You have been defeated by " + enemy.getName() + "!");
        }
    }
}
