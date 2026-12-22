package entities.interfaces;

import combat.DamageResult;

public interface Defender {
    DamageResult takeDamage(int amount);
    int getEffectiveDefense();
}