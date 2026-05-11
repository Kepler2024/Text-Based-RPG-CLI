package nl.rug.oop.rpg.Core;

import java.io.Serializable;

/**
 * Holds global game settings such as the difficulty multiplier.
 */
public class Settings implements Serializable {

    private static final long serialVersionUID = 42L;

    /**
     * Singleton instance of the Settings class.
     */
    private static final Settings INSTANCE = new Settings();

    /**
     * Multiplier applied to enemy damage.
     * 1.0 = normal, below 1.0 = easier, above 1.0 = harder.
     */
    private float difficultyMultiplier = 1.0f;

    /**
     * Private constructor to prevent external instantiation.
     */
    private Settings() {
    }

    /**
     * Returns the singleton Settings instance.
     *
     * @return settings instance
     */
    public static Settings getInstance() {
        return INSTANCE;
    }

    /**
     * Returns the current difficulty multiplier.
     *
     * @return difficulty multiplier
     */
    public float getDifficultyMultiplier() {
        return difficultyMultiplier;
    }

    /**
     * Sets the difficulty multiplier.
     *
     * @param value new difficulty multiplier
     */
    public void setDifficultyMultiplier(float value) {
        difficultyMultiplier = value;
    }
}