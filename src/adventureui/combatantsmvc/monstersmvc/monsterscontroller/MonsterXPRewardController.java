package adventureui.combatantsmvc.monstersmvc.monsterscontroller;

import adventureui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import adventureui.combatantsmvc.monstersmvc.monstersview.MonsterXPRewardView;
import languagesettings.GeneralLanguageSettings;
import javafx.beans.binding.Bindings;
import mvc.Controller;

public class MonsterXPRewardController extends Controller {

    private final MonstersModel model;
    private final MonsterXPRewardView view;

    public MonsterXPRewardController(MonstersModel model, MonsterXPRewardView view) {
        super(model, view);

        this.model = model;
        this.view = view;

        bind();
    }

    @Override
    public MonstersModel getModel() {
        return model;
    }

    @Override
    public MonsterXPRewardView getView() {
        return view;
    }

    private void bind() {
        view.textProperty().bind(
        Bindings.createStringBinding(
            () -> GeneralLanguageSettings.format(
                "monster.xp_reward",
                model.xpRewardProperty().get()
            ),
            GeneralLanguageSettings.currentLanguageProperty(),
            model.xpRewardProperty()
            )
        );
    }
}