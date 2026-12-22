package entities;

import utils.Health;

public class Troll extends Enemy {

    public Troll(String name, int level, Health health, int attack, int defense, int goldReward, int experienceReward) {
        super(name, level, health, attack, defense, goldReward, experienceReward);
    }
    
}
