package nl.rug.oop.rpg.NPC.Enemy;

import java.util.Random;
import java.util.Scanner;

import nl.rug.oop.rpg.Core.Settings;
import nl.rug.oop.rpg.Interface.Attackable;

/**
 * Special enemy for the Big Bad Wolf with a hide mechanic.
 * The player must hide in the correct location to dodge attacks.
 */
public class WolfEnemy extends Enemy {
    /**
     * Constructs a new WolfEnemy.
     *
     * @param name        the name of the enemy
     * @param description a short description of the enemy
     * @param health      the starting health of the enemy
     * @param damage      the damage the enemy deals per attack
     */
    public WolfEnemy(String name, String description, int health, int damage) {
        super(name, description, health, damage);
    }

    @Override
    public void attack(Attackable target) {
        int playerChoice;
        int wolfChoice;

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        playerChoice = getPlayerHidingChoice(scanner, random);
        wolfChoice = random.nextInt(3) + 1;

        System.out.println("\nThe wolf attacks hiding spot " + wolfChoice + "!");

        if (playerChoice == wolfChoice) {
            applyWolfDamage(target);
        } else {
            System.out.println("You successfully dodged the attack!");
        }
    }

    /**
     * Gets the player's hiding spot choice.
     *
     * @param scanner the scanner for input
     * @param random  the random number generator
     * @return the chosen hiding spot (1-3)
     */
    private int getPlayerHidingChoice(Scanner scanner, Random random) {
        System.out.println("\nThe " + name + " is about to attack!");
        System.out.println("Choose a hiding spot to try to dodge the attack:");
        System.out.println("1. Hide behind a tree");
        System.out.println("2. Hide in a bush");
        System.out.println("3. Hide behind a rock");

        System.out.print("Enter your choice (1-3): ");

        try {
            int choice = Integer.parseInt(scanner.nextLine());
            if (choice < 1 || choice > 3) {
                int randomChoice = random.nextInt(3) + 1;
                System.out.println("You hesitated! You randomly hid in spot: " + randomChoice);
                return randomChoice;
            }
            return choice;
        } catch (NumberFormatException e) {
            int randomChoice = random.nextInt(3) + 1;
            System.out.println("You hesitated! You randomly hid in spot: " + randomChoice);
            return randomChoice;
        }
    }

    /**
     * Applies damage from the wolf's attack.
     *
     * @param target the target being attacked
     */
    private void applyWolfDamage(Attackable target) {
        float totalMultiplier = Settings.getInstance().getDifficultyMultiplier();
        int finalDamage = (int) (damage * totalMultiplier);

        System.out.println(name + " found you and dealt " + finalDamage + " damage!");
        target.takeDamage(finalDamage);
    }
}
