package adventuretextui.commands.save;

import languagesettings.GeneralLanguageSettings;

public class SaveCommandView implements mvc.View {

    private boolean visible = true;

    public void showSaved(String absolutePath) {
        // Sauvegarde OK.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("save.ok", absolutePath));
    }

    public void showSaveFailed(String absolutePath) {
        // Sauvegarde ratee.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("save.failed", absolutePath));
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
