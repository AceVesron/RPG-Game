package entities;

import equipment.Equipment;
import equipment.Inventory;
import equipment.Weapon;

public abstract class Enemy extends CombatantEntity {
    
    private int gold;
    private Weapon currentWeapon;
    private Equipment currentEquipment;
    private Inventory inventory;

    public Enemy(String name, int level, int health, int attack, int defense) {
        super(name, level, health, attack, defense);
    }

    public int getGold() {
        return gold;
    }

    public Weapon getCurrentWeapon() {
        return currentWeapon;
    }

    public Equipment getCurrentEquipment() {
        return currentEquipment;
    }

    public Inventory getInventory() {
        return inventory;
    }
}
