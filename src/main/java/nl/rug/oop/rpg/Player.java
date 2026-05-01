package nl.rug.oop.rpg;

import java.util.ArrayList;
import java.util.Scanner;

public class Player implements Attackable {
    private final String name;
    private final int damage;
    private Room currentRoom;
    private int health;
    private ArrayList<Item> inventory = new ArrayList<>();
    private boolean shieldActive = false;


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

    public ArrayList<Item> getItem() {
        return inventory;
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
        if (shieldActive) {
            System.out.println("Shield blocked the attack!");
            shieldActive = false;
            return;
        }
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

    public ArrayList<Item> getInventory() {
        return inventory;
    }

    public void addItem(Item item) {
        inventory.add(item);
        System.out.print("You received: " + item.getName());
    }

    public void showInventory() {
        System.out.println("Inventory: ");
        for (int i = 0; i < inventory.size(); i++) {
            System.out.println("(" + i + ")" + inventory.get(i).getName());
        }
    }

    public void heal(int amount) {
        health += amount;
        System.out.println("You gained " + amount + " health!");
    }

    @Override
    public void attack(Attackable target) {
        float totalMultiplier = Settings.getDifficultyMultiplier();
        int finalDamage = (int) (damage * totalMultiplier);
        System.out.println("You dealt " + finalDamage + " damage.");
        target.takeDamage(finalDamage);
    }

    public Item getShield() {
        for (Item item : inventory) {
            if (item.getName().equals("Shield")) {
                return item;
            }
        }
        return null;
    }

    public void activateShield() {
        shieldActive = true;
    }

    // @Override
    // public void die() {
    // if (!isAlive()) {
    // System.out.println("Game Over!");
    // }
    // }

    public void attackEnemy(Enemy enemy) {
        Scanner scanner = new Scanner(System.in);

        // 1️⃣ Player attacks enemy
        attack(enemy);

        if (!enemy.isAlive()) {
            System.out.println("You have defeated " + enemy.getName() + "!");
            heal(1);
            addItem(new ElixirItem());
            return;
        }

        System.out.println(enemy.getName() + " has " + enemy.getHealth() + " health remaining.");

        // 2️⃣ Ask about shield BEFORE damage
        System.out.println("Do you want to use a shield? (yes/no)");
        String input = scanner.nextLine();
        Item shield = getShield();

        if (input.equalsIgnoreCase("yes") && shield != null) {
            shield.use(this);      // activates shieldActive
            inventory.remove(shield);
        }

        // 3️⃣ Enemy attacks player (shield may block inside takeDamage)
        this.takeDamage(enemy.getDamage());
        System.out.println(enemy.getName() + " attacked you for " + enemy.getDamage() + " damage.");

        if (!isAlive()) {
            System.out.println("You have been defeated by " + enemy.getName() + "!");
        }
    }
}
