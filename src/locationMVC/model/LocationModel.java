package locationMVC.model;

import oldgame.domain.location.Location;
import mvc.Model;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import oldgame.domain.items.Item;
import oldgame.domain.location.exits.Exit;
import oldgame.domain.character.combatants.monsters.Monsters;
import oldgame.domain.character.npcs.Creatures;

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
        // Reinitialise la grille.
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

        // Recupere les elements a placer au hasard.
        List<Object> elements = new ArrayList<>();
        elements.addAll(location.getObjects());
        elements.addAll(location.getMonsters());
        // NPCs desactive: pas implemente + ca surcharge la carte
        Collections.shuffle(elements);

        // Cases interieures disponibles (hors bords).
        List<int[]> availableCells = new ArrayList<>();
        for (int r = 1; r < GRID_SIZE - 1; r++)
            for (int c = 1; c < GRID_SIZE - 1; c++)
                availableCells.add(new int[]{r, c});
        Collections.shuffle(availableCells);

        // Place les elements dans les cases interieures.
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

    // ---------------- take item ----------------

    // Si le joueur est sur la meme case qu'un objet, il peut le prendre.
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

    // ---------------- deplacement dans la grille ----------------


    public boolean movePlayer(int dRow, int dCol) {
        // On oblige le heros a bouger dans un carre de perimetre 1 autour de lui.
        if (dRow < -1 || dRow > 1 || dCol < -1 || dCol > 1) {
            return false;
        }

        // Test : on verifie que le heros a bien bouge.
        if (dRow == 0 && dCol == 0) {
            return false;
        }

        int newRow = playerRow + dRow;
        int newCol = playerCol + dCol;

        // Test : on verifie qu'on reste dans la grille.
        if (newRow < 0 || newRow >= GRID_SIZE || newCol < 0 || newCol >= GRID_SIZE) {
            return false;
        }

        playerRow = newRow;
        playerCol = newCol;
        return true;
    }

    // Bouger un carreau vers le nord.
    public boolean moveNorth() {
        return movePlayer(-1, 0);
    }

    // Bouger un carreau vers le sud.
    public boolean moveSouth() {
        return movePlayer(1, 0);
    }

    // Bouger un carreau vers l'ouest.
    public boolean moveWest() {
        return movePlayer(0, -1);
    }

    // Bouger un carreau vers l'est.
    public boolean moveEast() {
        return movePlayer(0, 1);
    }

    // Bouger en haut a gauche.
    public boolean moveNorthWest() {
    return movePlayer(-1, -1);
    }

    // Bouger en haut a droite.
    public boolean moveNorthEast() {
        return movePlayer(-1, 1);
    }

    // Bouger en bas a gauche.
    public boolean moveSouthWest() {
        return movePlayer(1, -1);
    }

    // Bouger en bas a droite.
    public boolean moveSouthEast() {
        return movePlayer(1, 1);
    }

    // Trouve une sortie autour du heros.
    public Exit getNearbyExit() {
        // On regarde dans un carre de perimetre 1 autour du heros.
        for (int r = playerRow - 1; r <= playerRow + 1; r++) {
            for (int c = playerCol - 1; c <= playerCol + 1; c++) {

                // On reste dans la grille.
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

    // Trouve un monstre autour du heros (pour declencher un combat quand on est proche).
    public Monsters getNearbyMonster() {
        // On regarde dans un carre de perimetre 1 autour du heros.
        for (int r = playerRow - 1; r <= playerRow + 1; r++) {
            for (int c = playerCol - 1; c <= playerCol + 1; c++) {

                // On reste dans la grille.
                if (r < 0 || r >= GRID_SIZE || c < 0 || c >= GRID_SIZE) {
                    continue;
                }

                Object content = grid[r][c];
                if (content instanceof Monsters m) {
                    return m;
                }
            }
        }

        return null;
    }

    public boolean removeMonsterFromGrid(Monsters monster) {
        if (monster == null) return false;

        boolean removed = false;

        // Retire du domaine (liste de la location)
        removed |= location.getMonsters().remove(monster);

        // Retire aussi de la grille (au cas ou il est pose sur une case)
        for (int r = 0; r < GRID_SIZE; r++) {
            for (int c = 0; c < GRID_SIZE; c++) {
                if (grid[r][c] == monster) {
                    grid[r][c] = null;
                    removed = true;
                }
            }
        }

        return removed;
    }

    // --- Delegue a Location ---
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