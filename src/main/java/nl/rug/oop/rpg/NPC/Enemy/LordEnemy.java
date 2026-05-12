package nl.rug.oop.rpg.NPC.Enemy;

import java.util.Random;

import nl.rug.oop.rpg.Interface.Attackable;

public class LordEnemy extends Enemy {

    private static final int MAX_FURY_COUNT = 3;
    private static final double FURY_CHANCE = 0.67;
    private static final double FURY_CONSECUTIVE_CHANCE = 0.40;

    private final Random random = new Random();

    public LordEnemy(String name, String description, int health, int damage) {
        super(name, description, health, damage);
    }

    @Override
    public void attack(Attackable target) {

        // Check if fury starts
        if (random.nextDouble() < FURY_CHANCE) {

            System.out.println("\nThe Evil Lord enters a furious state!");

            int furyCount = 0;

            while (furyCount < MAX_FURY_COUNT && target.isAlive()) {

                super.attack(target);
                furyCount++;

                if (furyCount >= MAX_FURY_COUNT || !target.isAlive()) {
                    break;
                }

                if (random.nextDouble() >= FURY_CONSECUTIVE_CHANCE) {
                    System.out.println("The Evil Lord's fury subsides." + "(Combo: " + furyCount + ")");
                    break;
                }
            }

        } else {
            super.attack(target);
        }
    }
}