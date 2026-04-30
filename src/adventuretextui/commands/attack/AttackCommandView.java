package adventuretextui.commands.attack;

import languagesettings.GeneralLanguageSettings;

public class AttackCommandView implements mvc.View {

    private boolean visible = true;

    public void showAttackWho() {
        // Demande sur qui attaquer.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("attack.who"));
    }

    public void showNoMonster() {
        // Aucun monstre trouve avec ce nom.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("attack.no_monster"));
    }

    public void showCombatStart(String heroName, String monsterName) {
        // Message de debut de combat.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("attack.combat_start", heroName, monsterName));
    }

    public void showNewRound() {
        // Titre de tour.
        if (!visible) return;
        System.out.println();
        System.out.println(GeneralLanguageSettings.text("attack.new_round"));
    }

    public void showRoundStatus() {
        // En-tete \"statut\" du tour.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("attack.status"));
    }

    public void showMonsterDefeated(String name) {
        // Message quand le monstre meurt.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("attack.monster_defeated", name));
    }

    public void showHeroDefeated(String name) {
        // Message quand le heros meurt.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("attack.hero_defeated", name));
    }

    @Override
    public void hide() {
        // On arrete d'afficher la vue.
        visible = false;
    }

    @Override
    public void show() {
        // On re-affiche la vue.
        visible = true;
    }
}

