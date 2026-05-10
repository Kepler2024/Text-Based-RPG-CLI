package nl.rug.oop.rpg;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

import nl.rug.oop.rpg.Door.Door;

/**
 * Manages the main game loop and all player interactions.
 */
public class Game {
    /**
     * The player participating in this game.
     */
    private final Player player;
    /**
     * The scanner used to read player input from the console.
     */
    private final Scanner scanner;

    /**
     * Constructs a new game for the given player.
     *
     * @param player  the player that will play this game
     * @param scanner the scanner used to read the player input
     */
    public Game(Player player, Scanner scanner) {
        this.player = player;
        this.scanner = scanner;
    }

    /**
     * Runs the main game loop until the player dies.
     */
    public void start() {
        while (player.isAlive()) { // We keep looping as long as the player is alive
            printMenu();
            try {
                int input = scanner.nextInt();
                scanner.nextLine();
                handleInput(input);
            } catch (InputMismatchException e) {
                System.out.println("Invalid option, try again.");
                scanner.nextLine();
            }
        }
        System.out.println("Game over!");
    }

    /**
     * Prints the main interaction menu.
     */
    private void printMenu() {
        System.out.println("What do you want to do?");
        System.out.println(" (0) Look around");
        System.out.println(" (1) Look for a way out");
        System.out.println(" (2) Look for company");
        System.out.println(" (3) Change difficulty");
        System.out.println(" (4) Check Inventory");
        System.out.println(" (5) Check Quests");
    }

    /**
     * Sends the player's menu choice to the correct handler.
     *
     * @param input the menu option chosen by the player
     */
    private void handleInput(int input) {
        switch (input) {
            case 0 -> player.getCurrentRoom().inspect();

            case 1 -> handleDoors();

            case 2 -> handleNPCs();

            case 3 -> handleDifficulty();

            case 4 -> handleItems();

            case 5-> handleQuests();

            default -> System.out.println("Invalid option, try again.");
        }
    }

    /**
     * Prompts the player to select and walk through a door in the current room.
     */
    private void handleDoors() {
        System.out.println("You look if there is a door");

        ArrayList<Door> doors = player.getCurrentRoom().getDoors();

        if (doors.isEmpty()) {
            System.out.println("There are no doors");
            return;
        }

        System.out.println("You see:");
        for (int i = 0; i < doors.size(); i++) {
            System.out.print("(" + i + ") ");
            doors.get(i).inspect();
        }

        System.out.println("Which door do you take? (-1 : stay here)");
        int doorInput = scanner.nextInt();

        if (doorInput == -1) {
            System.out.println("You decide to stay in the current room.");
        } else if (doorInput >= 0 && doorInput < doors.size()) {
            Door selectedDoor = doors.get(doorInput);
            selectedDoor.interact(player);
            System.out.println("You go through the door");
        } else {
            System.out.println("Option does not exist.");
        }
    }

    /**
     * Prompts the player to select and interact with an NPC in the current room.
     */
    private void handleNPCs() {
        System.out.println("You look if there’s someone here.");

        // copy the list so that removing an NPC mid-combat doesn't cause issues
        ArrayList<NPC> npcs = new ArrayList<>(player.getCurrentRoom().getNPCs());

        if (npcs.isEmpty()) {
            System.out.println("There is no one here.");
            return;
        }

        System.out.println("You see:");

        for (int i = 0; i < npcs.size(); i++) {
            System.out.print("(" + i + ") ");
            npcs.get(i).inspect();
        }

        System.out.println("Interact? (-1 : do nothing)");
        int npcInput = scanner.nextInt();

        if (npcInput >= 0 && npcInput < npcs.size()) {
            npcs.get(npcInput).interact(player);
        }
    }

    /**
     * Prompts a player to select difficulty level and applies it.
     */
    private void handleDifficulty() {
        System.out.println("Difficulty options:");
        System.out.println(" (0) Easy");
        System.out.println(" (1) Medium");
        System.out.println(" (2) Hard");

        int difficultyInput = scanner.nextInt();

        // Difficulty multiplier changes enemy damage dealt to a player:
        // easy = 0.75 damage
        // medium = 1.0 damage
        // hard = 1.25 damage

        switch (difficultyInput) {
            case 0 -> {
                Settings.setDifficultyMultiplier(0.75f);
                System.out.println("You selected Easy mode.");
            }
            case 1 -> {
                Settings.setDifficultyMultiplier(1.0f);
                System.out.println("You selected Medium mode.");
            }
            case 2 -> {
                Settings.setDifficultyMultiplier(1.25f);
                System.out.println("You selected Hard mode.");
            }
            default -> System.out.println("Invalid option, try again.");
        }
    }

    /**
     * Displays the player's inventory and allows him to use an item.
     */
    private void handleItems() {
        ArrayList<Item> items = player.getInventory();

        if (items.isEmpty()) {
            System.out.println("Your inventory is empty");
            return;
        }

        System.out.println("Inventory:");

        for (int i = 0; i < items.size(); i++) {
            System.out.println(" (" + i + ") " + items.get(i).getName());
            System.out.print("     ");
            items.get(i).inspect();
        }

        System.out.println("Select item to use (-1 to skip):");
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == -1) {
            return;
        }

        if (choice >= 0 && choice < items.size()) {
            Item selected = items.get(choice);

            System.out.println("You used: " + selected.getName());
            selected.use(player);
            items.remove(choice);

        } else {
            System.out.println("Invalid choice");
        }

    }

    /**
     * Displays the player's quests and their completion status.
     */
    private void handleQuests() {
        ArrayList<Quest> quests = player.getQuests();

        // if the player has no quests, inform them and stop
        if (quests.isEmpty()) {
            System.out.println("You have no quests.");
            return;
        }
        System.out.println("Quests:");
        for (int i = 0; i < quests.size(); i++) {
            Quest quest = quests.get(i);
            // check completion status and display accordingly
            String status = quest.isCompleted(player) ? "[COMPLETED]" : "[IN PROGRESS]";
            System.out.println(" (" + i + ") " + quest.getName() + " " + status);
            System.out.println("     " + quest.getDescription());
        }
    }

}
