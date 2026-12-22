package decorators;

import combat.DamageResult;
import entities.enemies.EnemyType;

public class ArmoredDecorator extends EnemyDecorator {

    public ArmoredDecorator(EnemyType enemy) {
        super(enemy);
    }

    @Override
    public DamageResult takeDamage(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Damage amount cannot be negative");
        }

        int reducedDamage = amount / 2 + amount % 2;

        DamageResult result = super.takeDamage(reducedDamage);

        return new DamageResult(
            amount, 
            result.getActualDamage(), 
            result.getRemainingHealth(), 
            result.isTargetDefeated()
        );
    }

    @Override
    public String getName() {
        return "Armored " + super.getName();
    }
    
}
