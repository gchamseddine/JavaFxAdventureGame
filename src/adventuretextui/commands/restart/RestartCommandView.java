package adventuretextui.commands.restart;

import languagesettings.GeneralLanguageSettings;

public class RestartCommandView implements mvc.View {

    private boolean visible = true;

    public void showRestarting() {
        // Message pour dire qu'on relance.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("restart.restarting"));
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
