package entities;

public interface Combatant extends Attacker, Defender {
    boolean isAlive();
    int getCurrentHealth();
    int getMaxHealth();
}