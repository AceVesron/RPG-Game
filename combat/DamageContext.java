package combat;

import entities.Entity;

public class DamageContext {
    
    Entity source;
    int baseDamage;
    DamageType damageType;
    boolean critical;

    public DamageContext() {

    }
}
