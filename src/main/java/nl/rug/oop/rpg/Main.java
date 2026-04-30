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
        Room initialRoom = new Room("You are in a large, brightly lit hall.", new java.util.ArrayList<>());

        Player player = new Player("Hero", 100, 10);
        player.setCurrentRoom(initialRoom);

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("What do you want to do?");
            System.out.println(" (0) Look around");
            System.out.println(" (1) Look for a way out");
            System.out.println(" (2) Look for company");
            System.out.println(" (3) Change difficulty");

            int input = scanner.nextInt();

            if (input == 0) {
                player.getCurrentRoom().inspect();
            } else if (input == 1) {
                System.out.println("You look if there is a door");

                ArrayList<Door> doors = player.getCurrentRoom().doors;

                for (Door door : doors) {
                    System.out.println(" ( " + doors.indexOf(door) + " ) " + door.description);
                }

                if (doors.isEmpty()) {
                    System.out.println("There are no doors");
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
                    System.out.println("Options does not exist, try again.");
                }
            } else if (input == 2) {
                System.out.println("You look if there’s someone here.");

                ArrayList<NPC> npcs = new ArrayList<>(player.getCurrentRoom().getNPCs());

                if (npcs.isEmpty()) {
                    System.out.println("There is no one here.");
                    continue;
                }

                System.out.println("You see: ");

                for (int i = 0; i < npcs.size(); i++) {
                    System.out.println("  (" + i + ") " + npcs.get(i).getNPCDescription());
                }

                System.out.println("Interact ? (-1 : do nothing)");
                int npcInput = scanner.nextInt();

                if (npcInput >= 0 && npcInput < npcs.size()) {
                    npcs.get(npcInput).interact(player);
                }
            } else if (input == 3) {
                System.out.println("You change the difficulty.");
            }
        }
    }
}
