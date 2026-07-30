package gamemapMVC.controller;

import mvc.Controller;
import gamemapMVC.model.GameMapModel;
import gamemapMVC.view.GameMapView;
import locationMVC.controller.LocationController;
import oldgame.domain.location.Location;
import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.gameplay.commandgui.movecommandmvc.movecommandcontroller.MoveCommandController;
import adventureui.gameplay.commandgui.movecommandmvc.movecommandview.MoveCommandView;
import adventureui.gameplay.commandgui.takecommandmvc.takecommandcontroller.TakeCommandController;
import adventureui.gameplay.commandgui.takecommandmvc.takecommandview.TakeCommandView;
import adventureui.gameplay.commandgui.quitcommandmvc.quitcommandcontroller.QuitCommandController;
import adventureui.gameplay.commandgui.quitcommandmvc.quitcommandmodel.QuitCommandModel;
import adventureui.gameplay.commandgui.quitcommandmvc.quitcommandview.QuitCommandView;
import adventureui.gameplay.commandgui.bagcommandMVC.bagcommandController.BagCommandController;
import adventureui.gameplay.commandgui.bagcommandMVC.bagcommandModel.BagCommandModel;
import adventureui.gameplay.commandgui.bagcommandMVC.bagcommandView.BagCommandView;
import adventureui.items.bagMVC.bagModel.BagModel;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class GameMapController extends Controller {

    private final HeroesModel hero;
    private final Stage stage;
    private MoveCommandController moveCommandController;
    private LocationController locationController;
    private VBox commandsPane;

    public GameMapController(HeroesModel hero, Stage stage, GameMapModel model, GameMapView view) {
        super(model, view);
        this.hero = hero;
        this.stage = stage;
    }

    public void start() {
        ((GameMapModel) model).run();
        // Le controller passe le theme de la map a la vue.
        ((GameMapView) view).applyTheme(((GameMapModel) model).getBackgroundColor());
        loadLocation(((GameMapModel) model).getStartingLocation());
        view.show();
    }

    public void loadLocation(Location location) {
        locationController = new LocationController(location);

        // Passe le theme a la LocationView via le LocationController.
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

        rebuildCommandsPane();
    }

    private void rebuildCommandsPane() {
        // --- Models for commands ---
        BagModel bagModel = new BagModel(hero.getBag());

        // --- Views for commands ---
        MoveCommandView moveView = moveCommandController.getView();
        TakeCommandView takeView = new TakeCommandView();
        BagCommandView bagView = new BagCommandView();
        QuitCommandView quitView = new QuitCommandView();

        // --- Controllers for commands ---
        new TakeCommandController(hero, locationController.getLocationModel(), takeView);
        takeView.addEventHandler(ActionEvent.ACTION, e -> {
            bagModel.syncBagProps();
            locationController.refresh();
        });

        new BagCommandController(new BagCommandModel(), bagView, stage, bagModel, hero.getHero(), hero);

        new QuitCommandController(new QuitCommandModel(), quitView, stage);

        commandsPane = new VBox(
                12,
                new Label("COMMANDES"),
                moveView,
                bagView,
                takeView,
                quitView
        );
    }

    private void hookMoveRefresh(LocationController locationController, MoveCommandView moveView) {
        if (moveView == null) return;

        var refresh = (javafx.event.EventHandler<ActionEvent>) e ->
    javafx.application.Platform.runLater(locationController::refresh);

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

    public Node getCommandsPane() {
        return commandsPane;
    }
}