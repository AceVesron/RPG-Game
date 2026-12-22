package combat;

import entities.interfaces.Combatant;

public class ConsoleCombatLogger implements CombatLogger {

    @Override
    public void combatStarted(Combatant first, Combatant second) {
        System.out.println(
            "Combat started between " +
            first.getName() + " and " + second.getName()
        );
    }

    @Override
    public void turnStarted(int turnNumber) {
        System.out.println("\nTurn " + turnNumber);
    }

    @Override
    public void attackPerformed(
        Combatant attacker, 
        Combatant target, 
        DamageResult result
    ) {
        System.out.println(
            attacker.getName() + " attacks " + target.getName() +
            " for " + result.getActualDamage() + " damage."
        );

        System.out.println(
            target.getName() + " has " +
            result.getRemainingHealth() + " health remaining."
        );

        if (result.isTargetDefeated()) {
            System.out.println(target.getName() + " has been defeated!");
        }
    }

    @Override
    public void combatEnded(CombatResult result) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'combatEnded'");
    }
    
}
