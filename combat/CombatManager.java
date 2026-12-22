package combat;

import entities.Enemy;
import entities.Player;

public class CombatManager {

    private Player player;
    private Enemy enemy;

    int turnCounter = 1;

    public CombatManager() {

    }

    public void startCombat() {
        System.out.println("Combat started between " + player.getName() + " and " + enemy.getName());
        
        while (player.isAlive() && enemy.isAlive()) {
            
            System.out.println("\nTurn " + turnCounter);
            displayCombatStatus();

            player.attack(enemy);
            System.out.println(player.getName() + " attacks " + enemy.getName() + " for " + player.getEffectiveAttack() + " damage.");
            if (!enemy.isAlive()) {
                System.out.println(enemy.getName() + " has been defeated!");
                break;
            }
            enemy.attack(player);
            System.out.println(enemy.getName() + " attacks " + player.getName() + " for " + enemy.getEffectiveAttack() + " damage.");
            if (!player.isAlive()) {
                System.out.println(player.getName() + " has been defeated!");
                break;
            }

            turnCounter++;
        }
    }

    public void displayCombatStatus() {
        System.out.println(player.getName() + " Health: " + player.getCurrentHealth() + "/" + player.getMaxHealth());
        System.out.println(enemy.getName() + " Health: " + enemy.getCurrentHealth() + "/" + enemy.getMaxHealth());
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public void setEnemy(Enemy enemy) {
        this.enemy = enemy;
    }
    
}
