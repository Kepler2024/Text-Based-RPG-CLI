package nl.rug.oop.rpg.Core;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Immutable result of a single attack roll: how much damage was dealt,
 * whether it missed, and whether it was a critical hit.
 */
@Getter
@AllArgsConstructor
public class AttackResult {
    /** The damage dealt by the attack (0 if missed). */
    private final int damage;
    /** Whether the attack missed entirely. */
    private final boolean missed;
    /** Whether the attack was a critical hit. */
    private final boolean critical;
}
