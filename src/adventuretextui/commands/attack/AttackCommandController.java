package adventuretextui.commands.attack;

import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;
import adventuretextui.combatantsmvc.monstersmvc.monsterscontroller.MonstersController;
import adventuretextui.combatantsmvc.monstersmvc.monstersview.MonstersView;
import adventuretextui.combatantsmvc.monstersmvc.dragons.DragonModel;
import adventuretextui.combatantsmvc.monstersmvc.dwarfs.DwarfsModel;
import adventuretextui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import adventuretextui.combatantsmvc.monstersmvc.trolls.TrollsModel;
import oldgame.domain.character.combatants.monsters.Dragon;
import oldgame.domain.character.combatants.monsters.Dwarfs;
import oldgame.domain.character.combatants.monsters.Monsters;
import oldgame.domain.character.combatants.monsters.Trolls;
import oldgame.domain.location.Location;

public class AttackCommandController extends mvc.Controller {

    private final AttackCommandModel model;
    private final AttackCommandView view;

    public AttackCommandController(AttackCommandModel model, AttackCommandView view) {
        // Liaison MVC : modele + vue.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public AttackCommandModel getModel() {
        // Acces type au modele.
        return model;
    }

    @Override
    public AttackCommandView getView() {
        // Acces type a la vue.
        return view;
    }

    public void execute(HeroesController hero) {
        // Lance un combat contre le monstre demande.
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

            // Les actions speciales se preparent automatiquement si possible.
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
        // Enveloppe le monstre du domaine dans le bon modele (version texte).
        if (m instanceof Dragon d) return new DragonModel(d);
        if (m instanceof Trolls t) return new TrollsModel(t);
        if (m instanceof Dwarfs dw) return new DwarfsModel(dw);
        return null;
    }
}

