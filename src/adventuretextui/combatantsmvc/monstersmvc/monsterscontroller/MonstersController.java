package adventuretextui.combatantsmvc.monstersmvc.monsterscontroller;

import adventuretextui.combatantsmvc.combatantscontroller.CombatantController;
import adventuretextui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import adventuretextui.combatantsmvc.monstersmvc.monstersview.MonstersView;

public class MonstersController extends CombatantController {

    protected final MonstersModel model;
    protected final MonstersView view;

    public MonstersController(MonstersModel model, MonstersView view) {
        // Lie le modele et la vue du monstre.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public MonstersModel getModel() {
        // Recupere le modele.
        return model;
    }

    @Override
    public MonstersView getView() {
        // Recupere la vue.
        return view;
    }

    @Override
    public void render() {
        // Affiche la ligne de base + infos du monstre.
        super.render();
        view.renderMonsterExtras(model.getXpReward());
    }
}

