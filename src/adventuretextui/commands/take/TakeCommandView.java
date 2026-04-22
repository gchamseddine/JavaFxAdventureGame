package adventuretextui.commands.take;

import languagesettings.GeneralLanguageSettings;

public class TakeCommandView implements mvc.View {

    private boolean visible = true;

    public void showTakeWhat() {
        // Missing item name.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("take.what"));
    }

    public void showNoItem() {
        // Item not found.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("take.no_item"));
    }

    public void showTaken(String itemName) {
        // Item picked.
        if (!visible) return;
        if (itemName == null || itemName.isBlank()) return;
        System.out.println(GeneralLanguageSettings.format("take.taken", itemName));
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

