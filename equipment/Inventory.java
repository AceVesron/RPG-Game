package equipment;

import java.util.ArrayList;

public class Inventory {
    private ArrayList<Weapon> weapons;
    private ArrayList<Equipment> equipment;

    public Inventory() {
        weapons = new ArrayList<>();
        equipment = new ArrayList<>();
    }

    public void addWeapon(Weapon newWeapon) {
        weapons.add(newWeapon);
    }

    public void removeWeapon(Weapon newWeapon) {
        weapons.remove(newWeapon);
    }

    public ArrayList<Weapon> getWeapons() {
        return weapons;
    }
    

    public void addEquipment(Equipment newEquipment) {
        equipment.add(newEquipment);
    }

    public void removeEquipment(Equipment newEquipment) {
        equipment.remove(newEquipment);
    }

    public ArrayList<Equipment> getEquipment() {
        return equipment;
    }
}
