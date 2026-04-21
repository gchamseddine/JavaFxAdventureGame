package adventuretextui.commands.attack;

import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;
import adventuretextui.combatantsmvc.monstersmvc.monsterscontroller.MonstersController;

public class AttackCommandController extends mvc.Controller {

    private final AttackCommandModel model;
    private final AttackCommandView view;

    public AttackCommandController(AttackCommandModel model, AttackCommandView view) {
        // Connect the model and view.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public AttackCommandModel getModel() {
        // Get the model.
        return model;
    }

    @Override
    public AttackCommandView getView() {
        // Get the view.
        return view;
    }

    public void execute(HeroesController hero, MonstersController monster) {
        // Run the fight.
        if (hero == null || monster == null) return;

        String targetName = model.getTargetName();
        if (targetName.isBlank()) {
            view.showAttackWho();
            return;
        }

        String monsterName = monster.getModel().getName();
        if (monsterName == null || !monsterName.equalsIgnoreCase(targetName)) {
            view.showNoMonster();
            return;
        }

        view.showCombatStart(hero.getModel().getName(), monsterName);

        while (hero.getModel().isAlive() && monster.getModel().isAlive()) {
            view.showNewRound();

            if (!hero.getModel().isSpecialReady()) hero.specialAction();
            if (!monster.getModel().isSpecialReady()) monster.specialAction();

            hero.attack(monster.getModel());
            if (!monster.getModel().isAlive()) break;

            monster.attack(hero.getModel());
            if (!hero.getModel().isAlive()) break;

            hero.regenerateResource();
        }

        if (!monster.getModel().isAlive()) {
            hero.gainXP(monster.getModel().getXpReward());
            view.showMonsterDefeated(monsterName);
        } else if (!hero.getModel().isAlive()) {
            view.showHeroDefeated(hero.getModel().getName());
        }
    }
}

