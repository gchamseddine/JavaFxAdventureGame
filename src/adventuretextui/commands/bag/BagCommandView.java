package adventuretextui.commands.bag;

import languagesettings.GeneralLanguageSettings;

public class BagCommandView implements mvc.View {

    private boolean visible = true;

    public void showHeader() {
        // Entete du sac.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("bag.header"));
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

