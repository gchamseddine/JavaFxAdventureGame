package adventuretextui.commands.bag;

import languagesettings.GeneralLanguageSettings;

public class BagCommandView implements mvc.View {

    private boolean visible = true;

    public void showHeader() {
        // Bag header.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("bag.header"));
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

