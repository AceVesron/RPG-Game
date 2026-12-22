package combat;

public class DamageResult {
    
    private final int attemptedDamage;
    private final int actualDamage;
    private final int remainingHealth;
    private final boolean targetDefeated;

    public DamageResult(
        int attemptedDamage, 
        int actualDamage, 
        int remainingHealth, 
        boolean targetDefeated
    ) {
        if (attemptedDamage < 0) {
            throw new IllegalArgumentException("Attempted damage cannot be negative");
        }
        if (actualDamage < 0) {
            throw new IllegalArgumentException("Actual damage cannot be negative");
        }
        if (remainingHealth < 0) {
            throw new IllegalArgumentException("Remaining health cannot be negative");
        }
        
        this.attemptedDamage = attemptedDamage;
        this.actualDamage = actualDamage;
        this.remainingHealth = remainingHealth;
        this.targetDefeated = targetDefeated;
    }

    public int getAttemptedDamage() {
        return attemptedDamage;
    }

    public int getActualDamage() {
        return actualDamage;
    }

    public int getRemainingHealth() {
        return remainingHealth;
    }

    public boolean isTargetDefeated() {
        return targetDefeated;
    }
}
