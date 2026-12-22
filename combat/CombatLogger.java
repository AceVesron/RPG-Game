package combat;

import entities.interfaces.Combatant;

public interface CombatLogger {
    
    void combatStarted(Combatant first, Combatant second);

    void turnStarted(int turnNumber);

    void attackPerformed(
        Combatant attacker,
        Combatant target,
        DamageResult result
    );

    void combatEnded(CombatResult result);

}
