package encounters;

import factories.EnemyFactory;

public class EncounterGenerator {

    private EnemyFactory enemyFactory;

    public EncounterGenerator() {
        enemyFactory = new EnemyFactory(0);
    }
    
}
