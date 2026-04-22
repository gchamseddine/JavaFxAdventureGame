package adventuretextui.commands.load;

import languagesettings.GeneralLanguageSettings;

public class LoadCommandView implements mvc.View {

    private boolean visible = true;

    public void showNoSave() {
        // No save file.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("load.no_save"));
    }

    public void showLookingForSave(String absolutePath) {
        // Print where we look for the file.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("load.looking", absolutePath));
    }

    public void showLoadFailed(String reason) {
        // Load failed for a reason.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("load.failed", reason));
    }

    public void showLoadedHero(String name, int level, int hp, int maxHp, String room) {
        // Loaded hero summary.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("load.loaded_hero", name, level, hp, maxHp, room));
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

