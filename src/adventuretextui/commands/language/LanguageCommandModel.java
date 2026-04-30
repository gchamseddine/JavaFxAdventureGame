package adventuretextui.commands.language;

import languagesettings.AppLanguage;

public class LanguageCommandModel implements mvc.Model {

    private final String rawChoice;

    public LanguageCommandModel(String rawChoice) {
        this.rawChoice = rawChoice == null ? "" : rawChoice.trim();
    }

    @Override
    public void run() {
        // Rien a executer : on ne fait que valider/parcer le choix.
    }

    public boolean hasChoice() {
        return !rawChoice.isBlank();
    }

    public AppLanguage parseChoiceOrNull() {
        if (rawChoice.isBlank()) return null;

        // On accepte un choix numerique : "1", "2", ...
        try {
            int idx = Integer.parseInt(rawChoice);
            AppLanguage[] all = AppLanguage.values();
            if (idx >= 1 && idx <= all.length) return all[idx - 1];
        } catch (NumberFormatException ignored) {
        }

        // Ou un code de langue : "en", "fr", ...
        return AppLanguage.fromCode(rawChoice);
    }
}

