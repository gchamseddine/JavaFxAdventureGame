package adventuretextui.combatantsmvc.combatantsview;

import languagesettings.GeneralLanguageSettings;

public class CombatantView implements mvc.View {

    protected boolean visible = true;

    public void render(String name, int hp, int maxHp, int attack) {
        // Affiche une ligne simple de statut.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("combatant.line", name, hp, maxHp, attack));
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

