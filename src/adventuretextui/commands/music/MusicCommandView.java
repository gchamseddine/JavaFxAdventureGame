package adventuretextui.commands.music;

import languagesettings.GeneralLanguageSettings;

public class MusicCommandView implements mvc.View {

    private boolean visible = true;

    public void showUsage() {
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("music.usage"));
    }

    public void showMuted() {
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("music.muted"));
    }

    public void showUnmuted() {
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("music.unmuted"));
    }

    public void showCurrent(boolean muted) {
        if (!visible) return;
        System.out.println(
                muted
                        ? GeneralLanguageSettings.text("music.current_muted")
                        : GeneralLanguageSettings.text("music.current_playing")
        );
    }

    @Override
    public void hide() {
        visible = false;
    }

    @Override
    public void show() {
        visible = true;
    }
}

