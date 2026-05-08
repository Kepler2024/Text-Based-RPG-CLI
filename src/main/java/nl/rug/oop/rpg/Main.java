package nl.rug.oop.rpg;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * The main class. This is the starting point.
 */
public class Main {
    /**
     * The main function initializes the world and starts the game.
     *
     * @param args - command line arguments
     */
    public static void main(String[] args) {

        Enemy ogre = new Enemy("Gargoyle", "A pale dark flying entity", 75, 5);
        NPC merchant = new NPC("Godwin", "A friendly merchant with a wide variety of goods.", 100, 0);

        Room initialRoom = new Room("You are in a large, brightly lit hall.", new ArrayList<>(),
                new ArrayList<>(List.of(ogre, merchant)));
        Player player = new Player("Hero", 100, 10);
        player.addItem(new ElixirItem());
        Scanner scanner = new Scanner(System.in);
        player.setCurrentRoom(initialRoom);

        Game game = new Game(player, scanner);
        game.start();
    }

}
