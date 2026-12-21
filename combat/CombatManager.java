package combat;

import entities.Enemy;
import entities.Player;

public class CombatManager {

    private Player player;
    private Enemy enemy;

    public CombatManager() {

    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public void setEnemy(Enemy enemy) {
        this.enemy = enemy;
    }
    
}
