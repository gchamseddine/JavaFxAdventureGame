package gameMVC.model;

import mvc.Model;
import gamemapMVC.model.GameMapModel;

public class GameModel implements Model {

    private GameMapModel selectedMap;

    public GameModel() {}

    @Override
    public void run() {
        // Sera complete quand on aura ajoute le heros, etc.
    }

    public void setSelectedMap(GameMapModel map) { this.selectedMap = map; }
    public GameMapModel getSelectedMap()         { return selectedMap; }
}
