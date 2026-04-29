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
  @SuppressWarnings("resource")
  public static void main(String[] args) {
    Room initialRoom = new Room("You are in a large, brightly lit hall.", new java.util.ArrayList<>());

    Player player = new Player("Hero");
    player.currentRoom = initialRoom;

    Scanner scanner = new Scanner(System.in);
    while (true) {
      System.out.println("What do you want to do?");

            System.out.println(" (0) Look around");
            System.out.println(" (1) Move to another room");

            int input = scanner.nextInt();
                
            if(input == 0){
                player.currentRoom.inspect();
            } else if(input == 1){
                ArrayList<Door> doors = player.currentRoom.doors;
                for (Door door : doors) {
                    System.out.println(" ( " + doors.indexOf(door) + " ) " + door.description);
                }
            }
        }

  }
}
