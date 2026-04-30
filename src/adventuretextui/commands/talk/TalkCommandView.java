package adventuretextui.commands.talk;

import languagesettings.GeneralLanguageSettings;

public class TalkCommandView implements mvc.View {

    private boolean visible = true;

    public void showTalkToWhom() {
        // Aucun nom donne.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("talk.to_whom"));
    }

    public void showNoOne(String name) {
        // PNJ introuvable.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("talk.no_one", name));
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

