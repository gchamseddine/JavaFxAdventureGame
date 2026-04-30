package adventuretextui.commands.load;

import languagesettings.GeneralLanguageSettings;

public class LoadCommandView implements mvc.View {

    private boolean visible = true;

    public void showNoSave() {
        // Aucune sauvegarde.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("load.no_save"));
    }

    public void showLookingForSave(String absolutePath) {
        // Affiche ou on cherche la sauvegarde.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("load.looking", absolutePath));
    }

    public void showLoadFailed(String reason) {
        // Le chargement a echoue.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("load.failed", reason));
    }

    public void showLoadedHero(String name, int level, int hp, int maxHp, String room) {
        // Resume du heros charge.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("load.loaded_hero", name, level, hp, maxHp, room));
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

