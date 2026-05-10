package nl.rug.oop.rpg;

import java.io.Serializable;

/**
 * Holds global game settings such as the current difficulty multiplier.
 */

public class Settings implements Serializable {
    private static final long serialVersionUID = 42L;

    /**
     * Multiplier applied to attack damage based on the chosen difficulty.
     */

    private static final Settings INSTANCE = new Settings();

    private float difficultyMultiplier = 1.0f;

    private Settings() {
    }

    public static Settings getInstance() {
        return INSTANCE;
    }

    /**
     * Returns the current difficulty multiplier.
     *
     * @return the active difficulty multiplier
     */
    public float getDifficultyMultiplier() {
        return difficultyMultiplier;
    }

    /**
     * Sets the difficulty multiplier used to scale attack damage.
     *
     * @param value the new difficulty multiplier
     */
    public void setDifficultyMultiplier(float value) {
        difficultyMultiplier = value;
    }
}
