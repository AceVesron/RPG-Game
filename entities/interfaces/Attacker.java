package entities.interfaces;

import combat.DamageResult;

public interface Attacker {
    DamageResult attack(Combatant target);
    int getEffectiveAttack();
}