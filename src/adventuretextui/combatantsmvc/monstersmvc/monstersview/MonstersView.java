package adventuretextui.combatantsmvc.monstersmvc.monstersview;

import adventuretextui.combatantsmvc.combatantsview.CombatantView;

public class MonstersView extends CombatantView {

    public void renderMonsterExtras(int xpReward) {
        // Print monster info after the base combatant line.
        if (!visible) return;
        System.out.printf("XP reward: %d%n", xpReward);
    }

    public void showDragonStrike() {
        // Dragon attack text.
        if (!visible) return;
        System.out.println("The dragon lashes with claws and tail.");
    }

    public void showDragonPrepareFire() {
        // Dragon special text.
        if (!visible) return;
        System.out.println("The dragon inhales, throat glowing...");
    }

    public void showDwarfSwingAxe() {
        // Dwarf attack text.
        if (!visible) return;
        System.out.println("The dwarf swings a heavy axe.");
    }

    public void showDwarfDefensiveStance() {
        // Dwarf special text.
        if (!visible) return;
        System.out.println("The dwarf raises shield and braces.");
    }

    public void showTrollSwing() {
        // Troll attack text.
        if (!visible) return;
        System.out.println("The troll swings a crude club.");
    }

    public void showTrollAngry() {
        // Troll special text.
        if (!visible) return;
        System.out.println("The troll roars and beats its chest.");
    }
}
