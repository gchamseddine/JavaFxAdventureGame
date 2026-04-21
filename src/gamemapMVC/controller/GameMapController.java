package gamemapMVC.controller;

import mvc.Controller;
import gamemapMVC.model.GameMapModel;
import gamemapMVC.view.GameMapView;
import locationMVC.controller.LocationController;
import domain.location.Location;
import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.gameplay.commandgui.movecommandmvc.movecommandcontroller.MoveCommandController;
import adventureui.gameplay.commandgui.movecommandmvc.movecommandview.MoveCommandView;
import javafx.event.ActionEvent;

public class GameMapController extends Controller {

    private final HeroesModel hero;
    private MoveCommandController moveCommandController;

    public GameMapController(HeroesModel hero, GameMapModel model, GameMapView view) {
        super(model, view);
        this.hero = hero;
    }

    public void start() {
        ((GameMapModel) model).run();
        // Le controller passe le thème de la map à la vue
        ((GameMapView) view).applyTheme(((GameMapModel) model).getBackgroundColor());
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

        moveCommandController = new MoveCommandController(hero, locationController.getLocationModel(), new MoveCommandView());
        moveCommandController.reset();
        hookMoveRefresh(locationController, moveCommandController.getView());
        hookChangeLocationReload(moveCommandController.getView());

        subControllers.clear();
        subControllers.add(locationController);
        subControllers.add(moveCommandController);

        ((GameMapView) view).update(((GameMapModel) model).getNameOfMap(), location.getDesc());
        ((GameMapView) view).setLocationView(locationController.getLocationView());
    }

    private void hookMoveRefresh(LocationController locationController, MoveCommandView moveView) {
        if (moveView == null) return;

        var refresh = (javafx.event.EventHandler<ActionEvent>) e -> locationController.refresh();

        moveView.getNorthButton().addEventHandler(ActionEvent.ACTION, refresh);
        moveView.getSouthButton().addEventHandler(ActionEvent.ACTION, refresh);
        moveView.getWestButton().addEventHandler(ActionEvent.ACTION, refresh);
        moveView.getEastButton().addEventHandler(ActionEvent.ACTION, refresh);

        moveView.getNorthWestButton().addEventHandler(ActionEvent.ACTION, refresh);
        moveView.getNorthEastButton().addEventHandler(ActionEvent.ACTION, refresh);
        moveView.getSouthWestButton().addEventHandler(ActionEvent.ACTION, refresh);
        moveView.getSouthEastButton().addEventHandler(ActionEvent.ACTION, refresh);
    }

    private void hookChangeLocationReload(MoveCommandView moveView) {
        if (moveView == null) return;
        moveView.getChangeLocationButton().addEventHandler(ActionEvent.ACTION, e -> loadLocation(hero.getCurrentLocation()));
    }

    public LocationController getCurrentLocationController() {
        if (subControllers.isEmpty()) return null;
        return (LocationController) subControllers.get(0);
    }

    public MoveCommandView getMoveCommandView() {
        return moveCommandController == null ? null : moveCommandController.getView();
    }
}