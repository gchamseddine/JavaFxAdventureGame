package adventuretextui.combatantsmvc.monstersmvc.dragons;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import adventuretextui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import oldgame.domain.character.combatants.monsters.Dragon;

public class DragonModel extends MonstersModel {

    private final Dragon dragon;
    private boolean fireReady = false;

    public DragonModel(Dragon dragon) {
        // Keep a typed link to the domain dragon.
        super(dragon);
        this.dragon = dragon;
    }

    @Override
    public void attack(CombatantModel target) {
        // Claw hit, or fire breath if special is ready.
        if (target == null || !target.isAlive()) return;

        if (fireReady || isSpecialReady()) {
            int damage = dragon.getBaseAttack() + 25;
            dealDamage(target, damage);
            fireReady = false;
            setSpecialReady(false);
            return;
        }

        dealDamage(target, dragon.getBaseAttack());
    }

    @Override
    public void specialAction() {
        // Prepare fire breath.
        fireReady = true;
        setSpecialReady(true);
    }
}

