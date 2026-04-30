package adventuretextui.combatantsmvc.monstersmvc.trolls;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import adventuretextui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import oldgame.domain.character.combatants.monsters.Trolls;

public class TrollsModel extends MonstersModel {

    private final Trolls troll;
    private boolean enraged = false;

    public TrollsModel(Trolls troll) {
        // Keep a typed link to the domain troll.
        super(troll);
        this.troll = troll;
    }

    @Override
    public void attack(CombatantModel target) {
        // Club hit, double damage when enraged.
        if (target == null || !target.isAlive()) return;

        int damage = troll.getBaseAttack();
        if (enraged || isSpecialReady()) {
            damage *= 2;
            enraged = false;
            setSpecialReady(false);
        }

        dealDamage(target, damage);
    }

    @Override
    public void specialAction() {
        // Next hit is stronger.
        enraged = true;
        setSpecialReady(true);
    }
}

