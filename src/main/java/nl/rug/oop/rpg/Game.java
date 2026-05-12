package nl.rug.oop.rpg;

import nl.rug.oop.rpg.Core.*;
import nl.rug.oop.rpg.Core.PlayerClasses.Assassin;
import nl.rug.oop.rpg.Core.PlayerClasses.Knight;
import nl.rug.oop.rpg.Core.PlayerClasses.Tank;
import nl.rug.oop.rpg.Door.Door;
import nl.rug.oop.rpg.NPC.Enemy.Enemy;
import nl.rug.oop.rpg.NPC.NPC;
import nl.rug.oop.rpg.Quest.DefeatQuest;
import nl.rug.oop.rpg.Quest.Quest;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * Manages the main game loop and all player interactions.
 */
public class Game {

    /**
     * Scanner used to read console input.
     */
    private final Scanner scanner = new Scanner(System.in);
    /**
     * Storage manager used for saving and loading.
     */
    private final GameStorage gameStorage = new GameStorage();
    /**
     * The player participating in this game.
     */
    private Player player;

    /**
     * Constructs a new Game and initialises the world.
     */
    public Game() {
        System.out.println("Dear fellow hero,");
        System.out.println("You are a forgotten hero in the land of Eldoria");
        System.out.println("Once a hero but you chose to live a peaceful life in the countryside.");
        System.out.println("Eldoria has lost all hope since the High Table has lost their lives.");
        System.out.println("Everyone is now counting on you.");
        System.out.println("Defeat the evil forces that have made Earth pure chaos...\n");

        showClassSelection();

        System.out.println("Now that you have chosen your path, let us begin our journey");
        System.out.println("The king has tasked you with a perilous quest...");
        System.out.println("Enter the Lord's Guild, the most evil place on Earth...\n");

        System.out.println("You are now standing at the entrace.");

        createWorld();
    }

    /**
     * Displays class selection menu and creates player based on choice.
     */
    private void showClassSelection() {
        System.out.println("Select your class:");
        System.out.println(" (0) Knight - High health, balanced stats");
        System.out.println(" (1) Assassin - High damage, excellent dodge");
        System.out.println(" (2) Tank - High health, defensive capabilities");
        System.out.println("\nEnter your choice (0-2): ");

        try {
            int choice = scanner.nextInt();
            scanner.nextLine();
            player = createPlayerByClass(choice);
            System.out.println("\nYou have chosen the " + player.getClassName() + "!\n");
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Defaulting to Knight.");
            scanner.nextLine();
            player = new Knight("Hero");
        }
    }

    /**
     * Creates a player based on the selected class.
     *
     * @param choice the class choice (0=Archer, 1=Mage, 2=Knight)
     * @return the created player
     */
    private Player createPlayerByClass(int choice) {
        return switch (choice) {
            case 0 -> new Knight("Hero");
            case 1 -> new Assassin("Hero");
            case 2 -> new Tank("Hero");
            default -> new Knight("Hero");
        };
    }

    /**
     * Creates the game world with rooms, NPCs, and enemies.
     */
    private void createWorld() {
        WorldBuilder builder = new WorldBuilder();
        Room startingRoom = builder.build();
        player.setCurrentRoom(startingRoom);
        offerQuestsForCurrentRoom();
    }

