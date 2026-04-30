package locationMVC.core;

import oldgame.domain.location.Location;
import oldgame.domain.location.exits.Exit;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GridEngine {

    public static final int GRID_SIZE = 9;
    private final Object[][] grid = new Object[GRID_SIZE][GRID_SIZE];

    private int playerRow = GRID_SIZE / 2;
    private int playerCol = GRID_SIZE / 2;

    public void generateGrid(Location location) {

        // reset
        for (int r = 0; r < GRID_SIZE; r++)
            for (int c = 0; c < GRID_SIZE; c++)
                grid[r][c] = null;

        // exits
        for (Exit exit : location.getExits().values()) {
            switch (exit.getExit()) {
                case NORTH -> grid[0][GRID_SIZE / 2] = exit;
                case SOUTH -> grid[GRID_SIZE - 1][GRID_SIZE / 2] = exit;
                case WEST  -> grid[GRID_SIZE / 2][0] = exit;
                case EAST  -> grid[GRID_SIZE / 2][GRID_SIZE - 1] = exit;
            }
        }

        // objets
        List<Object> elements = new ArrayList<>();
        elements.addAll(location.getObjects());
        elements.addAll(location.getMonsters());
        elements.addAll(location.getNPCs());

        Collections.shuffle(elements);

        List<int[]> cells = new ArrayList<>();
        for (int r = 1; r < GRID_SIZE - 1; r++)
            for (int c = 1; c < GRID_SIZE - 1; c++)
                cells.add(new int[]{r, c});

        Collections.shuffle(cells);

        for (int i = 0; i < elements.size() && i < cells.size(); i++) {
            int[] cell = cells.get(i);
            grid[cell[0]][cell[1]] = elements.get(i);
        }
    }

    public Object getCell(int r, int c) {
        return grid[r][c];
    }

    public int getPlayerRow() { return playerRow; }
    public int getPlayerCol() { return playerCol; }
}