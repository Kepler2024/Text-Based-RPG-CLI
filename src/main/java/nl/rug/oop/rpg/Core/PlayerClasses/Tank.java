package nl.rug.oop.rpg.Core.PlayerClasses;

import nl.rug.oop.rpg.Core.Player;

/**
 * Tank class with high health and defensive capabilities.
 */
public class Tank extends Player {
    /**
     * Constructs a new Tank with balanced starting stats.
     *
     * @param name the name of the tank
     */
    public Tank(String name) {
        super(name, 180, 10);
    }

    @Override
    public String getClassName() {
        return "Tank";
    }

    @Override
    public String getClassDescription() {
        return "Tank - High health and defensive capabilities";
    }

}
