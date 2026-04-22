package adventuretextui.commands.help;

import languagesettings.GeneralLanguageSettings;

public class HelpCommandView implements mvc.View {

    private boolean visible = true;

    public void showHelp() {
        // Print commands list.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("help.available"));
        System.out.println("- status");
        System.out.println("- look");
        System.out.println("- go <direction-or-room> [code]");
        System.out.println("- take <item>");
        System.out.println("- use <item>");
        System.out.println("- attack <monster>");
        System.out.println("- bag");
        System.out.println("- talk <name>");
        System.out.println("- load [file]");
        System.out.println("- lang");
        System.out.println("- music [on|off|mute|unmute]");
        System.out.println("- restart");
        System.out.println("- quit");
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

