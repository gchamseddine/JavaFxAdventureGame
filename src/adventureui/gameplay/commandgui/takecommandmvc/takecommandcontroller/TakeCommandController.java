package adventureui.gameplay.commandgui.takecommandmvc.takecommandcontroller;

import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.gameplay.commandgui.takecommandmvc.takecommandmodel.TakeCommandModel;
import adventureui.gameplay.commandgui.takecommandmvc.takecommandview.TakeCommandView;
import languagesettings.GeneralLanguageSettings;
import locationMVC.model.LocationModel;
import mvc.Controller;

public class TakeCommandController extends Controller {

    private final TakeCommandModel model;
    private final TakeCommandView view;

    public TakeCommandController(HeroesModel hero, LocationModel locationModel, TakeCommandView view) {
        super(new TakeCommandModel(hero, locationModel), view);

        this.model = (TakeCommandModel) super.getModel();
        this.view = view;

        initView();
    }

    private void initView() {
        view.setOnAction(e -> takeAction());
    }

    private void takeAction() {
        model.run();

        if (model.isNoItemHere()) {
            view.displayNoItemHere();
            return;
        }

        if (model.isTakeSucceeded()) {
            view.displayTakeSuccess(GeneralLanguageSettings.itemName(model.getTakenItem()));
        }
    }

    @Override
    public TakeCommandModel getModel() {
        return model;
    }

    @Override
    public TakeCommandView getView() {
        return view;
    }
}