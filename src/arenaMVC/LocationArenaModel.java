package arenaMVC;

import mvc.Model;
import domain.location.Location;
import domain.location.exits.Exit;
import domain.items.Item;
import domain.character.combatants.monsters.Monsters;
import domain.character.npcs.Creatures;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class LocationArenaModel implements Model {

    // --- Taille de l'arène ---
    public static final int WIDTH  = 800;
    public static final int HEIGHT = 600;
    public static final int MARGIN = 40;

    // --- Noyau fonctionnel intact ---
    private final Location location;

    // --- Positions x/y de chaque élément ---
    private final Map<Object, double[]> positions = new HashMap<>();

    // --- Position du héros (centre au départ) ---
    private double heroX = WIDTH  / 2.0;
    private double heroY = HEIGHT / 2.0;

    public LocationArenaModel(Location location) {
        this.location = location;
    }

    @Override
    public void run() {
        positions.clear();
        Random rand = new Random();

        // Items aléatoirement dans l'arène
        for (Item item : location.getObjects()) {
            double x = MARGIN + rand.nextDouble() * (WIDTH  - 2 * MARGIN);
            double y = MARGIN + rand.nextDouble() * (HEIGHT - 2 * MARGIN);
            positions.put(item, new double[]{x, y});
        }

        // Monstres aléatoirement
        for (Monsters monster : location.getMonsters()) {
            double x = MARGIN + rand.nextDouble() * (WIDTH  - 2 * MARGIN);
            double y = MARGIN + rand.nextDouble() * (HEIGHT - 2 * MARGIN);
            positions.put(monster, new double[]{x, y});
        }

        // NPCs aléatoirement
        for (Creatures npc : location.getNPCs()) {
            double x = MARGIN + rand.nextDouble() * (WIDTH  - 2 * MARGIN);
            double y = MARGIN + rand.nextDouble() * (HEIGHT - 2 * MARGIN);
            positions.put(npc, new double[]{x, y});
        }

        // Exits sur les bords selon la direction
        for (Exit exit : location.getExits().values()) {
            double x, y;
            switch (exit.getExit()) {
                case NORTH -> { x = WIDTH / 2.0; y = 0; }
                case SOUTH -> { x = WIDTH / 2.0; y = HEIGHT; }
                case WEST  -> { x = 0;            y = HEIGHT / 2.0; }
                case EAST  -> { x = WIDTH;         y = HEIGHT / 2.0; }
                default    -> { x = WIDTH / 2.0; y = HEIGHT / 2.0; }
            }
            positions.put(exit, new double[]{x, y});
        }
    }

    // --- Getters ---
    public double[] getPosition(Object element)           { return positions.get(element); }
    public Map<Object, double[]> getAllPositions()         { return positions; }
    public double getHeroX()                              { return heroX; }
    public double getHeroY()                              { return heroY; }
    public void setHeroX(double x)                        { this.heroX = x; }
    public void setHeroY(double y)                        { this.heroY = y; }

    // --- Délègue à Location ---
    public String getName()                               { return location.getName(); }
    public String getDesc()                               { return location.getDesc(); }
    public <Item> getObjects()              { return location.getObjects(); }
    public List<Monsters> getMonsters()         { return location.getMonsters(); }
    public List<Creatures> getNPCs()            { return location.getNPCs(); }
    public Map<String, Exit> getExits()         { return location.getExits(); }
    public Location getLocation()                         { return location; }
}