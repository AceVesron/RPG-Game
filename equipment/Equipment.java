package equipment;

public class Equipment {
    
    protected String name;
    protected EquipmentSlot slot;

    public Equipment(String name, EquipmentSlot slot) {
        this.name = name;
        this.slot = slot;
    }

    public String getName() {
        return name;
    }

    public EquipmentSlot getSlot() {
        return slot;
    }
}
