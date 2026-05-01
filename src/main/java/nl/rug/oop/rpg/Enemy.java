package nl.rug.oop.rpg;

import java.util.Scanner;

public class Enemy extends NPC implements Attackable {

    public Enemy(String name, String description, int health, int damage) {
        super(name, description, health, damage);
    }

    @Override
    public void takeDamage(int damage) {
        health -= damage;

        if (health < 0) {
            health = 0;
        }

        System.out.println(name + " has " + health + " health remaining.");
    }

    @Override
    public void attack(Attackable target) {
        float totalMultiplier = Settings.getDifficultyMultiplier();

        int finalDamage = (int) (damage * totalMultiplier);

        System.out.println(name + " dealt " + finalDamage + " damage.");

        target.takeDamage(finalDamage);
    }

    @Override
    public boolean isAlive() {
        return health > 0;
    }

    private void printCombatMenu() {
        System.out.println("What do you want to do?");
        System.out.println(" (0) Attack");
        System.out.println(" (1) Run away");
    }

    public void handleInput(int input, Player player, Scanner scanner) {
        switch (input) {
            case 0 -> player.attack(this);
            // case 1 ->
            default -> System.out.println("You did nothing.(Invalid option)");
        }
    }

    @Override
    public void interact(Player player) {
        System.out.println("You encounter an enemy!");
        System.out.println(name + ": " + health + " HP, " + damage + " DMG");

        Scanner scanner = new Scanner(System.in);

        while (isAlive() && player.isAlive()) {
            printCombatMenu();
            int input = scanner.nextInt();
            handleInput(input, player, scanner);

            // Enemy also attacks the player
            if (isAlive()) {
                attack(player);
            }
        }

        if (!isAlive()) {
            player.getCurrentRoom().removeNPC(this);
            player.addItem((new ElixirItem()));
        }
        System.out.println("Combat Over!");
    }

}
