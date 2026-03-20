package gamemapMVC.model;

import mvc.Model;
import domain.location.Location;

import java.util.ArrayList;
import java.util.List;

public abstract class GameMapModel implements Model {

    // --- Données communes à toutes les maps ---
    protected final List<Location> locations = new ArrayList<>();
    protected Location startingLocation;
    protected String nameOfMap;

    // --- mvc.Model ---
    @Override
    public abstract void run();

    // --- Thème visuel : chaque map définit ses couleurs ---
    public abstract String getBackgroundColor();
    public abstract String getBorderColor();
    public abstract String getEmptyCellColor();

    // --- Getters communs ---
    public Location getStartingLocation() { return startingLocation; }
    public List<Location> getAllLocations() { return locations; }
    public String getNameOfMap() { return nameOfMap; }
}