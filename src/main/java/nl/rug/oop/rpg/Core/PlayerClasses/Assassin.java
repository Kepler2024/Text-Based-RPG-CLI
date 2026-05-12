package nl.rug.oop.rpg.Core.PlayerClasses;

import nl.rug.oop.rpg.Core.Player;

/**
 * Assassin class with high damage and excellent dodge capabilities.
 */
public class Assassin extends Player {
    /**
     * Constructs a new Assassin with balanced starting stats.
     *
     * @param name the name of the assassin
     */
    public Assassin(String name) {
        super(name, 80, 22);
    }

    @Override
    public String getClassName() {
        return "Assassin";
    }

    @Override
    public String getClassDescription() {
        return "Assassin - High damage dealer with excellent dodge capabilities.";
    }
}
