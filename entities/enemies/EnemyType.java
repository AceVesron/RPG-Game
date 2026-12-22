package entities.enemies;

import entities.interfaces.Combatant;

public interface EnemyType extends Combatant {
    int getGoldReward();
    int getExperienceReward();
    String getName();
    int getLevel();
}
