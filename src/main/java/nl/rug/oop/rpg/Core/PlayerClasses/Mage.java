package nl.rug.oop.rpg.Core.PlayerClasses;

import nl.rug.oop.rpg.Core.Player;

/**
 * Mage class with moderate damage and healing capabilities.
 */
public class Mage extends Player {
    /**
     * Constructs a new Mage with balanced starting stats.
     *
     * @param name the name of the mage
     */
    public Mage(String name) {
        super(name, 100, 10);
    }

    @Override
    public String getClassName() {
        return "Mage";
    }

    @Override
    public String getClassDescription() {
        return "Mage - Balanced damage that heals after every fight";
    }

}
