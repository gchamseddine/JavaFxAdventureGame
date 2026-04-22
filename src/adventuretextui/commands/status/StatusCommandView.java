package adventuretextui.commands.status;

import languagesettings.GeneralLanguageSettings;

public class StatusCommandView implements mvc.View {

    private boolean visible = true;

    public void showHeader() {
        // Small header.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("status.header"));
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

