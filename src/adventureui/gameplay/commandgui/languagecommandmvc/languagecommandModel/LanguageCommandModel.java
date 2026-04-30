package adventureui.gameplay.commandgui.languagecommandmvc.languagecommandModel;

import adventureui.gameplay.commandgui.MyCommand;
import languagesettings.AppLanguage;
import languagesettings.GeneralLanguageSettings;

public class LanguageCommandModel implements MyCommand {

    private AppLanguage selectedLanguage;
    private boolean changed;

    @Override
    public void run() {
        changed = false;

        if (selectedLanguage == null) return;

        GeneralLanguageSettings.setCurrentLanguage(selectedLanguage);
        changed = true;
    }

    public void setSelectedLanguage(AppLanguage selectedLanguage) {
        this.selectedLanguage = selectedLanguage;
    }

    public AppLanguage getSelectedLanguage() {
        return selectedLanguage;
    }

    public boolean isChanged() {
        return changed;
    }

    public void reset() {
        selectedLanguage = null;
        changed = false;
    }
}
