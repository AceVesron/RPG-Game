package entities;

import utils.Health;

public class Orc extends Enemy {

    public Orc(String name, int level, Health health, int attack, int defense, int goldReward, int experienceReward) {
        super(name, level, health, attack, defense, goldReward, experienceReward);
    }
    
}
