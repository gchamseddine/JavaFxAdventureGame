package adventuretextui.commands.talk;

import languagesettings.GeneralLanguageSettings;

public class TalkCommandView implements mvc.View {

    private boolean visible = true;

    public void showTalkToWhom() {
        // Missing target.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("talk.to_whom"));
    }

    public void showNoOne(String name) {
        // Npc not found.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("talk.no_one", name));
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

