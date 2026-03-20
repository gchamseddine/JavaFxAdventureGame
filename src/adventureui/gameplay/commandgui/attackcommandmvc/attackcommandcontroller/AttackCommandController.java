package adventureui.gameplay.commandgui.attackcommandmvc.attackcommandcontroller;

import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import adventureui.gameplay.commandgui.attackcommandmvc.attackcommandmodel.AttackCommandModel;
import adventureui.gameplay.commandgui.attackcommandmvc.attackcommandview.AttackCommandView;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class AttackCommandController {

    private final HeroesModel hero;
    private MonstersModel target;

    private final AttackCommandView view;

    
    private final BooleanProperty monsterDeadProperty = new SimpleBooleanProperty(false);
    private final BooleanProperty heroDeadProperty = new SimpleBooleanProperty(false);
    private final IntegerProperty xpGainedProperty = new SimpleIntegerProperty(0);

    public AttackCommandController(HeroesModel hero, MonstersModel target, AttackCommandView view) {
        this.hero = hero;
        this.target = target;
        this.view = view;

        initView();
        reset();
    }

    public AttackCommandView getView() {
        return view;
    }

    public BooleanProperty monsterDeadProperty() { return monsterDeadProperty; }
    public BooleanProperty heroDeadProperty() { return heroDeadProperty; }
    public IntegerProperty xpGainedProperty() { return xpGainedProperty; }

    public void setTarget(MonstersModel newTarget) {
        this.target = newTarget;
        reset();
    }

    public void reset() {
        monsterDeadProperty.set(false);
        heroDeadProperty.set(false);
        xpGainedProperty.set(0);
        
        hideOrShowButton();    
    }

    //appel le show ou le hide de la view
    public void hideOrShowButton() {
        // show/hide ONLY the button
        if (target == null || !hero.isAlive() || !target.isAlive()) {
            view.hideButton();
        } else {
            view.showButton();
        }
    }

    //declanche le combat
    private void initView() {
        view.getKey().setOnAction(e -> attackAction());
    }

    private void attackAction() {

        AttackCommandModel model = new AttackCommandModel(hero, target);
        model.run();

        if (model.isTargetInvalid()) {
            view.displayInvalidTarget();
            return;
        }

        if (model.isMonsterDead()) {
            int xp = model.getXpGained();
            view.displayMonsterDefeated(xp);

            xpGainedProperty.set(xp);
            monsterDeadProperty.set(true);
            return;
        }

        if (model.isHeroDead()) {
            view.displayHeroDead();
            heroDeadProperty.set(true);
        }

        hideOrShowButton();
    }
}