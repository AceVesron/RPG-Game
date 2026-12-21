package entities;

public abstract class Entity {
    private String name;
    private int level;

    public Entity(String name, int level) {
        this.name = name;
        this.level = level;
    }

    protected final void levelUp() {
        level++;
    }

    public String getName() { return name; }
    public int getLevel() { return level; }
}
