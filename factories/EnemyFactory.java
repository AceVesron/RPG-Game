package factories;

import java.util.Set;

import entities.*;
import entities.enemies.Enemy;
import entities.enemies.Goblin;
import entities.enemies.Orc;
import entities.enemies.Troll;
import utils.Health;
import entities.enemies.Wolf;
import world.EnemyCategory;
import world.Faction;

public class EnemyFactory {

    public Enemy createDefaultEnemy(String type, int level) {
        if (type == null || type.isBlank()) {
            throw new IllegalArgumentException("Enemy type cannot be null or blank");
        }
        if (level <= 0) {
            throw new IllegalArgumentException("Level must be positive");
        }

        int goblinHealth = 10 + (level - 1) * 2;
        int orcHealth = 20 + (level - 1) * 5;
        int trollHealth = 30 + (level - 1) * 10;
        int wolfHealth = 15 + (level - 1) * 3;

        int goblinAttack = 2 + (level - 1);
        int orcAttack = 3 + (level - 1) * 2;
        int trollAttack = 5 + (level - 1) * 3;
        int wolfAttack = 3 + (level - 1) * 2;

        int goblinDefense = 1 + (level - 1);
        int orcDefense = 2 + (level - 1) * 2;
        int trollDefense = 4 + (level - 1) * 3;
        int wolfDefense = 2 + (level - 1) * 2;

        int goblinGold = 5 + (level - 1) * 2;
        int orcGold = 10 + (level - 1) * 5;
        int trollGold = 20 + (level - 1) * 10;
        int wolfGold = 8 + (level - 1) * 3;

        int goblinExperience = 5 + (level - 1) * 2;
        int orcExperience = 10 + (level - 1) * 5;
        int trollExperience = 20 + (level - 1) * 10;
        int wolfExperience = 8 + (level - 1) * 3;

        switch (type.trim().toLowerCase()) {
            case "goblin":
                return new Goblin("Default Goblin", level, new Health(goblinHealth), goblinAttack, goblinDefense, goblinGold, goblinExperience, Set.of(EnemyCategory.GOBLINOID), new Faction("Goblin", "Goblin"));
            case "orc":
                return new Orc("Default Orc", level, new Health(orcHealth), orcAttack, orcDefense, orcGold, orcExperience, null, null);
            case "troll":
                return new Troll("Default Troll", level, new Health(trollHealth), trollAttack, trollDefense, trollGold, trollExperience, null, null);
            case "wolf":
                return new Wolf("Default Wolf", level, new Health(wolfHealth), wolfAttack, wolfDefense, wolfGold, wolfExperience, Set.of(EnemyCategory.BEAST), new Faction("Wolf", "Wolf"));
            default:
                throw new IllegalArgumentException("Unknown enemy type: " + type);
        }
    }
    
}
