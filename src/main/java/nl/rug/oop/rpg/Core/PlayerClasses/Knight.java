package nl.rug.oop.rpg.Core.PlayerClasses;

import nl.rug.oop.rpg.Core.Player;

/**
 * Knight class with balanced stats across all attributes.
 */
public class Knight extends Player {
    /**
     * Constructs a new Knight with balanced starting stats.
     *
     * @param name the name of the knight
     */
    public Knight(String name) {
        super(name, 120, 14);
    }

    @Override
    public String getClassName() {
        return "Knight";
    }

    @Override
    public String getClassDescription() {
        return "Knight - Balanced warrior with high health and solid damage.";
    }
}
