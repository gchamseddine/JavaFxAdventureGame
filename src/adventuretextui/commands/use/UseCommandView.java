package adventuretextui.commands.use;

import languagesettings.GeneralLanguageSettings;

public class UseCommandView implements mvc.View {

    private boolean visible = true;

    public void showUseWhat() {
        // Aucun objet indique.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("use.what"));
    }

    public void showNoItem() {
        // Objet introuvable dans le sac.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("use.no_item"));
    }

    public void showUsed(String itemName) {
        // Confirmation d'utilisation.
        if (!visible) return;
        if (itemName == null || itemName.isBlank()) return;
        System.out.println(GeneralLanguageSettings.format("use.used", itemName));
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

