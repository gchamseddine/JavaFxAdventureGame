package adventuretextui.gameenginemvc.gameengineview;

import languagesettings.GeneralLanguageSettings;

public class TextGameEngineView implements mvc.View {

    private boolean visible = true;

    public void showBanner() {
        // Start message.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("engine.welcome"));
        System.out.println(GeneralLanguageSettings.text("engine.help_hint"));
        System.out.println();
    }

    public void showRestartSession() {
        // New session after restart.
        if (!visible) return;
        System.out.println();
        System.out.println(GeneralLanguageSettings.text("engine.new_session"));
        System.out.println();
    }

    public void showHeroChoice() {
        // Ask the player to pick a hero.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("engine.choose_hero"));
        System.out.println(GeneralLanguageSettings.text("engine.hero_choice_1"));
        System.out.println(GeneralLanguageSettings.text("engine.hero_choice_2"));
        System.out.println(GeneralLanguageSettings.text("engine.hero_choice_3"));
        System.out.print("> ");
    }

    public void showInvalidHeroChoice() {
        // Invalid hero selection.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("engine.invalid_hero_choice"));
    }

    public void showHeroChosen(String heroName, String roomName) {
        // Confirm chosen hero.
        if (!visible) return;
        System.out.println();
        System.out.println(GeneralLanguageSettings.format("engine.starting_in", roomName));
        System.out.println(GeneralLanguageSettings.format("engine.good_luck", heroName));
        System.out.println();
    }

    public void showQuitSave(String absolutePath, boolean ok) {
        // Auto-save when quitting.
        if (!visible) return;
        if (ok) System.out.println(GeneralLanguageSettings.format("engine.quit_saved", absolutePath));
        else System.out.println(GeneralLanguageSettings.format("engine.quit_save_failed", absolutePath));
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

