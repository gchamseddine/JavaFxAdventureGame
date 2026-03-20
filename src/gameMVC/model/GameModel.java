package gameMVC.model;

import mvc.Model;
import gamemapMVC.model.GameMapModel;

public class GameModel implements Model {

    private GameMapModel selectedMap;

    public GameModel() {}

    @Override
    public void run() {
        // sera complété quand les coéquipiers auront ajouté le héros etc.
    }

    public void setSelectedMap(GameMapModel map) { this.selectedMap = map; }
    public GameMapModel getSelectedMap()         { return selectedMap; }
}
