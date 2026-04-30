package adventureui.gameplay.commandgui.attackcommandmvc.attackcommandcontroller;

import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import adventureui.gameplay.commandgui.attackcommandmvc.attackcommandmodel.AttackCommandModel;
import adventureui.gameplay.commandgui.attackcommandmvc.attackcommandview.AttackCommandView;
import persistence.halloffame.HallOfFamePersistence;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import mvc.Controller;

public class AttackCommandController extends Controller {

    private final HeroesModel hero;
    private MonstersModel target;
    private final AttackCommandView view;

    private final BooleanProperty monsterDeadProperty = new SimpleBooleanProperty(false);
    private final BooleanProperty heroDeadProperty = new SimpleBooleanProperty(false);
    private final IntegerProperty xpGainedProperty = new SimpleIntegerProperty(0);

    public AttackCommandController(HeroesModel hero, MonstersModel target, AttackCommandView view) {
        super(new AttackCommandModel(hero, target), view);

        this.hero = hero;
        this.target = target;
        this.view = view;

        initView();
        reset();
    }

    @Override
    public AttackCommandView getView() {
        return view;
    }

    public BooleanProperty monsterDeadProperty() {
        return monsterDeadProperty;
    }

    public BooleanProperty heroDeadProperty() {
        return heroDeadProperty;
    }

    public IntegerProperty xpGainedProperty() {
        return xpGainedProperty;
    }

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

    private void initView() {
        view.setOnAction(e -> attackAction());
    }

    private void hideOrShowButton() {
        if (target == null || !hero.isAlive() || !target.isAlive()) {
            view.hide();
        } else {
            view.show();
        }
    }

    private void attackAction() {
        AttackCommandModel model = new AttackCommandModel(hero, target);
        model.run();

        if (model.isTargetInvalid()) {
            view.displayInvalidTarget();
            hideOrShowButton();
            return;
        }

        if (model.isMonsterDead()) {
            int xp = model.getXpGained();

            xpGainedProperty.set(xp);
            monsterDeadProperty.set(true);

            view.displayMonsterDefeated(xp);
            hideOrShowButton();
            return;
        }

        if (model.isHeroDead()) {
            heroDeadProperty.set(true);
            view.displayHeroDead();
            HallOfFamePersistence.record(hero.getHero());
        }

        hideOrShowButton();
    }
}