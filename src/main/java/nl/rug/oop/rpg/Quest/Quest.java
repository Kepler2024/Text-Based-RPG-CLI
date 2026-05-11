package nl.rug.oop.rpg.Quest;

import java.io.Serializable;

import nl.rug.oop.rpg.Core.Player;

/**
 * An abstract quest that the player can undertake.
 */
public abstract class Quest implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * A short description for the quest.
     */
    private final String description;
    /**
     * The quest's name.
     */
    private final String name;

    /**
     * Constructs a new quest with a given name and description.
     *
     * @param name        the name of the quest
     * @param description a short description of the quest
     */
    public Quest(String name, String description) {
        this.name = name;
        this.description = description;
    }

    /**
     * Returns the name of the quest.
     *
     * @return quest's name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the description of the quest.
     *
     * @return quest's description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Checks whether the specific quest has been completed buy the player.
     *
     * @param player the player to check completion for
     * @return true id the quest is completed, false otherwise
     */
    public abstract boolean isCompleted(Player player);

}
