package world;

public class Faction {
    private final String name;
    private final String description;

    public Faction(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}
