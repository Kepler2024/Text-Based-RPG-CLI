package nl.rug.oop.rpg.Quest;

import nl.rug.oop.rpg.Core.Player;
import nl.rug.oop.rpg.NPC.Enemy.Enemy;

/**
 * A quest that is completed when a specific enemy is defeated.
 */
public class DefeatQuest extends Quest {

    /**
     * The enemy that must be defeated to complete this quest.
     */
    private final Enemy targetEnemy;

    /**
     * Constructs a new DefeatQuest for the given target enemy.
     *
     * @param targetEnemy the enemy that must be defeated
     */
    public DefeatQuest(Enemy targetEnemy) {
        super(
                "Defeat " + targetEnemy.getName(), " Defeat the enemy named: " + targetEnemy.getName()
        );
        this.targetEnemy = targetEnemy;
    }

    /**
     * Returns the target enemy for this quest.
     *
     * @return the target enemy
     */
    public Enemy getTargetEnemy() {
        return targetEnemy;
    }

    /**
     * Returns true when the target enemy has been defeated.
     *
     * @param player the player to check completion for
     * @return true if the target enemy is dead, false otherwise
     */
    @Override
    public boolean isCompleted(Player player) {
        return !targetEnemy.isAlive(); //completed whn target enemy is dead
    }
}
