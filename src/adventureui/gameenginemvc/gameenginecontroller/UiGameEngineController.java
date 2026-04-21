package adventureui.gameenginemvc.gameenginecontroller;

import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import adventureui.gameenginemvc.gameenginemodel.UiGameEngineModel;
import adventureui.gameenginemvc.gameengineview.UiGameEngineView;
import adventureui.gameplay.GameplayWiring;
import adventureui.gameplay.GameplayWiring.HeroMonsterPanels;
import adventureui.gameplay.GameplayWiring.WiredAttack;
import adventureui.gameplay.commandgui.attackcommandmvc.attackcommandview.AttackCommandView;
import adventureui.gameplay.commandgui.movecommandmvc.movecommandcontroller.MoveCommandController;
import adventureui.gameplay.commandgui.movecommandmvc.movecommandview.MoveCommandView;
import adventureui.gameplay.commandgui.quitcommandmvc.quitcommandview.QuitCommandView;
import locationMVC.model.LocationModel;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class UiGameEngineController extends mvc.Controller {

    private final UiGameEngineModel model;
    private final UiGameEngineView view;

    public UiGameEngineController(UiGameEngineModel model, UiGameEngineView view) {
        // Connect model and view.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public UiGameEngineModel getModel() {
        return model;
    }

    @Override
    public UiGameEngineView getView() {
        return view;
    }

    public void wire(Stage stage, HeroesModel hero, MonstersModel monster, LocationModel locationModel) {
        HeroMonsterPanels panels = GameplayWiring.wireHeroAndMonster(hero, monster);

        MoveCommandView moveView = new MoveCommandView();
        new MoveCommandController(hero, locationModel, moveView);

        WiredAttack attack = GameplayWiring.wireAttack(hero, monster);
        AttackCommandView attackView = attack.attackView;

        QuitCommandView quitView = GameplayWiring.wireQuit(stage).quitView;

        HBox top = new HBox(20, panels.heroView, panels.monsterView);
        VBox bottom = new VBox(10, moveView, attackView, quitView);

        view.setCenter(top);
        view.setBottom(bottom);
    }
}

