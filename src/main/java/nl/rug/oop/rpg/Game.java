package nl.rug.oop.rpg;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import nl.rug.oop.rpg.Door.Door;

/**
 * Manages the main game loop and all player interactions.
 */
public class Game {
    /**
     * The player participating in this game.
     */
    private Player player;
    /**
     * The scanner used to read player input from the console.
     */
    private final Scanner scanner = new Scanner(System.in);

    /**
     * The game storage manager for saving and loading game state.
     */
    private final GameStorage gameStorage = new GameStorage();

    /**
     * Constructs a new game for the given player.
     *
     * @param player  the player that will play this game
     * @param scanner the scanner used to read the player input
     */
    public Game() {
        this.player = new Player("Hero", 100, 10);

        // We create the world and place the player in the starting room
        this.createWorld();
    }

    private void createWorld() {
        Enemy ogre = new Enemy("Gargoyle", "A pale dark flying entity", 75, 5);
        NPC merchant = new NPC("Godwin", "A friendly merchant with a wide variety of goods.", 100, 0);

        Room initialRoom = new Room("You are in a large, brightly lit hall.", new ArrayList<>(), new ArrayList<>(List.of(ogre, merchant)));

        player.addItem(new ElixirItem());

        player.setCurrentRoom(initialRoom);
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
        System.out.println(" (6) Quicksave");
        System.out.println(" (7) Quickload");
        System.out.println(" (8) Load Game");
        System.out.println(" (9) Save Game");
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

            case 5 -> handleQuests();

            case 6 -> handleLoadGame();

            case 7 -> handleSaveGame();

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

        Settings settings = Settings.getInstance();

        switch (difficultyInput) {
            case 0 -> {
                settings.setDifficultyMultiplier(0.75f);
                System.out.println("You selected Easy mode.");
            }
            case 1 -> {
                settings.setDifficultyMultiplier(1.0f);
                System.out.println("You selected Medium mode.");
            }
            case 2 -> {
                settings.setDifficultyMultiplier(1.25f);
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


    public void setWorld(Player newPlayer, Room newCurrentRoom) {
        player = newPlayer;
        player.setCurrentRoom(newCurrentRoom);
    }

    public void setSettings(Settings settings) {
        Settings.getInstance().setDifficultyMultiplier(settings.getDifficultyMultiplier());
    }

    private void handleLoadGame() {
        System.out.println("Load/Save not implemented yet.");

        // Show available saves
        List<String> saves = gameStorage.listSaves();

        if (saves.isEmpty()) {
            System.out.println("No saves found.");
            return;
        }

        System.out.println("Available saves:");
        for (int i = 0; i < saves.size(); i++) {
            System.out.println(" (" + i + ") " + saves.get(i));
        }

        System.out.println("Select save to load:");
        int choice = scanner.nextInt();
        if (choice < 0 || choice >= saves.size()) {
            System.out.println("Invalid choice.");
            return;
        }

        gameStorage.loadGame(this, saves.get(choice));
    }

    private void handleSaveGame() {
        System.out.println("Load/Save not implemented yet.");

        System.out.println("Enter a name for the save:");
        String saveName = scanner.next();

        gameStorage.saveGame(saveName, player, player.getCurrentRoom(), Settings.getInstance());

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
