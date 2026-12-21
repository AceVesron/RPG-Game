package factories;

import entities.Enemy;

public class EnemyFactory {

    private Enemy[] enemies;
    private int enemySize;

    public EnemyFactory(int size) {
        enemies = new Enemy[size];
        enemySize = size;
    }
    
}
