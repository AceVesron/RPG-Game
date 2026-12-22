package entities;

import combat.DamageResult;
import entities.interfaces.Combatant;
import utils.Health;

public abstract class CombatantEntity extends Entity implements Combatant {

    private final Health health;
    private final int baseAttack;
    private final int baseDefense;

    public CombatantEntity(
        String name,
        int level,
        Health health,
        int attack,
        int defense
    ) {
        super(name, level);
        
        if (health == null) {
            throw new IllegalArgumentException("Health cannot be null");
        }
        if (attack < 0) {
            throw new IllegalArgumentException("Attack cannot be negative");
        }
        if (defense < 0) {
            throw new IllegalArgumentException("Defense cannot be negative");
        }
        this.health = health;
        this.baseAttack = attack;
        this.baseDefense = defense;
    }

    public int getCurrentHealth() { return health.getCurrentHealth(); }
    public int getMaxHealth() { return health.getMaxHealth(); }
    public int getBaseAttack() { return baseAttack; }
    public int getBaseDefense() { return baseDefense; }
    public int getEffectiveAttack() { return getBaseAttack(); }
    public int getEffectiveDefense() { return getBaseDefense(); }

    @Override
    public boolean isAlive() {
        return health.getCurrentHealth() > 0;
    }

    @Override
    public DamageResult takeDamage(int damage) {
        if (damage < 0) {
            throw new IllegalArgumentException("Damage must be a positive integer");
        }

        int preDamageHealth = getCurrentHealth();

        damage -= getEffectiveDefense();
        if (damage < 0) {
            damage = 0;
        }

        health.takeDamage(damage);

        int actualDamage = preDamageHealth - getCurrentHealth();

        return new DamageResult(damage, actualDamage, getCurrentHealth(), !isAlive());
    }

    @Override
    public DamageResult attack(Combatant target) {
        if (target == null) {
            throw new IllegalArgumentException("Target cannot be null");
        }
        int damage = getEffectiveAttack();

        return target.takeDamage(damage);
    }

    public void heal(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Healing amount must be a positive integer");
        }
        health.heal(amount);
    }
    

    
}
