package nl.rug.oop.rpg;

/**
 * Holds global game settings such as the current difficulty multiplier.
 */
public class Settings {
    /**
     * Multiplier applied to attack damage based on the chosen difficulty.
     */
    private static float difficultyMultiplier = 1.0f;

    /**
     * Returns the current difficulty multiplier.
     *
     * @return the active difficulty multiplier
     */
    public static float getDifficultyMultiplier() {
        return difficultyMultiplier;
    }

    /**
     * Sets the difficulty multiplier used to scale attack damage.
     *
     * @param value the new difficulty multiplier
     */
    public static void setDifficultyMultiplier(float value) {
        difficultyMultiplier = value;
    }
}
