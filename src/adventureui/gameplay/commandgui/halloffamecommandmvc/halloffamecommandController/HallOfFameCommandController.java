package adventureui.gameplay.commandgui.halloffamecommandmvc.halloffamecommandController;

import adventureui.gameplay.commandgui.halloffamecommandmvc.halloffamecommandModel.HallOfFameCommandModel;
import adventureui.gameplay.commandgui.halloffamecommandmvc.halloffamecommandView.HallOfFameCommandView;
import mvc.Controller;

public class HallOfFameCommandController extends Controller {

    private final HallOfFameCommandModel model;
    private final HallOfFameCommandView view;

    public HallOfFameCommandController(HallOfFameCommandModel model,
                                       HallOfFameCommandView view) {
        super(model, view);
        this.model = model;
        this.view = view;

        initView();
    }

    private void initView() {
        view.setOnAction(e -> showHall());
    }

    private void showHall() {
        model.run(); // loads entries
        view.displayHallOfFame(model.getEntries());
    }

    @Override
    public HallOfFameCommandModel getModel() {
        return model;
    }

    @Override
    public HallOfFameCommandView getView() {
        return view;
    }
}