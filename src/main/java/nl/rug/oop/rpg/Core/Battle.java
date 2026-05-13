package nl.rug.oop.rpg.Core;

import nl.rug.oop.rpg.Item.ElixirItem;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Random;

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
     * True once the player has successfully fled this battle; ends the combat loop.
     */
    private boolean fleeing = false;
    /**
     * True if the player's input this turn counted as an action (so the enemy gets
     * to attack).
     */
    private boolean acted = false;
    /** RNG shared by all battles, used for the run-away roll. */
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

        while (enemy.isAlive() && player.isAlive() && !fleeing) {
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

            player.addItem(new ElixirItem());

        }

        if (!player.isAlive()) {
            System.out.println("You have been defeated by " + enemy.getName() + "!");
            // player.heal(player.getMaxHealth());
            return;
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
            case 0 -> handleLightAttack();
            case 1 -> handleHeavyAttack();
            case 2 -> handleDefend();
            case 3 -> handleUseItem();
            case 4 -> handleRunAway();
            default -> System.out.println("Invalid option.");
        }
    }

    /** Performs a light attack against the enemy and marks the turn as acted. */
    private void handleLightAttack() {
        player.attackLight(enemy);
        acted = true;
    }

    /** Performs a heavy attack against the enemy and marks the turn as acted. */
    private void handleHeavyAttack() {
        player.attackHeavy(enemy);
        acted = true;
    }

    /** Enters defend stance: heals a bit and halves the next incoming hit. */
    private void handleDefend() {
        player.defend();
        acted = true;
    }

    /**
     * Prompts the player to use an item; only counts as a turn if an item was
     * actually used.
     */
    private void handleUseItem() {
        if (InventoryUI.handleItems(player, scanner)) {
            acted = true;
        } else {
            acted = false;
        }
    }

    /**
     * Rolls a 50% flee chance. Success ends the battle; failure still costs the
     * turn.
     */
    private void handleRunAway() {
        if (random.nextDouble() < 0.5) {
            System.out.println("You successfully fled from the battle!");
            fleeing = true;
        } else {
            System.out.println("You failed to flee!");
            acted = true;
        }
    }

}
