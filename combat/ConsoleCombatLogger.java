package combat;

import entities.interfaces.Combatant;

public class ConsoleCombatLogger implements CombatLogger {

    @Override
    public void combatStarted(Combatant first, Combatant second) {
        System.out.println(
                "\nCombat started between " +
                        first.getName() + " and " + second.getName());
    }

    @Override
    public void turnStarted(int turnNumber) {
        System.out.println("\nTurn " + turnNumber);
    }

    @Override
    public void attackPerformed(
            Combatant attacker,
            Combatant target,
            DamageResult result) {
        System.out.println(
                attacker.getName() + " attacks " + target.getName() +
                        " for " + result.getActualDamage() + " damage.");

        System.out.println(
                target.getName() + " has " +
                        result.getRemainingHealth() + " health remaining.");

        if (result.isTargetDefeated()) {
            System.out.println(target.getName() + " has been defeated!");
        }
    }

    @Override
    public void combatEnded(CombatResult result) {
        System.out.println("\nCombat ended!");

        switch (result.getOutcome()) {
            case FIRST_COMBATANT_WON:
            case SECOND_COMBATANT_WON:
                System.out.println(
                        result.getWinner().getName() + " wins!");
                break;

            case DRAW:
                System.out.println("The combat ended in a draw!");
                break;
        }

        System.out.println(
                "Total turns: " + result.getTotalTurns());
    }

}
