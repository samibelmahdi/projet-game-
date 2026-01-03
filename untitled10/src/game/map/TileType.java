package game.map;

public enum TileType {

    GRASS(true),
    WATER(false),
    BUILDING(false),
    RESOURCE(true);

    private final boolean walkable;

    TileType(boolean walkable) {
        this.walkable = walkable;
    }

    public boolean isWalkable() {
        return walkable;
    }
}
