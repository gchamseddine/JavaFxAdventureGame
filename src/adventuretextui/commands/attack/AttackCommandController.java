package adventuretextui.commands.attack;

import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;
import adventuretextui.combatantsmvc.monstersmvc.monsterscontroller.MonstersController;
import adventuretextui.combatantsmvc.monstersmvc.monstersview.MonstersView;
import adventuretextui.combatantsmvc.monstersmvc.dragons.DragonModel;
import adventuretextui.combatantsmvc.monstersmvc.dwarfs.DwarfsModel;
import adventuretextui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import adventuretextui.combatantsmvc.monstersmvc.trolls.TrollsModel;
import domain.character.combatants.monsters.Dragon;
import domain.character.combatants.monsters.Dwarfs;
import domain.character.combatants.monsters.Monsters;
import domain.character.combatants.monsters.Trolls;
import domain.location.Location;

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

    public void execute(HeroesController hero) {
        // Run the fight.
        if (hero == null) return;

        String targetName = model.getTargetName();
        if (targetName.isBlank()) {
            view.showAttackWho();
            return;
        }

        Location current = hero.getModel().getCurrentLocation();
        if (current == null) {
            view.showNoMonster();
            return;
        }

        Monsters targetDomain = current.getMonsters().stream()
                .filter(m -> m.getName().equalsIgnoreCase(targetName))
                .findFirst()
                .orElse(null);

        if (targetDomain == null) {
            view.showNoMonster();
            return;
        }

        MonstersModel target = wrapMonster(targetDomain);
        if (target == null) {
            view.showNoMonster();
            return;
        }

        MonstersController targetController = new MonstersController(target, new MonstersView());

        view.showCombatStart(hero.getModel().getName(), target.getName());

        while (hero.getModel().isAlive() && target.isAlive()) {
            view.showNewRound();
            view.showRoundStatus();
            hero.render();
            targetController.render();

            // Specials are prepared automatically if possible.
            if (!hero.getModel().isSpecialReady()) hero.specialAction();
            if (!target.isSpecialReady()) target.specialAction();

            hero.attack(target);
            if (!target.isAlive()) break;

            target.attack(hero.getModel());
            if (!hero.getModel().isAlive()) break;

            hero.regenerateResource();
        }

        if (!target.isAlive()) {
            current.getMonsters().remove(targetDomain);
            hero.gainXP(target.getXpReward());
            view.showMonsterDefeated(target.getName());
        } else if (!hero.getModel().isAlive()) {
            view.showHeroDefeated(hero.getModel().getName());
        }
    }

    private MonstersModel wrapMonster(Monsters m) {
        // Wrap domain monster into the right text-ui model.
        if (m instanceof Dragon d) return new DragonModel(d);
        if (m instanceof Trolls t) return new TrollsModel(t);
        if (m instanceof Dwarfs dw) return new DwarfsModel(dw);
        return null;
    }
}

