package adventuretextui.commandmanagermvc.commandmanagerview;

import languagesettings.GeneralLanguageSettings;

public class CommandManagerView implements mvc.View {

    private boolean visible = true;

    public void showBanner() {
        // Optional banner (welcome is shown by the game engine view).
        if (!visible) return;
    }

    public void showPrompt() {
        // Prompt.
        if (!visible) return;
        System.out.print("> ");
    }

    public void showUnknownCommand() {
        // Unknown command.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("cmd.unknown"));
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

