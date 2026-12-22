package utils;

public class Health {

    private int health;
    private int maxHealth;

    public Health(int health) {
        this.health = health;
        this.maxHealth = health;
    }

    public int getCurrentHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public void increaseMaxHealth(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Increase amount must be a positive integer");
        }
        maxHealth += amount;
        health += amount; // Increase current health as well
    }

    public void withdrawMaxHealth(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Decrease amount must be a positive integer");
        }
        maxHealth = Math.max(1, maxHealth - amount); // Ensure max health doesn't go below 1
        health = Math.min(health, maxHealth); // Adjust current health if it exceeds new max
    }

    public final void takeDamage(int damage) { 
        if (damage < 0) {
            throw new IllegalArgumentException("Damage must be a positive integer");
        }

        health = Math.max(0, health - damage);
    }

    public final void heal(int amount) { 
        if (amount < 0) {
            throw new IllegalArgumentException("Healing amount must be a positive integer");
        }

        health = Math.min(maxHealth, health + amount);
    }

    public final void percentHeal(double percentage) {
        if (percentage < 0 || percentage > 1) {
            throw new IllegalArgumentException("Percentage must be between 0 and 1");
        }
        int healAmount = (int) (maxHealth * percentage);
        heal(healAmount);
    }
    
}
