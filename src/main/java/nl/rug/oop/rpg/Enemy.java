package nl.rug.oop.rpg;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Represents a hostile NPC the player can fight.
 */
public class Enemy extends NPC implements Attackable {

    /**
     * Constructs a new Enemy with the given name, description, health, and damage.
     *
     * @param name        the name of the enemy
     * @param description a short description of the enemy
     * @param health      the starting health of the enemy
     * @param damage      the damage the enemy deals per attack
     */
    public Enemy(String name, String description, int health, int damage) {
        super(name, description, health, damage);
    }

    /**
     * Reduces the enemy's health by the given amount, clamping it at zero.
     *
     * @param damage the amount of damage to apply
     */
    @Override
    public void takeDamage(int damage) {
        health -= damage;

        if (health < 0) {
            health = 0;
        }

        System.out.println(name + " has " + health + " health remaining.");
    }

    /**
     * Attacks the given target, dealing damage scaled by the difficulty multiplier.
     *
     * @param target the attackable entity to deal damage to
     */
    @Override
    public void attack(Attackable target) {
        float totalMultiplier = Settings.getDifficultyMultiplier();

        int finalDamage = (int) (damage * totalMultiplier);

        System.out.println(name + " dealt " + finalDamage + " damage.");

        target.takeDamage(finalDamage);
    }

    /**
     * Returns whether the enemy is still alive.
     *
     * @return true if the enemy's health is above 0, false otherwise
     */
    @Override
    public boolean isAlive() {
        return health > 0;
    }

    /**
     * Prints the in-combat action menu to the console.
     */
    private void printCombatMenu() {
        System.out.println("What do you want to do?");
        System.out.println(" (0) Attack");
        System.out.println(" (1) Run away (Not implemented yet)");
    }

    /**
     * Dispatches the player's combat menu choice to the matching action.
     *
     * @param input  the menu option chosen by the player
     * @param player the player making the choice
     */
    private void handleInput(int input, Player player) {
        switch (input) {
            case 0 -> player.attack(this);
            // case 1 ->
            default -> System.out.println("You did nothing.(Invalid option)");
        }
    }

    /**
     * Offers the player the chance to use a shield before the enemy attacks back.
     *
     * @param player  the player who may have a shield
     * @param scanner the scanner used to read the player's response
     */
    private void hasShield(Player player, Scanner scanner) {
        Item shield = player.getShield();
        if (shield != null) {
            System.out.println("You have a Shield! Use it to block the next attack? (0) Yes  (1) No");
            int choice = scanner.nextInt();
            if (choice == 0) {
                shield.use(player);
                player.getInventory().remove(shield);
            }
        }
    }

    /**
     * Runs the combat loop between this enemy and the given player.
     *
     * @param player the player engaging this enemy
     */
    @Override
    public void interact(Player player) {
        System.out.println("You encounter an enemy!");
        System.out.println(name + ": " + health + " HP, " + damage + " DMG");

        Scanner scanner = new Scanner(System.in);

        while (isAlive() && player.isAlive()) {
            printCombatMenu();

            try {
                int input = scanner.nextInt();
                handleInput(input, player);
            } catch (InputMismatchException e) {
                System.out.println("Invalid option, try again.");
                scanner.nextLine();
            }

            // enemy attacks back only if still alive, offer shield first
            if (isAlive()) {
                hasShield(player, scanner);
                attack(player);
            }
        }

        if (!isAlive()) {
            player.getCurrentRoom().removeNPC(this);// remove enemy from room on death
            player.addItem(new ElixirItem());
        }
        System.out.println("Combat Over!");
    }

}
