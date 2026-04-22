package adventuretextui.commands.go;

import languagesettings.GeneralLanguageSettings;

public class GoCommandView implements mvc.View {

    private boolean visible = true;

    public void showGoWhere() {
        // Missing direction.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("go.where"));
    }

    public void showNoRoom() {
        // No current room.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("go.no_room"));
    }

    public void showNoExit(String dir) {
        // Exit not found.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("go.no_exit", dir));
    }

    public void showNeedSecretCodeHint() {
        // Coded door needs a code.
        if (!visible) return;
        System.out.print(GeneralLanguageSettings.text("go.need_code"));
    }

    public void showBadCodeInput() {
        // Code was not a number.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("go.bad_code"));
    }

    public void showMoved(String roomName) {
        // Move success.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("go.moved", roomName));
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

