package locationMVC.model;

import oldgame.domain.location.Location;
import mvc.Model;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import oldgame.domain.items.Item;
import oldgame.domain.location.exits.Exit;
import oldgame.domain.character.combatants.monsters.Monsters;
import oldgame.domain.character.npcs.Creatures;

import persistence.uiobjects.SaveGame;

public class LocationModel implements Model {

    // --- Noyau fonctionnel intact ---
    private final Location location;

    // --- Grille 9x9 ---
    public static final int GRID_SIZE = 9;
    private final Object[][] grid = new Object[GRID_SIZE][GRID_SIZE];

    // --- Position du joueur dans la grille ---
    private int playerRow = GRID_SIZE / 2;
    private int playerCol = GRID_SIZE / 2;
    private static final Map<String, Long> PLACEMENT_SEEDS = new HashMap<>();
    /** In-memory placement for save (same object identity as domain lists). */
    private static final Map<String, IdentityHashMap<Item, int[]>> ITEM_CELL_CACHE = new HashMap<>();
    private static final Map<String, IdentityHashMap<Monsters, int[]>> MONSTER_CELL_CACHE = new HashMap<>();
    /** Loaded from disk: next run() consumes layout for one room entry. */
    private static final Map<String, ExplicitGridLayout> NEXT_EXPLICIT_LAYOUT = new HashMap<>();

