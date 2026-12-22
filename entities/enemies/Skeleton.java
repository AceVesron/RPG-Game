package entities.enemies;

import java.util.Set;

import utils.Health;
import world.EnemyCategory;
import world.Faction;

public class Skeleton extends Enemy {

    public Skeleton(
        String name, 
        int level, 
        Health health, 
        int attack, 
        int defense, 
        int goldReward, 
        int experienceReward,
        Set<EnemyCategory> category,
        Faction faction
    ) {
        super(
            name, 
            level, 
            health, 
            attack, 
            defense, 
            goldReward, 
            experienceReward, 
            category, 
            faction
        );
    }
    
    
}
