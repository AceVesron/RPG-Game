package entities;

import utils.Health;

public abstract class Enemy extends CombatantEntity {
    
    private int goldReward;
    private int experienceReward;

    public Enemy(
        String name, 
        int level, 
        Health health, 
        int attack, 
        int defense,
        int goldReward,
        int experienceReward
    ) {
        super(name, level, health, attack, defense);

        if (goldReward < 0) {
            throw new IllegalArgumentException("Gold reward cannot be negative");
        }
        if (experienceReward < 0) {
            throw new IllegalArgumentException("Experience reward cannot be negative");
        }
        this.goldReward = goldReward;
        this.experienceReward = experienceReward;
    }

    public int getGoldReward() {
        return goldReward;
    }

    public int getExperienceReward() {
        return experienceReward;
    }
}
