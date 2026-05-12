package nl.rug.oop.rpg.Core;

import nl.rug.oop.rpg.Item.Item;
import java.util.ArrayList;
import java.util.Scanner;

public class InventoryUI {

    private InventoryUI() {
    }

    public static boolean handleItems(Player player, Scanner scanner) {

        ArrayList<Item> items = player.getInventory();
        if (printInventory(items)) {

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == -1) {
                return false;
            }

            if (choice >= 0 && choice < items.size()) {
                Item selected = items.get(choice);
                System.out.println("You used: " + selected.getName());
                selected.use(player);
                items.remove(choice);
                return true;
            } else {
                System.out.println("Invalid choice");
                return false;
            }
        } else {
            return false;
        }
    }

    private static boolean printInventory(ArrayList<Item> items) {

        if (items.isEmpty()) {
            System.out.println("Your inventory is empty");
            return false;
        }

        System.out.println("Inventory:");
        for (int i = 0; i < items.size(); i++) {
            System.out.println(" (" + i + ") " + items.get(i).getName());
            System.out.print("     ");
            items.get(i).inspect();
        }

        System.out.println("Select item to use (-1 to skip):");
        return true;
    }

}
