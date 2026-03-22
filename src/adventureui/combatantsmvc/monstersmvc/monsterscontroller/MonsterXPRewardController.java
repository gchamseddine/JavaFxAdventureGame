package adventureui.combatantsmvc.monstersmvc.monsterscontroller;


import adventureui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import adventureui.combatantsmvc.monstersmvc.monstersview.MonsterXPRewardView;
import javafx.beans.binding.Bindings;

public class MonsterXPRewardController extends mvc.Controller {

    private final MonsterXPRewardView view;
    private final MonstersModel model;

    public MonsterXPRewardController(MonstersModel model, MonsterXPRewardView view) {
        super(model , view);
        this.model = model;
        this.view = view;

        view.textProperty().bind(
                Bindings.format("XP Reward: %d", model.xpRewardProperty())
        );
    }
}