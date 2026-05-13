package nl.rug.oop.rpg.Quest;

import nl.rug.oop.rpg.Core.Player;

/**
 * A quest that is completed when the player has collected a required number of items.
 */
public class CollectQuest extends Quest {

    /**
     * The minimum number of items the player must have to complete this quest.
     */
    private final int requiredAmount;

    /**
     * Constructs a new CollectQuest with the given required item count.
     *
     * @param requiredAmount the number of items the player must collect
     */
    public CollectQuest(int requiredAmount) {
        super(
                "Collect " + requiredAmount + " items",
                "Collect at least " + requiredAmount + " items in your inventory"
        );
        this.requiredAmount = requiredAmount;
    }

    /**
     * Returns true when the player's inventory has at least the required number of items.
     *
     * @param player the player to check completion for
     * @return true if the player has enough items, false otherwise
     */
    @Override
    public boolean isCompleted(Player player) {
        return player.getInventory().size() >= requiredAmount; //Check inventory size
    }

}
