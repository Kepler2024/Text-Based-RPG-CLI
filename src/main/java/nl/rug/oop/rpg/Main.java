package nl.rug.oop.rpg;

import java.util.ArrayList;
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
        Room initialRoom = new Room("You are in a large, brightly lit hall.", new ArrayList<>(), new ArrayList<>());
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

            case 3 -> System.out.println("You change the difficulty.");

            case 4 -> handleItems(player, scanner);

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

    }
}
