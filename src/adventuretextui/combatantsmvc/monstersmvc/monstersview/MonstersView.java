package adventuretextui.combatantsmvc.monstersmvc.monstersview;

import adventuretextui.combatantsmvc.combatantsview.CombatantView;
import languagesettings.GeneralLanguageSettings;

public class MonstersView extends CombatantView {

    public void renderMonsterExtras(int xpReward) {
        // Print monster info after the base combatant line.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("monster.xp_reward", xpReward));
    }

    public void showDragonStrike() {
        // Dragon attack text.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("monster.dragon_strike"));
    }

    public void showDragonPrepareFire() {
        // Dragon special text.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("monster.dragon_prepare_fire"));
    }

    public void showDwarfSwingAxe() {
        // Dwarf attack text.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("monster.dwarf_swing"));
    }

    public void showDwarfDefensiveStance() {
        // Dwarf special text.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("monster.dwarf_defensive"));
    }

    public void showTrollSwing() {
        // Troll attack text.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("monster.troll_swing"));
    }

    public void showTrollAngry() {
        // Troll special text.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("monster.troll_angry"));
    }
}
