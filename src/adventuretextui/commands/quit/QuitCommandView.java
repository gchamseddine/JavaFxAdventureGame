package adventuretextui.commands.quit;

import languagesettings.GeneralLanguageSettings;

public class QuitCommandView implements mvc.View {

    private boolean visible = true;

    public void showBye() {
        // Petit message de sortie.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("quit.bye"));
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

