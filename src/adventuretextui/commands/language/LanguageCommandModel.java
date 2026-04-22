package adventuretextui.commands.language;

import languagesettings.AppLanguage;

public class LanguageCommandModel implements mvc.Model {

    private final String rawChoice;

    public LanguageCommandModel(String rawChoice) {
        this.rawChoice = rawChoice == null ? "" : rawChoice.trim();
    }

    @Override
    public void run() {
        // no background behavior
    }

    public boolean hasChoice() {
        return !rawChoice.isBlank();
    }

    public AppLanguage parseChoiceOrNull() {
        if (rawChoice.isBlank()) return null;

        // Accept numeric selection: "1", "2", ...
        try {
            int idx = Integer.parseInt(rawChoice);
            AppLanguage[] all = AppLanguage.values();
            if (idx >= 1 && idx <= all.length) return all[idx - 1];
        } catch (NumberFormatException ignored) {
        }

        // Accept language code: "en", "fr", ...
        return AppLanguage.fromCode(rawChoice);
    }
}

