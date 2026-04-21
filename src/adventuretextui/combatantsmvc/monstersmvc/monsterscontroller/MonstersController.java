package adventuretextui.combatantsmvc.monstersmvc.monsterscontroller;

import adventuretextui.combatantsmvc.combatantscontroller.CombatantController;
import adventuretextui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import adventuretextui.combatantsmvc.monstersmvc.monstersview.MonstersView;

public class MonstersController extends CombatantController {

    protected final MonstersModel model;
    protected final MonstersView view;

    public MonstersController(MonstersModel model, MonstersView view) {
        // Connect the monster model and view.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public MonstersModel getModel() {
        // Get the monster model.
        return model;
    }

    @Override
    public MonstersView getView() {
        // Get the monster view.
        return view;
    }

    @Override
    public void render() {
        // Print base line + monster extras.
        super.render();
        view.renderMonsterExtras(model.getXpReward());
    }
}

