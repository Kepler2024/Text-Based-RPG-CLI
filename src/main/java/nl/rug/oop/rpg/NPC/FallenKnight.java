package nl.rug.oop.rpg.NPC;

import nl.rug.oop.rpg.Core.Player;
import nl.rug.oop.rpg.Item.ShieldItem;

/**
 * The Fallen Knight NPC who grants the player a shield upon interaction.
 */
public class FallenKnight extends NPC {
    /**
     * Whether the shield has already been given to the player.
     */
    private boolean shieldGiven = false;

    /**
     * Constructs a new FallenKnight NPC.
     *
     * @param name        the name of the knight
     * @param description a short description of the knight
     * @param health      the starting health of the knight
     * @param damage      the damage the knight deals per attack
     */
    public FallenKnight(String name, String description, int health, int damage) {
        super(name, description, health, damage);
    }

    /**
     * Grants a shield to the player upon interaction.
     *
     * @param player the player interacting with this knight
     */
    @Override
    public void interact(Player player) {
        if (!shieldGiven) {
            ShieldItem shield = new ShieldItem();
            System.out.println("The fallen knight says: 'Take this shield. You'll need it.'");
            player.addItem(shield);
            shieldGiven = true;
        } else {
            System.out.println("The fallen knight nods weakly.");
        }
        super.interact(player);
    }
}
