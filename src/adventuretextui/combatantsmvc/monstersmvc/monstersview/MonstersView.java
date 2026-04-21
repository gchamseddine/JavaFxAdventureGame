package adventuretextui.combatantsmvc.monstersmvc.monstersview;

import adventuretextui.combatantsmvc.combatantsview.CombatantView;

public class MonstersView extends CombatantView {

    public void renderMonsterExtras(int xpReward) {
        // Print extra monster info.
        if (!visible) return;
        System.out.printf("XP reward: %d%n", xpReward);
    }

    public void showDragonStrike() {
        // Dragon attack text.
        if (!visible) return;
        System.out.println("The dragon strikes!");
    }

    public void showDragonPrepareFire() {
        // Dragon special text.
        if (!visible) return;
        System.out.println("The dragon prepares fire...");
    }

    public void showTrollSwing() {
        // Troll attack text.
        if (!visible) return;
        System.out.println("The troll swings its club!");
    }

    public void showTrollAngry() {
        // Troll special text.
        if (!visible) return;
        System.out.println("The troll gets angry!");
    }

    public void showDwarfSwingAxe() {
        // Dwarf attack text.
        if (!visible) return;
        System.out.println("The dwarf swings an axe!");
    }

    public void showDwarfDefensiveStance() {
        // Dwarf special text.
        if (!visible) return;
        System.out.println("The dwarf takes a defensive stance.");
    }
}

