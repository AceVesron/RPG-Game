import combat.CombatManager;
import entities.Enemy;
import entities.Player;
import factories.EnemyFactory;
import utils.Health;

public class Main {

    EnemyFactory enemyFactory;
    Player player;

    CombatManager combatManager = new CombatManager();

    public Main() {
        enemyFactory = new EnemyFactory();
        Enemy newEnemy = enemyFactory.createDefaultEnemy("orc", 5);
        player = new Player("Hero", 1, new Health(20), 3, 2);

        System.out.println("Player: " + player.getName() + ", Level: " + player.getLevel() + ", Health: " + player.getCurrentHealth() + "/" + player.getMaxHealth() + ", Attack: " + player.getEffectiveAttack() + ", Defense: " + player.getEffectiveDefense());
        System.out.println("Enemy: " + newEnemy.getName() + ", Level: " + newEnemy.getLevel() + ", Health: " + newEnemy.getCurrentHealth() + "/" + newEnemy.getMaxHealth() + ", Attack: " + newEnemy.getEffectiveAttack() + ", Defense: " + newEnemy.getEffectiveDefense());

        combatManager.setPlayer(player);
        combatManager.setEnemy(newEnemy);

    }

    public static void main(String[] args) {
        Main main = new Main();

        main.combatManager.startCombat();
    }

}
