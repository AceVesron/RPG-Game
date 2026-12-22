package entities.enemies;

import java.util.Set;

import entities.CombatantEntity;
import utils.Health;
import world.EnemyCategory;
import world.Faction;

public abstract class Enemy extends CombatantEntity implements EnemyType {
    
    private final int goldReward;
    private final int experienceReward;
    private final Set<EnemyCategory> categories;
    private final Faction faction;

    public Enemy(
        String name, 
        int level, 
        Health health, 
        int attack, 
        int defense,
        int goldReward,
        int experienceReward,
        Set<EnemyCategory> categories,
        Faction faction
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
        this.categories = categories;
        this.faction = faction;
    }

    public int getGoldReward() {
        return goldReward;
    }

    public int getExperienceReward() {
        return experienceReward;
    }

    public Set<EnemyCategory> getCategories() {
        return categories;
    }

    public Faction getFaction() {
        return faction;
    }
}
