package gameMVC.controller;

import mvc.Controller;
import gameMVC.model.GameModel;
import gameMVC.view.GameView;
import gamemapMVC.model.GameMapModel;
import gamemapMVC.view.GameMapView;
import gamemapMVC.controller.GameMapController;
import mapselectorMVC.model.MapSelectorModel;
import mapselectorMVC.view.MapSelectorView;
import mapselectorMVC.controller.MapSelectorController;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;
import adventureui.combatantsmvc.heroesmvc.assassins.AssassinsModel;
import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import domain.character.combatants.heroes.Assassins;

public class GameController extends Controller {

    public GameController(GameModel model, GameView view) {
        super(model, view);
    }

    public void start() {
        showSelector();
        view.show();
    }

    // --- Affiche le sélecteur de map ---
    private void showSelector() {
        MapSelectorModel      selectorModel      = new MapSelectorModel();
        MapSelectorView       selectorView       = new MapSelectorView();
        MapSelectorController selectorController = new MapSelectorController(selectorModel, selectorView);

        selectorController.setOnMapReady(this::loadMap);
        subControllers.clear();
        subControllers.add(selectorController);
        selectorController.start();

        ((GameView) view).showFullScreen(selectorView);
    }

    // --- Charge la map choisie ---
    private void loadMap(GameMapModel selectedMap) {
        ((GameModel) model).setSelectedMap(selectedMap);

        GameMapView       gameMapView       = new GameMapView();
        HeroesModel hero = new AssassinsModel(new Assassins("Player", "Default hero", selectedMap.getStartingLocation()));
        GameMapController gameMapController = new GameMapController(hero, selectedMap, gameMapView);

        subControllers.add(gameMapController);
        gameMapController.start();

        // Attache le bouton retour
        ((GameView) view).getBackButton().setOnAction(e -> showSelector());

        ((GameView) view).showWithRightPanel(gameMapView);

        // Panneau de commandes à droite (déplacements) via adventureui
        if (gameMapController.getMoveCommandView() != null) {
            VBox right = new VBox(12);
            right.getChildren().addAll(
                    new Label("COMMANDES"),
                    gameMapController.getMoveCommandView()
            );
            ((GameView) view).setRightContent(right);
        }
    }
}