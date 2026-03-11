package adventureui.combatantsmvc.monstersmvc.monsterscontroller;

import adventureui.combatantsmvc.combatantscontroller.BaseAttackController;
import adventureui.combatantsmvc.combatantscontroller.CombatantImageController;
import adventureui.combatantsmvc.combatantscontroller.HealthBarController;
import adventureui.combatantsmvc.combatantscontroller.NameController;
import adventureui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import adventureui.combatantsmvc.monstersmvc.monstersview.MonsterView;


public class MonsterController {

    private final MonstersModel model;
    private final MonsterView view;

    private final CombatantImageController imageController;
    private final NameController nameController;
    private final HealthBarController healthBarController;
    private final BaseAttackController attackController;
    private final MonsterXPRewardController xpRewardController;

    public MonsterController(MonstersModel model, MonsterView view) {
        this.model = model;
        this.view = view;

        this.imageController = new CombatantImageController(model, view.getImageView());
        this.nameController = new NameController(model, view.getNameView());
        this.healthBarController = new HealthBarController(model, view.getHealthBarView());
        this.attackController = new BaseAttackController(model, view.getAttackView());
        this.xpRewardController = new MonsterXPRewardController(model, view.getXpRewardView());
    }

    public MonstersModel getModel() { return model; }
    public MonsterView getView() { return view; }
}