    /**
     * Runs the main game loop until the player dies.
     */
    public void start() {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("\nGame over!");
        }));

        while (player.isAlive() && !isFinalQuestCompleted()) {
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

        if (isFinalQuestCompleted()) {
            showVictoryDialogue();
        } else if (!player.isAlive()) {
            System.out.println("\nGame over! You failed to save Eldoria from chaos.");
        }
    }

    /**
     * Prints the main interaction menu.
     */
    private void printMenu() {
        System.out.println("\nWhat do you want to do? (" + player.getClassName() +
                " - HP: " + player.getHealth() + "/" + player.getMaxHealth() +
                " - DMG: " + player.getDamage() + ")");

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
        System.out.println(" (10) Quit Game");
    }

    /**
     * Sends the player's menu choice to the correct handler.
     *
     * @param input menu option chosen
     */
    private void handleInput(int input) {
        switch (input) {
            case 0 -> handleLookAround();
            case 1 -> handleDoors();
            case 2 -> handleNPCs();
            case 3 -> handleDifficulty();
            case 4 -> handleItems();
            case 5 -> handleQuests();
            case 6 -> handleQuickSave();
            case 7 -> handleQuickLoad();
            case 8 -> handleSaveGame();
            case 9 -> handleLoadGame();
            case 10 -> {
                System.exit(0);
            }
            default -> System.out.println("Invalid option, try again.");
        }
        checkForChest();
    }

    /**
     * Handles looking around the current room, including chest interaction.
     */
    private void handleLookAround() {
        player.getCurrentRoom().inspect();

        offerQuestsForCurrentRoom();
        Chest chest = player.getCurrentRoom().getChest();

        if (player.getCurrentRoom().hasChestAppeared() && chest != null) {
            System.out.println("\nA treasure chest is glowing in the corner!");
            System.out.println("Would you like to open it? (y/n): ");
            String response = scanner.nextLine().trim().toLowerCase();

            if (response.equals("y") && !chest.isOpened()) {
                chest.interact(player);
                System.out.println("Equip this weapon? (y/n): ");
                String equipResponse = scanner.nextLine().trim().toLowerCase();

                if (equipResponse.equals("y")) {
                    chest.getWeapon().use(player);
                }
            }
        }
    }

    /**
     * Handles door interaction.
     */
    private void handleDoors() {
        System.out.println("\nYou look if there is a door...\n");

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

        System.err.println("");

        if (doorInput == -1) {
            System.out.println("You decide to stay in the current room.");
        } else if (doorInput >= 0 && doorInput < doors.size()) {
            Door selectedDoor = doors.get(doorInput);
            selectedDoor.interact(player);

            offerQuestsForCurrentRoom();
        } else {
            System.out.println("Option does not exist.");
        }
    }

    /**
     * Handles NPC interaction.
     */
    private void handleNPCs() {
        System.out.println("\nYou look if there's someone here.");

        ArrayList<NPC> npcs = new ArrayList<>(player.getCurrentRoom().getNpcs());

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
     * Handles difficulty selection.
     */
    private void handleDifficulty() {
        System.out.println("\nDifficulty options:");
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

    /**
     * Handles inventory interaction.
     */
    private void handleItems() {
        InventoryUI.handleItems(player, scanner);
    }

    /**
     * Offers quests for enemies in the current room.
     * Only adds quests for enemies that don't already have an active quest.
     */
    private void offerQuestsForCurrentRoom() {
        ArrayList<Enemy> roomEnemies = player.getCurrentRoom().getEnemies();

        for (Enemy enemy : roomEnemies) {
            if (hasQuestForEnemy(enemy)) {
                continue;
            }
            DefeatQuest newQuest = new DefeatQuest(enemy);
            player.addQuest(newQuest);
        }
    }

    /**
     * Checks if the player already has a quest to defeat the given enemy.
     *
     * @param enemy the enemy to check
     * @return true if a quest for this enemy exists, false otherwise
     */
    private boolean hasQuestForEnemy(Enemy enemy) {
        for (Quest quest : player.getQuests()) {
            if (quest instanceof DefeatQuest defeatQuest) {
                if (defeatQuest.getTargetEnemy() == enemy) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Offers quests for enemies in the current room.
     * Only adds quests for enemies that don't already have an active quest.
     */
    private void offerQuestsForCurrentRoom() {
        ArrayList<Enemy> roomEnemies = player.getCurrentRoom().getEnemies();

        for (Enemy enemy : roomEnemies) {
            if (hasQuestForEnemy(enemy)) {
                continue;
            }
            DefeatQuest newQuest = new DefeatQuest(enemy);
            player.addQuest(newQuest);
        }
    }

    /**
     * Checks if the player already has a quest to defeat the given enemy.
     *
     * @param enemy the enemy to check
     * @return true if a quest for this enemy exists, false otherwise
     */
    private boolean hasQuestForEnemy(Enemy enemy) {
        for (Quest quest : player.getQuests()) {
            if (quest instanceof DefeatQuest defeatQuest) {
                if (defeatQuest.getTargetEnemy() == enemy) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Displays quests.
     */
    private void handleQuests() {
        ArrayList<Quest> quests = player.getQuests();

        System.err.println("");

        if (quests.isEmpty()) {
            System.out.println("You have no quests.");
            return;
        }

        System.out.println("Quests:");
        for (int i = 0; i < quests.size(); i++) {
            Quest quest = quests.get(i);
            String status = quest.isCompleted(player) ? "- [COMPLETED]" : "- [IN PROGRESS]";

            System.out.println(" (" + i + ") " + quest.getName() + " " + status);
            System.out.println("     " + quest.getDescription());
        }
    }

    /**
     * Quicksaves the game.
     */
    private void handleQuickSave() {
        gameStorage.quicksave(player);
    }

    /**
     * Quickloads the game.
     */
    private void handleQuickLoad() {
        Player loaded = gameStorage.quickLoad();
        if (loaded != null) {
            player = loaded;
        }
    }

    /**
     * Handles named save.
     */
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

    /**
     * Handles named load.
     */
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
     * Checks if all enemies in the current room are defeated and spawns a chest if
     * so.
     */
    private void checkForChest() {
        Room currentRoom = player.getCurrentRoom();
        if (currentRoom.areAllEnemiesDefeated() && !currentRoom.hasChestAppeared()) {
            currentRoom.spawnChest();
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

    /**
     * Shows the victory dialogue when the player defeats The Evil Lord.
     */
    private void showVictoryDialogue() {
        System.out.println("\nYou have defeated The Evil Lord");
        System.out.println("The sun shines again on Eldoria, humanity is saved thanks to you!");
        System.out.println("Your actions will be remembered, hero.");

        System.out.println("Thank you for playing!");
    }

    /**
     * Checks if the final quest (defeat The Evil Lord) is completed.
     *
     * @return true if the final quest is completed, false otherwise
     */
    private boolean isFinalQuestCompleted() {
        for (Quest quest : player.getQuests()) {
            if (quest.getName().contains("Evil Lord") && quest.isCompleted(player)) {
                return true;
            }
        }
        return false;
    }

}
