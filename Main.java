import combat.CombatManager;
import decorators.ArmoredDecorator;
import entities.CombatantEntity;
import entities.Player;
import entities.enemies.Enemy;
import factories.EnemyFactory;
import utils.Health;
import entities.enemies.EnemyType;


public class Main {

    private final EnemyFactory enemyFactory;
    private final Player player;
    private EnemyType enemy;

    private CombatManager combatManager;

    public Main() {

        // create factory
        enemyFactory = new EnemyFactory();

        // create player
        player = new Player(
            "Hero", 
            1, 
            new Health(20), 
            4, 
            1
        );

        // create enemy
        EnemyType newEnemy = 
            enemyFactory.createDefaultEnemy("goblin", 1);
        
        // apply armor decorator to the enemy
        newEnemy = new ArmoredDecorator(newEnemy);

        // store enemy in the instance variable
        enemy = newEnemy;

        // create combat manager
        combatManager = new CombatManager(player, enemy);
    }

    public void run() {
        combatManager.startCombat();

        enemy = enemyFactory.createDefaultEnemy("wolf", 1);

        combatManager = new CombatManager(player, enemy);
        combatManager.startCombat();
    }

    public static void main(String[] args) {
        Main main = new Main();

        main.run();
    }

}
