package mapselectorMVC.model;

import mvc.Model;
import gamemapMVC.model.GameMapModel;
import gamemapMVC.model.JungleMapModel;
import gamemapMVC.model.DungeonMapModel;

import java.util.ArrayList;
import java.util.List;

public class MapSelectorModel implements Model {

    private final List<GameMapModel> availableMaps = new ArrayList<>();
    private GameMapModel selectedMap;

    public MapSelectorModel() {}

    @Override
    public void run() {
        availableMaps.clear();
        availableMaps.add(new JungleMapModel());
        availableMaps.add(new DungeonMapModel());
    }

    public void selectMap(GameMapModel map) {
        this.selectedMap = map;
    }

    public List<GameMapModel> getAvailableMaps() { return availableMaps; }
    public GameMapModel getSelectedMap()          { return selectedMap; }
}
