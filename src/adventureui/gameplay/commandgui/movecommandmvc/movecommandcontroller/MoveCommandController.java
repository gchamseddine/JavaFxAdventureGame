package adventureui.gameplay.commandgui.movecommandmvc.movecommandcontroller;

import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.gameplay.commandgui.movecommandmvc.movecommandmodel.MoveCommandModel;
import adventureui.gameplay.commandgui.movecommandmvc.movecommandview.MoveCommandView;

public class MoveCommandController {

    private final HeroesModel hero;
    private final MoveCommandView view;
    private final MoveCommandModel model;

    public MoveCommandController(HeroesModel hero, MoveCommandView view) {
        this.hero = hero;
        this.view = view;
        this.model = new MoveCommandModel(hero, null);

        initView();
    }

    private void initView() {
        view.getGoButton().setOnAction(e -> moveAction());
        view.getDirectionField().setOnAction(e -> moveAction());
    }

    private void moveAction() {
        model.setDirection(view.getEnteredDirection());
        model.run();

        if (model.isMoveSucceeded()) {
            view.displayMoveSuccess(hero.locationProperty().get());
            view.clearInput();
        } else {
            view.displayInvalidDirection();
        }
    }
}