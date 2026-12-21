package entities;

public interface Combatant extends Attacker, Defender {
    boolean isAlive();
    int getHealth();
}