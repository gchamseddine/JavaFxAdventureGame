package adventuretextui.combatantsmvc.combatantscontroller;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import adventuretextui.combatantsmvc.combatantsview.CombatantView;


public class CombatantController extends mvc.Controller {

    protected final CombatantModel model;
    protected final CombatantView view;

    public CombatantController(CombatantModel model, CombatantView view) {
        // Liaison MVC : modele + vue.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public CombatantModel getModel() {
        return model;
    }

    @Override
    public CombatantView getView() {
        // Acces type a la vue.
        return view;
    }

    public void render() {
        // Lit les valeurs du modele et les affiche via la vue.
        view.render(
                model.getName(),
                model.getCurrentHealth(),
                model.getMaxHealth(),
                model.getBaseAttack()
        );
    }

    public void attack(CombatantModel target) {
        // Delegue l'attaque au modele.
        model.attack(target);
    }

    public void specialAction() {
        // Demande au modele de lancer son action speciale.
        model.specialAction();
    }
}

