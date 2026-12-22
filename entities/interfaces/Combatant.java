package entities.interfaces;

public interface Combatant extends Attacker, Defender {

    String getName();
    int getLevel();

    boolean isAlive();
    int getCurrentHealth();
    int getMaxHealth();

    int getEffectiveAttack();
    int getEffectiveDefense();
    
}