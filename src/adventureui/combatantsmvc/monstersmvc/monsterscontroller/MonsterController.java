package adventureui.combatantsmvc.monstersmvc.monsterscontroller;

import adventureui.combatantsmvc.combatantscontroller.CombatantController;
import adventureui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import adventureui.combatantsmvc.monstersmvc.monstersview.MonsterView;

public class MonsterController extends CombatantController {

    private final MonstersModel model;
    private final MonsterView view;

    private final MonsterXPRewardController xpRewardController;

    public MonsterController(MonstersModel model, MonsterView view) {
        super(model, view);

        this.model = model;
        this.view = view;

        this.xpRewardController = new MonsterXPRewardController(model, view.getXpRewardView());

        subControllers.add(xpRewardController);
    }

    @Override
    public MonstersModel getModel() {
        return model;
    }

    @Override
    public MonsterView getView() {
        return view;
    }
}