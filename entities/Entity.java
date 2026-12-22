package entities;

public abstract class Entity {
    private String name;
    private int level;

    public Entity(String name, int level) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        if (level < 1) {
            throw new IllegalArgumentException("Level must be at least 1");
        }
        this.name = name;
        this.level = level;
    }

    protected final void levelUp() {
        level++;
    }

    public String getName() { return name; }
    public int getLevel() { return level; }
}
