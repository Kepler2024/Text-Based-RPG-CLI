package nl.rug.oop.rpg;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Handles saving and loading of game state.
 */
public class GameStorage {

    /** Directory where save files are stored. */
    private static final String SAVE_DIRECTORY = "savedgames";

    /** Filename used for quicksave. */
    private static final String QUICKSAVE_FILE = "quicksave";

    /**
     * Constructs a GameStorage and ensures the save directory exists.
     */
    public GameStorage() {
        new File(SAVE_DIRECTORY).mkdirs();
    }

    /**
     * Saves the player to a file.
     *
     * @param saveName name of the save file
     * @param player player to save
     */
    public void saveGame(String saveName, Player player) {
        String path = SAVE_DIRECTORY + "/" + saveName + ".ser";

        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(path))) {

            oos.writeObject(player);
            System.out.println("Save successful.");

        } catch (IOException e) {
            System.err.println("Failed to save game: " + e.getMessage());
        }
    }

    /**
     * Loads a player from a save file.
     *
     * @param saveName name of the save file
     * @return loaded player or null if loading fails
     */
    public Player loadGame(String saveName) {
        String path = SAVE_DIRECTORY + "/" + saveName + ".ser";

        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(path))) {

            Player player = (Player) ois.readObject();
            System.out.println("Load successful.");
            return player;

        } catch (java.io.FileNotFoundException e) {
            System.err.println("Save file not found: " + path);
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Failed to load game: " + e.getMessage());
        }

        return null;
    }

    /**
     * Performs a quicksave.
     *
     * @param player player to save
     */
    public void quicksave(Player player) {
        saveGame(QUICKSAVE_FILE, player);
    }

    /**
     * Performs a quickload.
     *
     * @return loaded player or null if loading fails
     */
    public Player quickLoad() {
        return loadGame(QUICKSAVE_FILE);
    }

    /**
     * Validates a filename before saving.
     *
     * @param filename filename to validate
     * @return error message if invalid, otherwise null
     */
    public String validateFilename(String filename) {
        if (filename == null || filename.trim().isEmpty()) {
            return "Filename cannot be empty.";
        }

        if (filename.length() > 50) {
            return "Filename is too long (max 50 characters).";
        }

        File file = new File(SAVE_DIRECTORY + "/" + filename + ".ser");
        if (file.exists()) {
            return "A save file with that name already exists.";
        }

        return null;
    }

    /**
     * Lists all save files.
     *
     * @return list of save filenames
     */
    public List<String> listSaves() {
        File storageDir = new File(SAVE_DIRECTORY);

        String[] files = storageDir.list((dir, name) -> name.endsWith(".ser"));

        if (files != null && files.length > 0) {
            return Arrays.asList(files);
        }

        return Collections.emptyList();
    }
}
