package mapselectorMVC.controller;

import mvc.Controller;
import mapselectorMVC.model.MapSelectorModel;
import mapselectorMVC.view.MapSelectorView;
import gamemapMVC.model.GameMapModel;

import javafx.scene.control.Button;
import java.util.List;
import java.util.function.Consumer;

public class MapSelectorController extends Controller {

    private Consumer<GameMapModel> onMapReady;

    public MapSelectorController(MapSelectorModel model, MapSelectorView view) {
        super(model, view);
    }

    public void setOnMapReady(Consumer<GameMapModel> callback) {
        this.onMapReady = callback;
    }

    public void start() {
        ((MapSelectorModel) model).run();

        List<GameMapModel> maps = ((MapSelectorModel) model).getAvailableMaps();

        for (GameMapModel map : maps) {
            ((MapSelectorView) view).addMapButton(
                    map.getNameOfMap(),
                    map.getEmptyCellColor(),
                    map.getBorderColor()
            );
        }

        List<Button> buttons = ((MapSelectorView) view).getMapButtons();
        for (int i = 0; i < buttons.size(); i++) {
            GameMapModel map = maps.get(i);
            buttons.get(i).setOnAction(e -> loadMap(map));
        }

        view.show();
    }

    private void loadMap(GameMapModel selectedMap) {
        ((MapSelectorModel) model).selectMap(selectedMap);
        view.hide();
        if (onMapReady != null) onMapReady.accept(selectedMap);
    }
}