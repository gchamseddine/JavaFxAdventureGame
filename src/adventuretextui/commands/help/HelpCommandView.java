package adventuretextui.commands.help;

import languagesettings.GeneralLanguageSettings;

public class HelpCommandView implements mvc.View {

    private boolean visible = true;

    public void showHelp() {
        // Affiche la liste des commandes disponibles.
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
        // On arrete d'afficher la vue.
        visible = false;
    }

    @Override
    public void show() {
        // On re-affiche la vue.
        visible = true;
    }
}

