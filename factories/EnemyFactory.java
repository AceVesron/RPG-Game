package factories;

import entities.*;
import utils.Health;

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

        int goblinAttack = 2 + (level - 1);
        int orcAttack = 3 + (level - 1) * 2;
        int trollAttack = 5 + (level - 1) * 3;

        int goblinDefense = 1 + (level - 1);
        int orcDefense = 2 + (level - 1) * 2;
        int trollDefense = 4 + (level - 1) * 3;

        int goblinGold = 5 + (level - 1) * 2;
        int orcGold = 10 + (level - 1) * 5;
        int trollGold = 20 + (level - 1) * 10;

        int goblinExperience = 5 + (level - 1) * 2;
        int orcExperience = 10 + (level - 1) * 5;
        int trollExperience = 20 + (level - 1) * 10;

        switch (type.trim().toLowerCase()) {
            case "goblin":
                return new Goblin("Default Goblin", level, new Health(goblinHealth), goblinAttack, goblinDefense, goblinGold, goblinExperience);
            case "orc":
                return new Orc("Default Orc", level, new Health(orcHealth), orcAttack, orcDefense, orcGold, orcExperience);
            case "troll":
                return new Troll("Default Troll", level, new Health(trollHealth), trollAttack, trollDefense, trollGold, trollExperience);
            default:
                throw new IllegalArgumentException("Unknown enemy type: " + type);
        }
    }
    
}
