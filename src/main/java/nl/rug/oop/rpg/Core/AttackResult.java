package nl.rug.oop.rpg.Core;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AttackResult {
    private final int damage;
    private final boolean missed;
    private final boolean critical;
}
