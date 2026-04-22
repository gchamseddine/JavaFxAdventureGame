package adventureui.gameplay;

import adventureui.combatantsmvc.heroesmvc.heroescontroller.HeroController;
import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.combatantsmvc.heroesmvc.heroesview.HeroView;
import adventureui.combatantsmvc.monstersmvc.monsterscontroller.MonsterController;
import adventureui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import adventureui.combatantsmvc.monstersmvc.monstersview.MonsterView;
import adventureui.gameplay.commandgui.attackcommandmvc.attackcommandcontroller.AttackCommandController;
import adventureui.gameplay.commandgui.attackcommandmvc.attackcommandview.AttackCommandView;
import adventureui.gameplay.commandgui.bagcommandMVC.bagcommandController.BagCommandController;
import adventureui.gameplay.commandgui.bagcommandMVC.bagcommandModel.BagCommandModel;
import adventureui.gameplay.commandgui.bagcommandMVC.bagcommandView.BagCommandView;
import adventureui.gameplay.commandgui.quitcommandmvc.quitcommandcontroller.QuitCommandController;
import adventureui.gameplay.commandgui.quitcommandmvc.quitcommandmodel.QuitCommandModel;
import adventureui.gameplay.commandgui.quitcommandmvc.quitcommandview.QuitCommandView;
import adventureui.gameplay.commandgui.takecommandmvc.takecommandcontroller.TakeCommandController;
import adventureui.gameplay.commandgui.takecommandmvc.takecommandview.TakeCommandView;
import adventureui.items.bagMVC.bagModel.BagModel;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.stage.Stage;
import locationMVC.model.LocationModel;

/**
 * Shared wiring for JavaFX gameplay commands and combat panels so apps and engines
 * stay consistent without copying the same constructor chains.
 */
public final class GameplayWiring {

    public static final String DEFAULT_ATTACK_BUTTON_TEXT = "ATTACK";

    private GameplayWiring() {
    }

    /** Hero and monster panels with controllers attached. */
    public static final class HeroMonsterPanels {
        public final HeroView heroView;
        public final MonsterView monsterView;

        public HeroMonsterPanels(HeroView heroView, MonsterView monsterView) {
            this.heroView = heroView;
            this.monsterView = monsterView;
        }
    }

    public static HeroMonsterPanels wireHeroAndMonster(HeroesModel hero, MonstersModel monster) {
        HeroView heroView = new HeroView();
        if (hero != null) {
            new HeroController(hero, heroView);
        } else {
            heroView.hide();
        }
        MonsterView monsterView = new MonsterView();
        if (monster != null) {
            new MonsterController(monster, monsterView);
        } else {
            monsterView.hide();
        }
        return new HeroMonsterPanels(heroView, monsterView);
    }

    public static AttackCommandView newAttackCommandView() {
        return new AttackCommandView(DEFAULT_ATTACK_BUTTON_TEXT, true);
    }

    public static final class WiredAttack {
        public final AttackCommandView attackView;
        public final AttackCommandController attackController;

        public WiredAttack(AttackCommandView attackView, AttackCommandController attackController) {
            this.attackView = attackView;
            this.attackController = attackController;
        }
    }

    public static WiredAttack wireAttack(HeroesModel hero, MonstersModel monster) {
        AttackCommandView attackView = newAttackCommandView();
        AttackCommandController attackController = null;
        if (hero != null && monster != null) {
            attackController = new AttackCommandController(hero, monster, attackView);
        } else {
            attackView.hide();
        }
        return new WiredAttack(attackView, attackController);
    }

    public static final class WiredQuit {
        public final QuitCommandView quitView;
        public final QuitCommandController quitController;

        public WiredQuit(QuitCommandView quitView, QuitCommandController quitController) {
            this.quitView = quitView;
            this.quitController = quitController;
        }
    }

    public static WiredQuit wireQuit(Stage stage) {
        QuitCommandView quitView = new QuitCommandView();
        QuitCommandModel quitModel = new QuitCommandModel();
        QuitCommandController quitController = new QuitCommandController(quitModel, quitView, stage);
        return new WiredQuit(quitView, quitController);
    }

    /**
     * Wires take pickup; optional handler runs after each take action (e.g. refresh map).
     */
    public static TakeCommandView wireTake(
            HeroesModel hero,
            LocationModel locationModel,
            EventHandler<ActionEvent> afterTake) {
        TakeCommandView takeView = new TakeCommandView();
        if (hero != null && locationModel != null) {
            new TakeCommandController(hero, locationModel, takeView);
        } else {
            takeView.hide();
        }
        if (afterTake != null) {
            takeView.addEventHandler(ActionEvent.ACTION, afterTake);
        }
        return takeView;
    }

    public static BagCommandView wireBag(Stage stage, BagModel bagModel, HeroesModel hero) {
        BagCommandView bagView = new BagCommandView();
        if (stage != null && bagModel != null && hero != null && hero.getHero() != null) {
            new BagCommandController(new BagCommandModel(), bagView, stage, bagModel, hero.getHero(), hero);
        } else {
            bagView.hide();
        }
        return bagView;
    }
}
