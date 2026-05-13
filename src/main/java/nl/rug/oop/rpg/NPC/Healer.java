package nl.rug.oop.rpg.NPC;

import nl.rug.oop.rpg.Quest.CollectQuest;

/**
 * A healer NPC who gives the player a collect quest.
 */
public class Healer extends NPC {

    /**
     * Constructs a new healer.
     */
    public Healer() {
        super(
                "Healer Elira",
                "A kind healer who restores health and cures ailments.",
                100,
                1
        );
        setQuest(new CollectQuest(3));
    }
}