    public LocationModel(Location location) {
        this.location = location;
        String key = keyOf(location);
        int[] pos = LOADED_PLAYER_POSITIONS.get(key);
        if (pos != null && pos.length == 2) {
            setPlayerPosition(pos[0], pos[1]);
        }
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

        ExplicitGridLayout eg = NEXT_EXPLICIT_LAYOUT.get(keyOf(location));
        if (tryApplyExplicitLayout(eg)) {
            refreshLayoutCacheFromGrid();
            return;
        }
        NEXT_EXPLICIT_LAYOUT.remove(keyOf(location));

        // Recupere les elements a placer au hasard.
        List<Object> elements = new ArrayList<>();
        elements.addAll(location.getObjects());
        elements.addAll(location.getMonsters());
        // NPCs desactive: pas implemente + ca surcharge la carte
        long seed = getOrCreatePlacementSeed(location);
        Collections.shuffle(elements, new Random(seed));

        // Cases interieures disponibles (hors bords).
        List<int[]> availableCells = new ArrayList<>();
        for (int r = 1; r < GRID_SIZE - 1; r++)
            for (int c = 1; c < GRID_SIZE - 1; c++)
                availableCells.add(new int[]{r, c});
        Collections.shuffle(availableCells, new Random(seed ^ 0x9E3779B97F4A7C15L));

        // Place les elements dans les cases interieures.
        int i = 0;
        for (Object element : elements) {
            if (i >= availableCells.size()) break;
            int[] cell = availableCells.get(i);
            grid[cell[0]][cell[1]] = element;
            i++;
        }
        refreshLayoutCacheFromGrid();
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
            refreshLayoutCacheFromGrid();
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

    public void setPlayerPosition(int row, int col) {
        if (row < 0 || row >= GRID_SIZE || col < 0 || col >= GRID_SIZE) {
            return;
        }
        playerRow = row;
        playerCol = col;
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

        refreshLayoutCacheFromGrid();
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

    private static String keyOf(Location location) {
        if (location == null || location.getName() == null) return "";
        return location.getName().trim().toLowerCase();
    }

    private static long getOrCreatePlacementSeed(Location location) {
        String key = keyOf(location);
        if (key.isEmpty()) return 0L;
        return PLACEMENT_SEEDS.computeIfAbsent(key, k -> ThreadLocalRandom.current().nextLong());
    }

    public static Map<String, Long> snapshotPlacementSeeds(List<Location> locations) {
        Map<String, Long> out = new HashMap<>();
        if (locations == null) return out;

        for (Location loc : locations) {
            String key = keyOf(loc);
            if (key.isEmpty()) continue;
            out.put(key, getOrCreatePlacementSeed(loc));
        }
        return out;
    }

    public static void restorePlacementSeeds(Map<String, Long> seeds) {
        PLACEMENT_SEEDS.clear();
        if (seeds == null || seeds.isEmpty()) return;
        PLACEMENT_SEEDS.putAll(seeds);
    }

    public static int[] cachedCellForItem(Location loc, Item item) {
        if (loc == null || item == null) return null;
        IdentityHashMap<Item, int[]> map = ITEM_CELL_CACHE.get(keyOf(loc));
        if (map == null) return null;
        return map.get(item);
    }

    public static int[] cachedCellForMonster(Location loc, Monsters m) {
        if (loc == null || m == null) return null;
        IdentityHashMap<Monsters, int[]> map = MONSTER_CELL_CACHE.get(keyOf(loc));
        if (map == null) return null;
        return map.get(m);
    }

    public static void armExplicitLayoutsFromSave(List<SaveGame.LocationState> locations) {
        NEXT_EXPLICIT_LAYOUT.clear();
        if (locations == null) return;

        for (SaveGame.LocationState ls : locations) {
            if (ls == null || ls.name == null || ls.name.isBlank()) continue;
            ExplicitGridLayout layout = ExplicitGridLayout.from(ls);
            if (layout != null) {
                NEXT_EXPLICIT_LAYOUT.put(ls.name.trim().toLowerCase(), layout);
            }
        }
    }

    public static void clearPlacementSeeds() {
        PLACEMENT_SEEDS.clear();
        LOADED_PLAYER_POSITIONS.clear();
        ITEM_CELL_CACHE.clear();
        MONSTER_CELL_CACHE.clear();
        NEXT_EXPLICIT_LAYOUT.clear();
    }

    public static void restoreLoadedPlayerPosition(String roomName, int row, int col) {
        String key = roomName == null ? "" : roomName.trim().toLowerCase();
        if (key.isEmpty()) return;
        if (row < 0 || row >= GRID_SIZE || col < 0 || col >= GRID_SIZE) return;
        PLACEMENT_SEEDS.computeIfAbsent(key, k -> ThreadLocalRandom.current().nextLong());
        LOADED_PLAYER_POSITIONS.put(key, new int[]{row, col});
    }

    private void refreshLayoutCacheFromGrid() {
        String key = keyOf(location);
        IdentityHashMap<Item, int[]> items = new IdentityHashMap<>();
        IdentityHashMap<Monsters, int[]> monsters = new IdentityHashMap<>();

        for (int r = 0; r < GRID_SIZE; r++) {
            for (int c = 0; c < GRID_SIZE; c++) {
                Object o = grid[r][c];
                if (o instanceof Item it) {
                    items.put(it, new int[]{r, c});
                } else if (o instanceof Monsters m) {
                    monsters.put(m, new int[]{r, c});
                }
            }
        }
        ITEM_CELL_CACHE.put(key, items);
        MONSTER_CELL_CACHE.put(key, monsters);
    }

    private boolean tryApplyExplicitLayout(ExplicitGridLayout eg) {
        if (eg == null) {
            return false;
        }

        List<Item> items = location.getObjects();
        List<Monsters> mons = location.getMonsters();
        if (eg.itemCoords.size() != items.size() || eg.monsterCoords.size() != mons.size()) {
            return false;
        }

        HashSet<Long> occupied = new HashSet<>();

        for (int i = 0; i < items.size(); i++) {
            int row = eg.itemCoords.get(i)[0];
            int col = eg.itemCoords.get(i)[1];
            if (!ExplicitGridLayout.isInteriorCell(row, col)) return false;
            if (!occupied.add(ExplicitGridLayout.packRc(row, col))) return false;
            if (grid[row][col] instanceof Exit) return false;
        }

        for (int i = 0; i < mons.size(); i++) {
            int row = eg.monsterCoords.get(i)[0];
            int col = eg.monsterCoords.get(i)[1];
            if (!ExplicitGridLayout.isInteriorCell(row, col)) return false;
            if (!occupied.add(ExplicitGridLayout.packRc(row, col))) return false;
            if (grid[row][col] instanceof Exit) return false;
        }

        for (int i = 0; i < items.size(); i++) {
            int row = eg.itemCoords.get(i)[0];
            int col = eg.itemCoords.get(i)[1];
            grid[row][col] = items.get(i);
        }

        for (int i = 0; i < mons.size(); i++) {
            int row = eg.monsterCoords.get(i)[0];
            int col = eg.monsterCoords.get(i)[1];
            grid[row][col] = mons.get(i);
        }

        return true;
    }

    private static final Map<String, int[]> LOADED_PLAYER_POSITIONS = new HashMap<>();

    private static final class ExplicitGridLayout {
        final List<int[]> itemCoords = new ArrayList<>();
        final List<int[]> monsterCoords = new ArrayList<>();

        static long packRc(int row, int col) {
            return (((long) row) << 32) | (col & 0xffffffffL);
        }

        static boolean isInteriorCell(int row, int col) {
            return row >= 1 && row < GRID_SIZE - 1 && col >= 1 && col < GRID_SIZE - 1;
        }

        static ExplicitGridLayout from(SaveGame.LocationState ls) {
            int ni = ls.itemTypes != null && !ls.itemTypes.isEmpty()
                    ? ls.itemTypes.size()
                    : (ls.itemNames == null ? 0 : ls.itemNames.size());
            int nm = ls.monsters == null ? 0 : ls.monsters.size();

            if (ni > 0 && (ls.itemGridRows == null || ls.itemGridCols == null
                    || ls.itemGridRows.size() != ni || ls.itemGridCols.size() != ni)) {
                return null;
            }
            if (nm > 0 && (ls.monsterGridRows == null || ls.monsterGridCols == null
                    || ls.monsterGridRows.size() != nm || ls.monsterGridCols.size() != nm)) {
                return null;
            }

            ExplicitGridLayout g = new ExplicitGridLayout();

            for (int i = 0; i < ni; i++) {
                int r = ls.itemGridRows.get(i);
                int c = ls.itemGridCols.get(i);
                if (r < 0 || c < 0 || !isInteriorCell(r, c)) {
                    return null;
                }
                g.itemCoords.add(new int[]{r, c});
            }

            for (int i = 0; i < nm; i++) {
                int r = ls.monsterGridRows.get(i);
                int c = ls.monsterGridCols.get(i);
                if (r < 0 || c < 0 || !isInteriorCell(r, c)) {
                    return null;
                }
                g.monsterCoords.add(new int[]{r, c});
            }

            HashSet<Long> uniq = new HashSet<>();
            for (int[] rc : g.itemCoords) {
                if (!uniq.add(packRc(rc[0], rc[1]))) return null;
            }
            for (int[] rc : g.monsterCoords) {
                if (!uniq.add(packRc(rc[0], rc[1]))) return null;
            }

            return g;
        }
    }
}
