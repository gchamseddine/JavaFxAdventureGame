package adventuretextui.commands.status;

import languagesettings.GeneralLanguageSettings;

public class StatusCommandView implements mvc.View {

    private boolean visible = true;

    public void showHeader() {
        // Petit entete.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("status.header"));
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

