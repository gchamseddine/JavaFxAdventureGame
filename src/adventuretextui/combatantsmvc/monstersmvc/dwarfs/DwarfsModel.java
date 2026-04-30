package adventuretextui.combatantsmvc.monstersmvc.dwarfs;

import adventuretextui.combatantsmvc.combatantsmodel.CombatantModel;
import adventuretextui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import oldgame.domain.character.combatants.monsters.Dwarfs;

public class DwarfsModel extends MonstersModel {

    private final Dwarfs dwarf;
    private boolean counterStance = false;

    public DwarfsModel(Dwarfs dwarf) {
        // Keep a typed link to the domain dwarf.
        super(dwarf);
        this.dwarf = dwarf;
    }

    @Override
    public void attack(CombatantModel target) {
        // Simple axe hit.
        if (target == null || !target.isAlive()) return;
        dealDamage(target, dwarf.getBaseAttack());
    }

    @Override
    public void specialAction() {
        // Prepare a block chance.
        counterStance = true;
        setSpecialReady(true);
    }

    @Override
    public void takeDamage(int amount) {
        // Sometimes block the next hit.
        if (amount <= 0) return;
        if (!isAlive()) return;

        if (counterStance || isSpecialReady()) {
            boolean blocked = Math.random() < 0.3;
            counterStance = false;
            setSpecialReady(false);
            if (blocked) return;
        }

        super.takeDamage(amount);
    }
}

