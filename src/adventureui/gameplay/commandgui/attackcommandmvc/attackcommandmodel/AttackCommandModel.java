package adventureui.gameplay.commandgui.attackcommandmvc.attackcommandmodel;

import adventureui.gameplay.commandgui.MyCommand;
import adventureui.combatantsmvc.heroesmvc.heroesmodel.HeroesModel;
import adventureui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;

public class AttackCommandModel implements MyCommand {

    private final HeroesModel hero;
    private final MonstersModel target;

    private boolean fightStarted = false;
    private boolean targetInvalid = false;
    private boolean heroDead = false;
    private boolean monsterDead = false;

    // to show the xp gained in the ui keep track of the xp gained
    private int xpGained = 0;

    // Callbacks (déclenchés à la fin)
    private Runnable onHeroDead = () -> {};
    private Runnable onMonsterDead = () -> {};
    // private Runnable onDragonSlain = () -> {};

    public AttackCommandModel(HeroesModel hero, MonstersModel target) {
        this.hero = hero;
        this.target = target;
    }

    // setters callbacks
    public void setOnHeroDead(Runnable r) {
        if (r == null) {
            this.onHeroDead = () -> {};
        } else {
            this.onHeroDead = r;
        }
    }

    public void setOnMonsterDead(Runnable r) {
        if (r == null) {
            this.onMonsterDead = () -> {};
        } else {
            this.onMonsterDead = r;
        }
    }

    /*
    public void setOnDragonSlain(Runnable r) {
        if (r == null) {
            this.onDragonSlain = () -> {};
        } else {
            this.onDragonSlain = r;
        }
    }
    */

    // getters
    public boolean isFightStarted() { return fightStarted; }
    public boolean isTargetInvalid() { return targetInvalid; }
    public boolean isHeroDead() { return heroDead; }
    public boolean isMonsterDead() { return monsterDead; }
    public int getXpGained() { return xpGained; }

    // parceque on appele l instance attack plusieurs fois 2 combats par exemples
    public void reset() {
        fightStarted = false;
        targetInvalid = false;
        heroDead = false;
        monsterDead = false;
        xpGained = 0;
    }

    @Override
    public void run() {

        reset();

        // Validate
        if (hero == null || target == null) {
            targetInvalid = true;
            return;
        }

        if (!hero.isAlive() || !target.isAlive()) {
            targetInvalid = true;
            return;
        }

        fightStarted = true;

        // Combat tour par tour
        while (hero.isAlive() && target.isAlive()) {

            // PHASE 1 : Preparation des actions speciale
            if (!hero.isSpecialReady()) {
                hero.specialAction();
            }

            if (!target.isSpecialReady()) {
                target.specialAction();
            }

            // PHASE 2 on attaque
            hero.attack(target);
            if (!target.isAlive()) {
                break;
            }

            target.attack(hero);
            if (!hero.isAlive()) {
                break;
            }

            // PHASE 3 on regenere de ressource
            hero.regenerateResource();
        }

        // Result
        if (!target.isAlive()) {
            xpGained = target.getXpReward();
            hero.gainXP(xpGained);

            monsterDead = true;

            /*
            if (target.domainMonster() instanceof Dragon) {
                onDragonSlain.run();
            }
            */
            //callbacks
            onMonsterDead.run();

        } else if (!hero.isAlive()) {
            heroDead = true;
            onHeroDead.run();
        }
    }
}