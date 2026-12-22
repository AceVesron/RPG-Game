package combat;

import entities.interfaces.Combatant;

/**
 * CombatResult
 */
public class CombatResult {

    private final CombatOutcome outcome;
    private final Combatant winner;
    private final Combatant loser;
    private final int totalTurns;

    public CombatResult(
        CombatOutcome outcome,
        Combatant winner,
        Combatant loser,
        int totalTurns
    ) {
        if (outcome == null ) {
            throw new IllegalArgumentException("Outcome cannot be null");
        }
        if (totalTurns < 0) {
            throw new IllegalArgumentException("Total turns cannot be negative");
        }
        if (outcome == CombatOutcome.DRAW) {
          if (winner != null || loser != null) {
              throw new IllegalArgumentException("A draw cannot have a winner or loser");
          }
        } else if (winner == null || loser == null) {
            throw new IllegalArgumentException("A non-draw outcome must have both a winner and a loser");
        }
        this.outcome = outcome;
        this.winner = winner;
        this.loser = loser;
        this.totalTurns = totalTurns;
    }

    public CombatOutcome getOutcome() {
        return outcome;
    }

    public Combatant getWinner() {
        return winner;
    }

    public Combatant getLoser() {
        return loser;
    }

    public int getTotalTurns() {
        return totalTurns;
    }

}
