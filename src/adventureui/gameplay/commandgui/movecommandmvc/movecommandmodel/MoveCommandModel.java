package adventureui.gameplay.commandgui.movecommandmvc.movecommandmodel;

import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import oldgame.domain.location.exits.Exit;
import locationMVC.model.LocationModel;
import mvc.Model;

public class MoveCommandModel implements Model {

    private final HeroesModel hero;
    private LocationModel locationModel;

    public MoveCommandModel(HeroesModel hero, LocationModel locationModel) {
        this.hero = hero;
        this.locationModel = locationModel;
    }

    @Override
    public void run() {
        // Rien a faire ici pour l'instant.
    }

    // ---------------- deplacement dans la grille ----------------

    public boolean moveNorth() {
        return locationModel.moveNorth();
    }

    public boolean moveSouth() {
        return locationModel.moveSouth();
    }

    public boolean moveWest() {
        return locationModel.moveWest();
    }

    public boolean moveEast() {
        return locationModel.moveEast();
    }

    public boolean moveNorthWest() {
        return locationModel.moveNorthWest();
    }

    public boolean moveNorthEast() {
        return locationModel.moveNorthEast();
    }

    public boolean moveSouthWest() {
        return locationModel.moveSouthWest();
    }

    public boolean moveSouthEast() {
        return locationModel.moveSouthEast();
    }

    // ---------------- sortie proche ----------------

    public boolean isNearExit() {
        return locationModel.getNearbyExit() != null;
    }

    public Exit getNearbyExit() {
        return locationModel.getNearbyExit();
    }

    // ---------------- changement de location ----------------

    public boolean changeLocation() {
        Exit nearbyExit = locationModel.getNearbyExit();

        if (nearbyExit == null) {
            return false;
        }

        boolean changed = hero.moveTo(nearbyExit);

        if (!changed) {
            return false;
        }

        locationModel = new LocationModel(hero.getCurrentLocation());
        locationModel.run();

        return true;
    }

    // ---------------- getters ----------------

    public LocationModel getLocationModel() {
        return locationModel;
    }

    public HeroesModel getHero() {
        return hero;
    }
}