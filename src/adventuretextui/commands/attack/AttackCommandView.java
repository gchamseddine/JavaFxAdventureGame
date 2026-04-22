package adventuretextui.commands.attack;

import languagesettings.GeneralLanguageSettings;

public class AttackCommandView implements mvc.View {

    private boolean visible = true;

    public void showAttackWho() {
        // Ask for a target.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("attack.who"));
    }

    public void showNoMonster() {
        // No target found.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("attack.no_monster"));
    }

    public void showCombatStart(String heroName, String monsterName) {
        // Start message.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("attack.combat_start", heroName, monsterName));
    }

    public void showNewRound() {
        // Round title.
        if (!visible) return;
        System.out.println();
        System.out.println(GeneralLanguageSettings.text("attack.new_round"));
    }

    public void showRoundStatus() {
        // Status header for the round.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("attack.status"));
    }

    public void showMonsterDefeated(String name) {
        // Monster death message.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("attack.monster_defeated", name));
    }

    public void showHeroDefeated(String name) {
        // Hero death message.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("attack.hero_defeated", name));
    }

    @Override
    public void hide() {
        // Stop showing this view.
        visible = false;
    }

    @Override
    public void show() {
        // Start showing this view.
        visible = true;
    }
}

