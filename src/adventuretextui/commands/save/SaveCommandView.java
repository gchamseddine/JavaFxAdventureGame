package adventuretextui.commands.save;

import languagesettings.GeneralLanguageSettings;

public class SaveCommandView implements mvc.View {

    private boolean visible = true;

    public void showSaved(String absolutePath) {
        // Save worked.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("save.ok", absolutePath));
    }

    public void showSaveFailed(String absolutePath) {
        // Save failed.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("save.failed", absolutePath));
    }

    @Override
    public void hide() {
        // Stop showing view.
        visible = false;
    }

    @Override
    public void show() {
        // Start showing view.
        visible = true;
    }
}
