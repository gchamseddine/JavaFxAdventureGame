package adventureui.gameenginemvc.gameenginecontroller;

import adventureui.combatantsmvc.heroesmvc.heroescontroller.HeroController;
import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.combatantsmvc.heroesmvc.heroesview.HeroView;
import adventureui.combatantsmvc.monstersmvc.monsterscontroller.MonsterController;
import adventureui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import adventureui.combatantsmvc.monstersmvc.monstersview.MonsterView;
import adventureui.gameenginemvc.gameenginemodel.UiGameEngineModel;
import adventureui.gameenginemvc.gameengineview.UiGameEngineView;
import adventureui.gameplay.commandgui.attackcommandmvc.attackcommandcontroller.AttackCommandController;
import adventureui.gameplay.commandgui.attackcommandmvc.attackcommandview.AttackCommandView;
import adventureui.gameplay.commandgui.movecommandmvc.movecommandcontroller.MoveCommandController;
import adventureui.gameplay.commandgui.movecommandmvc.movecommandview.MoveCommandView;
import adventureui.gameplay.commandgui.quitcommandmvc.quitcommandcontroller.QuitCommandController;
import adventureui.gameplay.commandgui.quitcommandmvc.quitcommandmodel.QuitCommandModel;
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
        // Build the main UI layout and command controllers.
        HeroView heroView = new HeroView();
        new HeroController(hero, heroView);

        MonsterView monsterView = new MonsterView();
        new MonsterController(monster, monsterView);

        MoveCommandView moveView = new MoveCommandView();
        new MoveCommandController(hero, locationModel, moveView);

        AttackCommandView attackView = new AttackCommandView("ATTACK", true);
        new AttackCommandController(hero, monster, attackView);

        QuitCommandView quitView = new QuitCommandView();
        new QuitCommandController(new QuitCommandModel(), quitView, stage);

        HBox top = new HBox(20, heroView, monsterView);
        VBox bottom = new VBox(10, moveView, attackView, quitView);

        view.setCenter(top);
        view.setBottom(bottom);
    }
}

