package locationMVC.model;

import domain.location.Location;
import mvc.Model;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import domain.items.Item;
import domain.location.exits.Exit;
import domain.character.combatants.monsters.Monsters;
import domain.character.npcs.Creatures;

public class LocationModel implements Model {

    // --- Noyau fonctionnel intact ---
    private final Location location;

    // --- Grille 9x9 ---
    public static final int GRID_SIZE = 9;
    private final Object[][] grid = new Object[GRID_SIZE][GRID_SIZE];

    // --- Position du joueur dans la grille ---
    private int playerRow = GRID_SIZE / 2;
    private int playerCol = GRID_SIZE / 2;

    public LocationModel(Location location) {
        this.location = location;
    }

    // --- mvc.Model ---

    @Override
    public void run() {
        // Réinitialise la grille
        for (int r = 0; r < GRID_SIZE; r++)
            for (int c = 0; c < GRID_SIZE; c++)
                grid[r][c] = null;

        // Place les portes sur les bords selon la direction
        for (Exit exit : location.getExits().values()) {
            switch (exit.getExit()) {
                case NORTH -> grid[0][GRID_SIZE / 2]              = exit;
                case SOUTH -> grid[GRID_SIZE - 1][GRID_SIZE / 2]  = exit;
                case WEST  -> grid[GRID_SIZE / 2][0]              = exit;
                case EAST  -> grid[GRID_SIZE / 2][GRID_SIZE - 1]  = exit;
                default    -> {}
            }
        }

        // Collecte les éléments à placer aléatoirement
        List<Object> elements = new ArrayList<>();
        elements.addAll(location.getObjects());
        elements.addAll(location.getMonsters());
        elements.addAll(location.getNPCs());
        Collections.shuffle(elements);

        // Cases intérieures disponibles (hors bords)
        List<int[]> availableCells = new ArrayList<>();
        for (int r = 1; r < GRID_SIZE - 1; r++)
            for (int c = 1; c < GRID_SIZE - 1; c++)
                availableCells.add(new int[]{r, c});
        Collections.shuffle(availableCells);

        // Place les éléments dans les cases intérieures
        int i = 0;
        for (Object element : elements) {
            if (i >= availableCells.size()) break;
            int[] cell = availableCells.get(i);
            grid[cell[0]][cell[1]] = element;
            i++;
        }
    }

    // --- Getter grille ---
    public Object getCellContent(int row, int col) {
        return grid[row][col];
    }

    //-------------------------------------command take item ------------------------------------------------------------

    // ---------- take items  command with the player is on the same grid positon as the item then he can take the item
    public Item getItemUnderPlayer() {
        Object content = grid[playerRow][playerCol];

        if (content instanceof Item item) {
            return item;
        } else {
            return null;
        }
    }

    public boolean removeItemUnderPlayer() {
        Object content = grid[playerRow][playerCol];

        if (content instanceof Item item) {
            location.getObjects().remove(item);
            grid[playerRow][playerCol] = null;
            return true;
        } else {
            return false;
        }
    }

//-----------------------------------command move hero inside the grid inside the location----------------------------------------------------------


    public boolean movePlayer(int dRow, int dCol) {
        // oblige le hero de bouger dans une zone carre de perimetre 1 block autour de lui 
        if (dRow < -1 || dRow > 1 || dCol < -1 || dCol > 1) {
            return false;
        }

        // test pour verifier que le hero a bien bouger
        if (dRow == 0 && dCol == 0) {
            return false;
        }

        int newRow = playerRow + dRow;
        int newCol = playerCol + dCol;

        // test pour verifier qu on est bien dans la grid on depasse pas
        if (newRow < 0 || newRow >= GRID_SIZE || newCol < 0 || newCol >= GRID_SIZE) {
            return false;
        }

        playerRow = newRow;
        playerCol = newCol;
        return true;
    }

    //bouger un carreau vers le nord 
    public boolean moveNorth() {
        return movePlayer(-1, 0);
    }

    //bouger un carreau vers le sud
    public boolean moveSouth() {
        return movePlayer(1, 0);
    }

    //bouger un carreau vers le ouest 
    public boolean moveWest() {
        return movePlayer(0, -1);
    }

    //bouger un carreau vers le est
    public boolean moveEast() {
        return movePlayer(0, 1);
    }

    //bouger en haut et a gauche de l hero verticalement
    public boolean moveNorthWest() {
    return movePlayer(-1, -1);
    }

    //bouger en haut et a droite de l hero verticalement
    public boolean moveNorthEast() {
        return movePlayer(-1, 1);
    }

    //bouger en bas et a gauche de l hero verticalement
    public boolean moveSouthWest() {
        return movePlayer(1, -1);
    }

    //bouger en bas et a droite de l hero verticalement
    public boolean moveSouthEast() {
        return movePlayer(1, 1);
    }

    //fonction pour afficher les exits autour du hero
    public Exit getNearbyExit() {
        //matrice pour verifier que le exit est dans un carree de perimetre 1 block autour du hero
        for (int r = playerRow - 1; r <= playerRow + 1; r++) {
            for (int c = playerCol - 1; c <= playerCol + 1; c++) {

                // stay inside grid
                if (r < 0 || r >= GRID_SIZE || c < 0 || c >= GRID_SIZE) {
                    continue;
                }

                Object content = grid[r][c];
                if (content instanceof Exit exit) {
                    return exit;
                }
            }
        }

        return null;
    }

    // --- Délègue à Location ---
    public String getName()              { return location.getName(); }
    public String getDesc()              { return location.getDesc(); }
    public Map<String, Exit> getExits()  { return location.getExits(); }
    public Exit getExit(String dir)      { return location.getExit(dir); }
    public List<Item> getObjects()       { return location.getObjects(); }
    public List<Monsters> getMonsters()  { return location.getMonsters(); }
    public List<Creatures> getNPCs()     { return location.getNPCs(); }
    public Location getLocation()        { return location; }
    public int getPlayerRow()            {return playerRow;}
    public int getPlayerCol()            {return playerCol;}
}