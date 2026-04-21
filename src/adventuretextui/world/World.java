package adventuretextui.world;

import domain.location.Location;

import java.util.List;

public class World {

    private final List<Location> allLocations;
    private final Location startingLocation;

    public World(List<Location> allLocations, Location startingLocation) {
        // Store world data.
        this.allLocations = allLocations;
        this.startingLocation = startingLocation;
    }

    public List<Location> getAllLocations() {
        // All locations of the map.
        return allLocations;
    }

    public Location getStartingLocation() {
        // Start location.
        return startingLocation;
    }
}

