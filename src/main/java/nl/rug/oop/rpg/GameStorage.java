package nl.rug.oop.rpg;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;


public class GameStorage {
    public GameStorage() {
        // Create the storage directory if it doesn't exist
        if (!new File("savedfiles").exists()) {
            new File("savedfiles").mkdir();
        }
    }

    private Object loadObject(String filename, String saveName) {
        try {
            FileInputStream fis = new FileInputStream("savedfiles/" + saveName + "/" + filename);
            try (ObjectInputStream ois = new ObjectInputStream(fis)) {
                return ois.readObject();
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Failed to load object from file: " + e.getMessage());
            return null;
        }
    }

    private void saveObject(Object o, String filename, String saveName) {
        try {
            FileOutputStream fos = new FileOutputStream("savedfiles/" + saveName + "/" + filename);
            try (ObjectOutputStream oos = new ObjectOutputStream(fos)) {
                oos.writeObject(o);
            }
        } catch (IOException e) {
            System.out.println("Failed to save object to file: " + e.getMessage());
        }
    }

    public void printSaveFiles() {
        File storageDir = new java.io.File("storage");
        String[] files = storageDir.list();
        if (files != null) {
            System.out.println("Saved game files:");
            for (String file : files) {
                System.out.println("- " + file);
            }
        } else {
            System.out.println("No saved game files found.");
        }
    }

    public void loadGame(Game game, String saveName) {

        // Load player 
        Player player = (Player) loadObject("player.dat", saveName);

        // Load current room
        Room currentRoom = (Room) loadObject("current_room.dat", saveName);

        // Load settings
        Settings settings = (Settings) loadObject("settings.dat", saveName);

        if (player == null || currentRoom == null || settings == null) {
            System.out.println("No saved game found.");
            return;
        }


        game.setWorld(player, currentRoom);
        game.setSettings(settings);


        System.err.println("Game loaded successfully!");
    }

    public void saveGame(String saveName, Player player, Room currentRoom, Settings settings) {
        if (player == null || currentRoom == null || settings == null) {
            System.out.println("Cannot save game: missing player, room, or settings.");
            return;
        }

        // Create folder for this save if it doesn't exist
        File saveDir = new java.io.File("savedfiles/" + saveName);

        if (!saveDir.exists()) {
            saveDir.mkdirs();
        }

        saveObject(player, "player.dat", saveName);
        saveObject(currentRoom, "current_room.dat", saveName);
        saveObject(settings, "settings.dat", saveName);

        System.err.println("Game saved successfully!");
    }

    public List<String> listSaves() {
        java.io.File storageDir = new java.io.File("savedfiles");
        String[] files = storageDir.list();
        if (files != null) {
            return java.util.Arrays.asList(files);
        } else {
            return java.util.Collections.emptyList();
        }
    }


}
