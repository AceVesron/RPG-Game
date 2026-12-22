package combat;

import entities.interfaces.Combatant;

public class CombatManager {

    private final Combatant player;
    private final Combatant enemy;

    public CombatManager(Combatant player, Combatant enemy) {
        if (player == null || enemy == null) {
            throw new IllegalArgumentException("Player and enemy cannot be null");
        }
        this.player = player;
        this.enemy = enemy;
    }

    public void startCombat() {

        int turnCounter = 1;

        System.out.println(
            "Combat started between " + 
            player.getName() + " and " + enemy.getName()
        );
        
        while (player.isAlive() && enemy.isAlive()) {
            
            System.out.println("\nTurn " + turnCounter);
            displayCombatStatus();

            DamageResult playerDamageResult = player.attack(enemy);

            System.out.println(
                player.getName() + " attacks " + enemy.getName()
            );

            if (!enemy.isAlive()) {
                System.out.println("\n" + enemy.getName() + " has been defeated!\n");
                break;
            }

            DamageResult enemyDamageResult = enemy.attack(player);

            System.out.println(
                enemy.getName() + " attacks " + player.getName()
            );

            if (!player.isAlive()) {
                System.out.println("\n" + player.getName() + " has been defeated!\n");
                break;
            }

            turnCounter++;
        }

        displayCombatStatus();
        System.out.println("\n -- Combat ended -- \n");

        if (!player.isAlive()) {
            System.out.println(player.getName() + " has been defeated!");
        }
        if (!enemy.isAlive()) {
            System.out.println(enemy.getName() + " has been defeated!");
        }
    }

    public void displayCombatStatus() {
        System.out.println(
            player.getName() + " Health: " + 
            player.getCurrentHealth() + "/" + player.getMaxHealth()
        );

        System.out.println(
            enemy.getName() + " Health: " + 
            enemy.getCurrentHealth() + "/" + enemy.getMaxHealth()
        );
    }
    
}
