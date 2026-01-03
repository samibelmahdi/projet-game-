package game.map;

import game.units.Unit;
import java.util.List;

public class GameMap {
    private Tile[][] grid;

    public GameMap(int width, int height) {
        grid = new Tile[width][height];
        generateStaticMap();
    }

    private void generateStaticMap() {
        for (int i = 0; i < grid.length; i++)
            for (int j = 0; j < grid[0].length; j++)
                grid[i][j] = new Tile(TileType.GRASS);

        grid[1][1] = new Tile(TileType.WATER);
        grid[2][1] = new Tile(TileType.WATER);
        grid[3][3] = new Tile(TileType.WATER);
    }

    public boolean isInside(int x, int y) {
        return x >= 0 && y >= 0
                && x < grid.length
                && y < grid[0].length;
    }

    public boolean isWalkable(int x, int y) {
        return grid[x][y].getType().isWalkable();
    }

    public void printMap(List<Unit> units) {
        for (int y = 0; y < grid[0].length; y++) {
            for (int x = 0; x < grid.length; x++) {

                Unit unitHere = null;
                for (Unit u : units) {
                    if (u.getX() == x && u.getY() == y) {
                        unitHere = u;
                        break;
                    }
                }

                if (unitHere != null)
                    System.out.print(" U(" + unitHere.getHp() + ") ");
                else if (!grid[x][y].getType().isWalkable())
                    System.out.print("  ~   ");
                else
                    System.out.print("  .   ");
            }
            System.out.println();
        }
    }
}