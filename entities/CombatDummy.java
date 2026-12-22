package entities;

import entities.interfaces.Defender;

public class CombatDummy extends Entity implements Defender {

    private int health;
    private int defense;

    public CombatDummy(String name, int level, int health, int defense) {
        super(name, level);
    }

    @Override
    public void takeDamage(int amount) {
    }
    
}
