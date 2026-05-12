package nl.rug.oop.rpg.Core;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Random;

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
    private boolean fleeing = false;
    private boolean acted = false;
    private static Random random = new Random();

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
            acted = false;

            try {
                int input = scanner.nextInt();
                handleInput(input);
            } catch (InputMismatchException e) {
                System.out.println("Invalid option, try again.");
                scanner.nextLine();
            }

            if (acted && enemy.isAlive() && !fleeing) {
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
        System.out.println(" (0) Light Attack");
        System.out.println(" (1) Heavy Attack");
        System.out.println(" (2) Defend");
        System.out.println(" (3) Use item");
        System.out.println(" (4) Run away");
    }

    /**
     * Handles player input.
     *
     * @param input the chosen option
     */
    private void handleInput(int input) {
        switch (input) {
            case 0 -> player.attackLight(enemy);
            case 1 -> player.attackHeavy(enemy);
            case 2 -> player.defend();
            case 3 ->
            default -> System.out.println("Invalid option.");
        }
    }

    /**
     * Allows shield usage before enemy attack.
     */
    // private void offerShield() {
    // Item shield = player.getShield();
    //
    // if (shield != null) {
    // System.out.println("Use shield?");
    // System.out.println(" (0) Yes");
    // System.out.println(" (1) No");
    //
    // int choice = scanner.nextInt();
    //
    // if (choice == 0) {
    // shield.use(player);
    // player.getInventory().remove(shield);
    // }
    // }
    // }
}
