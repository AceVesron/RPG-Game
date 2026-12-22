package decorators;

import combat.DamageResult;
import entities.enemies.EnemyType;
import entities.interfaces.Combatant;

public abstract class EnemyDecorator implements EnemyType {
    
    protected EnemyType enemy;

    public EnemyDecorator(EnemyType enemy) {
        if (enemy == null) {
            throw new IllegalArgumentException("Enemy cannot be null");
        }
        this.enemy = enemy;
    }

    public EnemyType getEnemy() {
        return enemy;
    }

    @Override
    public String getName() {
        return enemy.getName();
    }

    @Override
    public int getLevel() {
        return enemy.getLevel();
    }

    @Override
    public int getGoldReward() {
        return enemy.getGoldReward();
    }

    @Override
    public int getExperienceReward() {
        return enemy.getExperienceReward();
    }

    @Override
    public boolean isAlive() {
        return enemy.isAlive();
    }

    @Override
    public int getCurrentHealth() {
        return enemy.getCurrentHealth();
    }

    @Override
    public int getMaxHealth() {
        return enemy.getMaxHealth();
    }

    @Override
    public DamageResult attack(Combatant target) {
        return enemy.attack(target);
    }

    @Override
    public DamageResult takeDamage(int amount) {
        return enemy.takeDamage(amount);
    }

    @Override
    public int getEffectiveAttack() {
        return enemy.getEffectiveAttack();
    }

    @Override
    public int getEffectiveDefense() {
        return enemy.getEffectiveDefense();
    }

}
