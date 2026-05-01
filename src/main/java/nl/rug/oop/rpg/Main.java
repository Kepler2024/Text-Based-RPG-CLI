package nl.rug.oop.rpg;

import java.awt.desktop.ScreenSleepEvent;
import java.sql.SQLSyntaxErrorException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * The main class. This is the starting point.
 */
public class Main {
    /**
     * The main function.
     *
     * @param args - command line arguments
     */
    public static void main(String[] args) {

        Enemy ogre = new Enemy("Gargoyle", "A pale dark flying entity", 75, 5);

        Room initialRoom = new Room("You are in a large, brightly lit hall.", new ArrayList<>(), new ArrayList<>(List.of(ogre)));
        Player player = new Player("Hero", 100, 10);
        player.setCurrentRoom(initialRoom);

        startGame(player);
    }

    public static void startGame(Player player) {
        Scanner scanner = new Scanner(System.in);

        while (player.isAlive()) {
            printMenu();
            int input = scanner.nextInt();
            handleInput(input, player, scanner);
        }
        System.out.println("Game over!");
    }

    public static void printMenu() {
        System.out.println("What do you want to do?");
        System.out.println(" (0) Look around");
        System.out.println(" (1) Look for a way out");
        System.out.println(" (2) Look for company");
        System.out.println(" (3) Change difficulty");
        System.out.println(" (4) Check Inventory");
    }

    public static void handleInput(int input, Player player, Scanner scanner) {
        switch (input) {
            case 0 -> player.getCurrentRoom().inspect();

            case 1 -> handleDoors(player, scanner);

            case 2 -> handleNPCs(player, scanner);

            case 3 -> handleDifficulty(player, scanner);

            case 4 -> handleItems(player, scanner);

            default -> System.out.println("Invalid option, try again.");
        }
    }

    public static void handleDifficulty(Player player, Scanner scanner) {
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
            case 0 -> Settings.setDifficultyMultiplier(0.75f);
            case 1 -> Settings.setDifficultyMultiplier(1.0f);
            case 2 -> Settings.setDifficultyMultiplier(1.75f);
            default -> System.out.println("Invalid option, try again.");
        }
    }

    public static void handleDoors(Player player, Scanner scanner) {
        System.out.println("You look if there is a door");

        ArrayList<Door> doors = player.getCurrentRoom().getDoors();

        for (int i = 0; i < doors.size(); i++) {
            System.out.println(" ( " + i + " ) " + doors.get(i).getDescription());
        }

        if (doors.isEmpty()) {
            System.out.println("There are no doors");
            return;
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

    public static void handleNPCs(Player player, Scanner scanner) {
        System.out.println("You look if there’s someone here.");

        ArrayList<NPC> npcs = new ArrayList<>(player.getCurrentRoom().getNPCs());

        if (npcs.isEmpty()) {
            System.out.println("There is no one here.");
            return;
        }

        System.out.println("You see:");

        for (int i = 0; i < npcs.size(); i++) {
            System.out.println(" (" + i + ") " + npcs.get(i).getNPCDescription());
        }

        System.out.println("Interact? (-1 : do nothing)");
        int npcInput = scanner.nextInt();

        if (npcInput >= 0 && npcInput < npcs.size()) {
            npcs.get(npcInput).interact(player);
        }
    }

    public static void handleItems(Player player, Scanner scanner) {
        ArrayList<Item> items = player.getInventory();

        if (items.isEmpty()) {
            System.out.println("Your inventory is empty");
            return;
        }

        System.out.println("Inventory:");

        for (int i = 0; i < items.size(); i++) {
            System.out.println(" (" + i + ") " + items.get(i).getName());
        }

        System.out.println("Select item to use (-1 to cancel): ");
        int choice = scanner.nextInt();

        if (choice == -1) {
            return;
        }

        if (choice >= 0 && choice < items.size()) {
            Item selected = items.get(choice);
            selected.use(player);
            if (selected instanceof ElixirItem) {
                items.remove(choice);
            }


            System.out.println("You selected: " + selected.getName());
            selected.inspect();

        } else {
            System.out.println("Invalid choice");
        }

    }
}
