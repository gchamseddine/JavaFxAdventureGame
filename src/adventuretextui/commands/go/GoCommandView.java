package adventuretextui.commands.go;

import languagesettings.GeneralLanguageSettings;

public class GoCommandView implements mvc.View {

    private boolean visible = true;

    public void showGoWhere() {
        // Aucun argument : on demande ou aller.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("go.where"));
    }

    public void showNoRoom() {
        // Impossible : aucune salle courante.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("go.no_room"));
    }

    public void showNoExit(String dir) {
        // Aucune sortie correspondante.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("go.no_exit", dir));
    }

    public void showNeedSecretCodeHint() {
        // Porte codee : on demande le code.
        if (!visible) return;
        System.out.print(GeneralLanguageSettings.text("go.need_code"));
    }

    public void showBadCodeInput() {
        // Le code n'est pas un nombre valide.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("go.bad_code"));
    }

    public void showMoved(String roomName) {
        // Deplacement reussi.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("go.moved", roomName));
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

