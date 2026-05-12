package nl.rug.oop.rpg.Core;

import java.util.InputMismatchException;
import java.util.Scanner;

import nl.rug.oop.rpg.Item.ElixirItem;
import nl.rug.oop.rpg.Item.Item;
import nl.rug.oop.rpg.NPC.Enemy.Enemy;

/**
 * Handles combat between a player and an enemy.
 */
public class Battle {
    /**
     * The player involved in the battle.
     */
    private final Player player;
    /**
     * The enemy involved in the battle.
     */
    private final Enemy enemy;
    /**
     * The scanner for reading user input.
     */
    private final Scanner scanner;

    /**
     * Creates a new battle.
     *
     * @param player the player
     * @param enemy  the enemy
     */
    public Battle(Player player, Enemy enemy) {
        this.player = player;
        this.enemy = enemy;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Starts the combat loop.
     */
    public void start() {
        System.out.println("You encounter an enemy!");
        System.out.println(enemy.getName() + ": " + enemy.getHealth() + " HP, " + enemy.getDamage() + " DMG");

        while (enemy.isAlive() && player.isAlive()) {
            printCombatMenu();

            try {
                int input = scanner.nextInt();
                handleInput(input);
            } catch (InputMismatchException e) {
                System.out.println("Invalid option, try again.");
                scanner.nextLine();
            }

            if (enemy.isAlive()) {
                offerShield();
                enemy.attack(player);
            }
        }

        if (!enemy.isAlive()) {
            player.getCurrentRoom().removeNPC(enemy);

            System.out.println("You have defeated " + enemy.getName() + "!");

            // Replenish player's health after victory!
            player.heal(player.getMaxHealth());

            // Reward the player with an elixir for defeating the enemy!
            player.addItem(new ElixirItem());

        }

        if (!player.isAlive()) {
            System.out.println("You have been defeated by " + enemy.getName() + "!");
            // player.heal(player.getMaxHealth());
            System.exit(0);
        }

    }

    /**
     * Prints combat options.
     */
    private void printCombatMenu() {
        System.out.println("What do you want to do?");
        System.out.println(" (0) Attack");
        System.out.println(" (1) Run away");
    }

    /**
     * Handles player input.
     *
     * @param input the chosen option
     */
    private void handleInput(int input) {
        switch (input) {
            case 0 -> player.attack(enemy);
            case 1 -> System.out.println("Run not implemented yet.");
            default -> System.out.println("Invalid option.");
        }
    }

    /**
     * Allows shield usage before enemy attack.
     */
    private void offerShield() {
        Item shield = player.getShield();

        if (shield != null) {
            System.out.println("Use shield?");
            System.out.println(" (0) Yes");
            System.out.println(" (1) No");

            int choice = scanner.nextInt();

            if (choice == 0) {
                shield.use(player);
                player.getInventory().remove(shield);
            }
        }
    }
}