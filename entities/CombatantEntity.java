package entities;

public abstract class CombatantEntity extends Entity implements Combatant {

    private int health;
    private int maxHealth;
    private int baseAttack;
    private int baseDefense;

    public CombatantEntity(String name, int level, int health, int attack, int defense) {
        super(name, level);
        
        this.health = health;
        this.maxHealth = health;
        this.baseAttack = attack;
        this.baseDefense = defense;
    }
    public int getHealth() { return health; }
    public int getMaxHealth() { return maxHealth; }
    public int getBaseAttack() { return baseAttack; }
    public int getBaseDefense() { return baseDefense; }
    public int getEffectiveAttack() { return getBaseAttack(); }
    public int getEffectiveDefense() { return getBaseDefense(); }
    
    public boolean isAlive() { return health > 0; }

    public final void takeDamage(int damage) { 
        if (damage <= 0) return;

        health = Math.max(0, health - damage); 
    }

    public final void heal(int amount) { 
        if (amount <= 0) return;

        health = Math.min(maxHealth, health + amount); 
    }

    @Override
    public void attack(Combatant target) {
        int damage = getEffectiveAttack();

        target.takeDamage(damage);
    }
    
}
