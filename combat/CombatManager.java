package combat;

import entities.interfaces.Combatant;

public class CombatManager {

    private final Combatant first;
    private final Combatant second;
    private final CombatLogger logger;

    public CombatManager(
        Combatant first, 
        Combatant second,
        CombatLogger logger
    ) {
        if (first == null || second == null) {
            throw new IllegalArgumentException("Combatants cannot be null");
        }

        if (logger == null) {
            throw new IllegalArgumentException("Logger cannot be null");
        }

        if (first == second) {
            throw new IllegalArgumentException("A combatant cannot fight itself");
        }

        this.first = first;
        this.second = second;
        this.logger = logger;
    }

    public CombatResult startCombat() {

        int turnCounter = 0;

        logger.combatStarted(first, second);

        while (first.isAlive() && second.isAlive()) {

            turnCounter++;
            logger.turnStarted(turnCounter);

            DamageResult firstAttack = first.attack(second);
            logger.attackPerformed(first, second, firstAttack);

            if (!second.isAlive()) {
                break;
            }

            DamageResult secondAttack = second.attack(first);
            logger.attackPerformed(second, first, secondAttack);
        }

        CombatResult result;

        if (!first.isAlive() && !second.isAlive()) {
            result = new CombatResult(
                CombatOutcome.DRAW, null, null, turnCounter
            );
        } else if (first.isAlive()) {
            result = new CombatResult(
                CombatOutcome.FIRST_COMBATANT_WON,
                first,
                second,
                turnCounter
            );
        } else {
            result = new CombatResult(
                CombatOutcome.SECOND_COMBATANT_WON,
                second,
                first,
                turnCounter
            );
        }

        logger.combatEnded(result);

        return result;
    }
    
}
