package adventuretextui.commands.take;

import languagesettings.GeneralLanguageSettings;

public class TakeCommandView implements mvc.View {

    private boolean visible = true;

    public void showTakeWhat() {
        // Aucun objet indique.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("take.what"));
    }

    public void showNoItem() {
        // Objet introuvable.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("take.no_item"));
    }

    public void showTaken(String itemName) {
        // Confirmation de ramassage.
        if (!visible) return;
        if (itemName == null || itemName.isBlank()) return;
        System.out.println(GeneralLanguageSettings.format("take.taken", itemName));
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

