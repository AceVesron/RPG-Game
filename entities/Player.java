package entities;

import equipment.Equipment;
import equipment.Inventory;
import equipment.Weapon;
import utils.Health;

public class Player extends CombatantEntity {

    private int experience;
    private int expToNextLevel;
    private int gold;
    private Weapon currentWeapon;
    private Equipment currentEquipment;
    private Inventory inventory;

    private static final int BASE_EXPERIENCE_REQUIRED = 5;
    
    public Player(
        String name, 
        int level, 
        Health health, 
        int attack, 
        int defense
    ) {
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
        if (amount <= 0) {
            throw new IllegalArgumentException("Experience amount must be a positive integer");
        }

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
        if (newWeapon == null) {
            throw new IllegalArgumentException("Weapon cannot be null");
        }
        currentWeapon = newWeapon;
    }

    public void equipEquipment(Equipment newEquipment) {
        if (newEquipment == null) {
            throw new IllegalArgumentException("Equipment cannot be null");
        }
        currentEquipment = newEquipment;
    }

    public void addWeapon(Weapon newWeapon) {
        if (newWeapon == null) {
            throw new IllegalArgumentException("Weapon cannot be null");
        }
        inventory.addWeapon(newWeapon);
    }

    public void addEquipment(Equipment newEquipment) {
        if (newEquipment == null) {
            throw new IllegalArgumentException("Equipment cannot be null");
        }
        inventory.addEquipment(newEquipment);
    }

    public void earnGold(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Gold amount must be a positive integer");
        }

        gold += amount;
    }

    public boolean spendGold(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Gold amount must be a positive integer");
        }
        if (gold < amount) {
            return false; // Not enough gold to spend
        }

        gold -= amount;
        return true;
    }
    
}
