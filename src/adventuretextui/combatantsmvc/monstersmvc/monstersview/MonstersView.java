package adventuretextui.combatantsmvc.monstersmvc.monstersview;

import adventuretextui.combatantsmvc.combatantsview.CombatantView;
import languagesettings.GeneralLanguageSettings;

public class MonstersView extends CombatantView {

    public void renderMonsterExtras(int xpReward) {
        // Affiche les infos du monstre apres la ligne de base.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("monster.xp_reward", xpReward));
    }

    public void showDragonStrike() {
        // Texte d'attaque (dragon).
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("monster.dragon_strike"));
    }

    public void showDragonPrepareFire() {
        // Texte special (dragon).
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("monster.dragon_prepare_fire"));
    }

    public void showDwarfSwingAxe() {
        // Texte d'attaque (nain).
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("monster.dwarf_swing"));
    }

    public void showDwarfDefensiveStance() {
        // Texte special (nain).
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("monster.dwarf_defensive"));
    }

    public void showTrollSwing() {
        // Texte d'attaque (troll).
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("monster.troll_swing"));
    }

    public void showTrollAngry() {
        // Texte special (troll).
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("monster.troll_angry"));
    }
}
