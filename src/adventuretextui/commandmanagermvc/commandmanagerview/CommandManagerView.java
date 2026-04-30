package adventuretextui.commandmanagermvc.commandmanagerview;

import languagesettings.GeneralLanguageSettings;

public class CommandManagerView implements mvc.View {

    private boolean visible = true;

    public void showBanner() {
        // Banniere optionnelle (l'accueil principal est affiche par le moteur).
        if (!visible) return;
    }

    public void showPrompt() {
        // Invite de commande.
        if (!visible) return;
        System.out.print("> ");
    }

    public void showUnknownCommand() {
        // Commande inconnue.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("cmd.unknown"));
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

