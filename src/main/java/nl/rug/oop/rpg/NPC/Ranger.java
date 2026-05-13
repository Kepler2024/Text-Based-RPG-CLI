package nl.rug.oop.rpg.NPC;

import nl.rug.oop.rpg.NPC.Enemy.Enemy;
import nl.rug.oop.rpg.Quest.DefeatQuest;

/**
 * A ranger NPC who gives the player a defeat quest.
 */
public class Ranger extends NPC {

    /**
     * Constructs a new ranger.
     *
     * @param targetEnemy the enemy the player must defeat
     */
    public Ranger(Enemy targetEnemy) {
        super(
                "Ranger Thorne",
                "A vigilant ranger who watches over the forest paths.",
                120,
                2
        );
        setQuest(new DefeatQuest(targetEnemy));
    }
}
