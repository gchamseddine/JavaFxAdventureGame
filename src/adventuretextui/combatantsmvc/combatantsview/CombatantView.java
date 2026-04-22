package adventuretextui.combatantsmvc.combatantsview;

import languagesettings.GeneralLanguageSettings;

public class CombatantView implements mvc.View {

    protected boolean visible = true;

    public void render(String name, int hp, int maxHp, int attack) {
        // Print one simple status line.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("combatant.line", name, hp, maxHp, attack));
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

