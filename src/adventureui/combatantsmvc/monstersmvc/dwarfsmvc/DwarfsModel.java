package adventureui.combatantsmvc.monstersmvc.dwarfsmvc;

import adventureui.combatantsmvc.combatantsmodel.CombatantModel;
import adventureui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import domain.character.combatants.monsters.Dwarfs;

public class DwarfsModel extends MonstersModel {

    private final Dwarfs dwarfs;

    public DwarfsModel(Dwarfs dwarfs) {
        super(dwarfs);
        this.dwarfs = dwarfs;
        // No dedicated image resource yet.
    }

    @Override
    public void attack(CombatantModel target) {
        if (target == null || !target.isAlive()) {
            return;
        }

        dealDamage(target, dwarfs.getBaseAttack());

        syncFromDomain();
        syncMonsterProps();
        target.syncFromDomain();
    }

    @Override
    public void specialAction() {
        dwarfs.specialAction();
        syncFromDomain();
        syncMonsterProps();
    }
}

