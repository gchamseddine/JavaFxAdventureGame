package adventuretextui.world;

import oldgame.domain.location.Location;

import java.util.List;

public class World {

    private final List<Location> allLocations;
    private final Location startingLocation;

    public World(List<Location> allLocations, Location startingLocation) {
        // Stocke les donnees du monde.
        this.allLocations = allLocations;
        this.startingLocation = startingLocation;
    }

    public List<Location> getAllLocations() {
        // Toutes les locations de la map.
        return allLocations;
    }

    public Location getStartingLocation() {
        // Location de depart.
        return startingLocation;
    }
}

