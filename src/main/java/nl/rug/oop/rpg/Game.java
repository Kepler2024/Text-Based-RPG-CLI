package nl.rug.oop.rpg;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import nl.rug.oop.rpg.Core.GameStorage;
import nl.rug.oop.rpg.Core.Player;
import nl.rug.oop.rpg.Core.Room;
import nl.rug.oop.rpg.Core.Settings;
import nl.rug.oop.rpg.Door.Door;
import nl.rug.oop.rpg.Item.ElixirItem;
import nl.rug.oop.rpg.Item.Item;
import nl.rug.oop.rpg.Item.ShieldItem;
import nl.rug.oop.rpg.NPC.Enemy;
import nl.rug.oop.rpg.NPC.NPC;
import nl.rug.oop.rpg.Quest.CollectQuest;
import nl.rug.oop.rpg.Quest.DefeatQuest;
import nl.rug.oop.rpg.Quest.Quest;

/**
 * Manages the main game loop and all player interactions.
 */
public class Game {

    /** The player participating in this game. */
    private Player player;

    /** Scanner used to read console input. */
    private final Scanner scanner = new Scanner(System.in);

    /** Storage manager used for saving and loading. */
    private final GameStorage gameStorage = new GameStorage();

    /**
     * Constructs a new Game and initialises the world.
     */
    public Game() {
        player = new Player("Hero", 100, 10);
        createWorld();
    }

    /**
     * Creates the game world with rooms, NPCs, and enemies.
     */
    private void createWorld() {
        // Create Enemies
        Enemy goblin = new Enemy("Goblin", "A small green creature with sharp teeth", 30, 3);
        Enemy skeleton = new Enemy("Skeleton", "Bones rattling ominously", 50, 4);
        Enemy dragon = new Enemy("Dragon", "A massive winged beast breathing fire", 120, 8);

        // Create NPCs with varied purposes
        NPC shopkeeper = new NPC(
                "Shopkeeper", "A wise shopkeeper who sells rare items.", 100, 0
        );
        NPC blacksmith = new NPC(
                "Blacksmith", "A gruff blacksmith crafting weapons.", 100, 0
        );
        NPC guard = new NPC(
                "Captain Vale", "A seasoned knight protecting the kingdom.", 150, 2
        );

        // Create Items
        Item elixir1 = new ElixirItem();
        Item elixir2 = new ElixirItem();
        Item shield = new ShieldItem();

        // Create Quests
        DefeatQuest defeatGoblin = new DefeatQuest(goblin);
        DefeatQuest defeatDragon = new DefeatQuest(dragon);
        CollectQuest collectItems = new CollectQuest(3);

        // Room 1: Tavern (Starting Room)
        Room tavern = new Room(
                "You stand in a cozy tavern. The smell of ale and wood smoke fills the air. " + "A flickering fireplace casts dancing shadows on the walls.", new ArrayList<>(), new ArrayList<>(List.of(shopkeeper, blacksmith))
        );

        // Room 2: Forest Path
        Room forestPath = new Room(
                "A dense forest surrounds you. Ancient trees tower overhead, and you hear " + "the distant sounds of creatures moving through the underbrush.", new ArrayList<>(), new ArrayList<>(List.of(goblin))
        );

        // Room 3: Goblin Cave
        Room goblinCave = new Room(
                "A damp cave with glowing fungi on the walls. This is clearly a goblin lair. " + "You find treasures scattered about.", new ArrayList<>(), new ArrayList<>(List.of())
        );

        // Room 4: Skeleton Crypt
        Room crypt = new Room(
                "A dark, cold crypt filled with coffins. The air feels heavy and oppressive. " + "A skeleton shambles towards you.", new ArrayList<>(), new ArrayList<>(List.of(skeleton))
        );

        // Room 5: Dragon's Lair
        Room dragonLair = new Room(
                "You enter a massive cavern filled with gold and treasure. " + "A colossal dragon rests on a mountain of coins.", new ArrayList<>(), new ArrayList<>(List.of(dragon, guard))
        );

        // Create and connect Doors
        Door doorToForest = new Door("A wooden gate leading to the forest.");
        doorToForest.setDestination(forestPath);

        Door doorToCave = new Door("A cave entrance shrouded in darkness.");
        doorToCave.setDestination(goblinCave);

        Door doorToCrypt = new Door("A stone door with skeletal markings.");
        doorToCrypt.setDestination(crypt);

        Door doorToDragon = new Door("A grand golden door radiating heat.");
        doorToDragon.setDestination(dragonLair);

        Door doorBackToTavern1 = new Door("A path leading back to the tavern.");
        doorBackToTavern1.setDestination(tavern);

        Door doorBackToTavern2 = new Door("A path leading back to the tavern.");
        doorBackToTavern2.setDestination(tavern);

        Door doorBackToTavern3 = new Door("A path leading back to the tavern.");
        doorBackToTavern3.setDestination(tavern);

        Door doorBackToTavern4 = new Door("A path leading back to the tavern.");
        doorBackToTavern4.setDestination(tavern);

        // Assemble the world
        tavern.addDoor(doorToForest);
        tavern.addDoor(doorToCrypt);
        tavern.addDoor(doorToDragon);

        forestPath.addDoor(doorToCave);
        forestPath.addDoor(doorBackToTavern1);

        goblinCave.addDoor(doorBackToTavern2);

        crypt.addDoor(doorBackToTavern3);

        dragonLair.addDoor(doorBackToTavern4);

        // Add quests to player
        player.addQuest(defeatGoblin);
        player.addQuest(defeatDragon);
        player.addQuest(collectItems);

        // Set starting room
        player.setCurrentRoom(tavern);
    }

