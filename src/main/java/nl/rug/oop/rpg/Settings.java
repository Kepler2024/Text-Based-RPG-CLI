package nl.rug.oop.rpg;

public class Settings {
    public static float difficultyMultiplier = 1.0f;

    public static float getDifficultyMultiplier() {
        return difficultyMultiplier;
    }

    public static void setDifficultyMultiplier(float value) {
        difficultyMultiplier = value;
    }
}