package nl.rug.oop.rpg.Core;

import nl.rug.oop.rpg.Item.Item;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Stateless helper for inventory interaction. Lists the player's inventory,
 * prompts for a choice, and uses + removes the selected item.
 */
public class InventoryUI {

    /** Utility class — not instantiable. */
    private InventoryUI() {
    }

    /**
     * Lists the player's inventory and lets them pick one item to use.
     *
     * @param player  the player whose inventory is shown
     * @param scanner scanner used to read the user's choice
     * @return true if an item was actually consumed; false on cancel or empty inventory
     */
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

    /**
     * Prints the inventory contents and the selection prompt.
     *
     * @param items the items to list
     * @return true if there was anything to print, false if the inventory was empty
     */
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
