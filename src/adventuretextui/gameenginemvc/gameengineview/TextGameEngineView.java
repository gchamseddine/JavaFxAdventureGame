package adventuretextui.gameenginemvc.gameengineview;

import languagesettings.GeneralLanguageSettings;

public class TextGameEngineView implements mvc.View {

    private boolean visible = true;

    public void showBanner() {
        // Petit message de demarrage (accueil + aide).
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("engine.welcome"));
        System.out.println(GeneralLanguageSettings.text("engine.help_hint"));
        System.out.println();
    }

    public void showRestartSession() {
        // Nouvelle session apres un "restart".
        if (!visible) return;
        System.out.println();
        System.out.println(GeneralLanguageSettings.text("engine.new_session"));
        System.out.println();
    }

    public void showHeroChoice() {
        // Demande au joueur de choisir une classe de heros.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("engine.choose_hero"));
        System.out.println(GeneralLanguageSettings.text("engine.hero_choice_1"));
        System.out.println(GeneralLanguageSettings.text("engine.hero_choice_2"));
        System.out.println(GeneralLanguageSettings.text("engine.hero_choice_3"));
        System.out.print("> ");
    }

    public void showInvalidHeroChoice() {
        // Choix invalide : on affiche juste un message.
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.text("engine.invalid_hero_choice"));
    }

    public void showHeroChosen(String heroName, String roomName) {
        // Confirmation du heros choisi + salle de depart.
        if (!visible) return;
        System.out.println();
        System.out.println(GeneralLanguageSettings.format("engine.starting_in", roomName));
        System.out.println(GeneralLanguageSettings.format("engine.good_luck", heroName));
        System.out.println();
    }

    public void showQuitSave(String absolutePath, boolean ok) {
        // Auto-sauvegarde au moment de quitter.
        if (!visible) return;
        if (ok) System.out.println(GeneralLanguageSettings.format("engine.quit_saved", absolutePath));
        else System.out.println(GeneralLanguageSettings.format("engine.quit_save_failed", absolutePath));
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

