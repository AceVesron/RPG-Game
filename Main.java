import combat.CombatLogger;
import combat.CombatManager;
import combat.ConsoleCombatLogger;
import decorators.ArmoredDecorator;
import entities.Player;
import factories.EnemyFactory;
import utils.Health;
import entities.enemies.EnemyType;


public class Main {

    private final EnemyFactory enemyFactory;
    private final Player player;
    private EnemyType enemy;

    private CombatManager combatManager;
    private final CombatLogger logger;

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

        // create combat logger
        logger = new ConsoleCombatLogger();
        // create combat manager
        combatManager = new CombatManager(player, enemy, logger);
    }

    public void run() {
        combatManager.startCombat();
        System.out.println("Player health after first combat: " + player.getCurrentHealth());
        player.heal(5);
        System.out.println("Player health after healing: " + player.getCurrentHealth());

        enemy = enemyFactory.createDefaultEnemy("wolf", 1);

        combatManager = new CombatManager(player, enemy, logger);
        combatManager.startCombat();
    }

    public static void main(String[] args) {
        Main main = new Main();

        main.run();
    }

}
