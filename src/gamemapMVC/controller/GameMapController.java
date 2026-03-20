package gamemapMVC.controller;

import mvc.Controller;
import gamemapMVC.model.GameMapModel;
import gamemapMVC.view.GameMapView;
import locationMVC.controller.LocationController;
import domain.location.Location;

public class GameMapController extends Controller {

    public GameMapController(GameMapModel model, GameMapView view) {
        super(model, view);
    }

    public void start() {
        ((GameMapModel) model).run();
        // Le controller passe le thème de la map à la vue
        ((GameMapView) view).applyTheme((GameMapModel) model);
        loadLocation(((GameMapModel) model).getStartingLocation());
        view.show();
    }

    public void loadLocation(Location location) {
        LocationController locationController = new LocationController(location);

        // Passe le thème à la LocationView via le LocationController
        locationController.applyTheme(
                ((GameMapModel) model).getBackgroundColor(),
                ((GameMapModel) model).getBorderColor(),
                ((GameMapModel) model).getEmptyCellColor()
        );

        locationController.start();

        subControllers.clear();
        subControllers.add(locationController);

        ((GameMapView) view).update((GameMapModel) model, location.getDesc());
        ((GameMapView) view).setLocationView(locationController.getLocationView());
    }

    public LocationController getCurrentLocationController() {
        if (subControllers.isEmpty()) return null;
        return (LocationController) subControllers.get(0);
    }
}