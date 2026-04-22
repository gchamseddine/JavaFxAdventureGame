package adventuretextui.commands.quit;

import languagesettings.GeneralLanguageSettings;

public class QuitCommandView implements mvc.View {

    private boolean visible = true;

    public void showBye() {
        // Exit message.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("quit.bye"));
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

