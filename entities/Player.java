package entities;

import equipment.Equipment;
import equipment.Inventory;
import equipment.Weapon;

public class Player extends CombatantEntity {

    private int experience;
    private int expToNextLevel;
    private int gold;
    private Weapon currentWeapon;
    private Equipment currentEquipment;
    private Inventory inventory;

    private static final int BASE_EXPERIENCE_REQUIRED = 5;
    
    public Player(String name, int level, int health, int attack, int defense) {
        super(name, level, health, attack, defense);

        this.expToNextLevel = getNextLevelExperienceRequirement();

        inventory = new Inventory();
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

    public void gainExperience(int amount) {
        if (amount <= 0) return;

        experience += amount;

        while (experience >= expToNextLevel) {
            experience -= expToNextLevel;
            levelUp();

            expToNextLevel = getNextLevelExperienceRequirement();
        }
    }

    private int getNextLevelExperienceRequirement() {
        return BASE_EXPERIENCE_REQUIRED * getLevel() * getLevel();
    }

    public void equipWeapon(Weapon newWeapon) {
        currentWeapon = newWeapon;
    }

    public void equipEquipment(Equipment newEquipment) {
        currentEquipment = newEquipment;
    }

    public void addWeapon(Weapon newWeapon) {
        inventory.addWeapon(newWeapon);
    }

    public void addEquipment(Equipment newEquipment) {
        inventory.addEquipment(newEquipment);
    }

    public void earnGold(int amount) {
        if (amount <= 0) {
            return;
        }

        gold += amount;
    }

    public boolean spendGold(int amount) {
        if (amount <= 0 || gold < amount) {
            return false;
        }

        gold -= amount;
        return true;
    }
    
}