    /**
     * Runs the main game loop until the player dies.
     */
    public void start() {
        while (player.isAlive()) {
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

    /** Prints the main interaction menu. */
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
        System.out.println(" (8) Save Game");
        System.out.println(" (9) Load Game");
    }

    /**
     * Sends the player's menu choice to the correct handler.
     *
     * @param input menu option chosen
     */
    private void handleInput(int input) {
        switch (input) {
            case 0 -> player.getCurrentRoom().inspect();
            case 1 -> handleDoors();
            case 2 -> handleNPCs();
            case 3 -> handleDifficulty();
            case 4 -> handleItems();
            case 5 -> handleQuests();
            case 6 -> handleQuickSave();
            case 7 -> handleQuickLoad();
            case 8 -> handleSaveGame();
            case 9 -> handleLoadGame();
            default -> System.out.println("Invalid option, try again.");
        }
    }

    /** Handles door interaction. */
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

    /** Handles NPC interaction. */
    private void handleNPCs() {
        System.out.println("You look if there's someone here.");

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

    /** Handles difficulty selection. */
    private void handleDifficulty() {
        System.out.println("Difficulty options:");
        System.out.println(" (0) Easy");
        System.out.println(" (1) Medium");
        System.out.println(" (2) Hard");

        int difficultyInput = scanner.nextInt();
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

    /** Handles inventory interaction. */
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

    /** Displays quests. */
    private void handleQuests() {
        ArrayList<Quest> quests = player.getQuests();

        if (quests.isEmpty()) {
            System.out.println("You have no quests.");
            return;
        }

        System.out.println("Quests:");
        for (int i = 0; i < quests.size(); i++) {
            Quest quest = quests.get(i);
            String status = quest.isCompleted(player) ? "[COMPLETED]" : "[IN PROGRESS]";

            System.out.println(" (" + i + ") " + quest.getName() + " " + status);
            System.out.println("     " + quest.getDescription());
        }
    }

    /** Quicksaves the game. */
    private void handleQuickSave() {
        gameStorage.quicksave(player);
    }

    /** Quickloads the game. */
    private void handleQuickLoad() {
        Player loaded = gameStorage.quickLoad();
        if (loaded != null) {
            player = loaded;
        }
    }

    /** Handles named save. */
    private void handleSaveGame() {
        System.out.println("Filename?");
        String saveName = scanner.next();
        scanner.nextLine();

        String error = gameStorage.validateFilename(saveName);
        if (error != null) {
            System.err.println(error);
            return;
        }

        gameStorage.saveGame(saveName, player);
    }

    /** Handles named load. */
    private void handleLoadGame() {
        List<String> saves = gameStorage.listSaves();

        if (saves.isEmpty()) {
            System.out.println("No saves found.");
            return;
        }

        System.out.println("Which file? (-1 : none)");
        for (int i = 0; i < saves.size(); i++) {
            System.out.println(" (" + i + ") " + saves.get(i));
        }

        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == -1) {
            return;
        }

        if (choice >= 0 && choice < saves.size()) {
            String saveName = saves.get(choice).replace(".ser", "");
            Player loaded = gameStorage.loadGame(saveName);
            if (loaded != null) {
                player = loaded;
            }
        } else {
            System.out.println("Invalid choice.");
        }
    }

    /**
     * Restores the player and current room from a loaded game state.
     *
     * @param newPlayer      the loaded player
     * @param newCurrentRoom the loaded current room
     */
    public void setWorld(Player newPlayer, Room newCurrentRoom) {
        player = newPlayer;
        player.setCurrentRoom(newCurrentRoom);
    }

    /**
     * Applies a loaded settings object to the current settings instance.
     *
     * @param settings the settings to restore
     */
    public void setSettings(Settings settings) {
        Settings.getInstance().setDifficultyMultiplier(settings.getDifficultyMultiplier());
    }
}