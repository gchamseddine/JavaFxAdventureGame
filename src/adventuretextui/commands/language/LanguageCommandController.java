package adventuretextui.commands.language;

import languagesettings.AppLanguage;
import languagesettings.GeneralLanguageSettings;

public class LanguageCommandController extends mvc.Controller {

    private final LanguageCommandModel model;
    private final LanguageCommandView view;

    public LanguageCommandController(LanguageCommandModel model, LanguageCommandView view) {
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public LanguageCommandModel getModel() {
        return model;
    }

    @Override
    public LanguageCommandView getView() {
        return view;
    }

    public void execute() {
        if (!model.hasChoice()) {
            view.showChoices();
            return;
        }

        AppLanguage lang = model.parseChoiceOrNull();
        if (lang == null) {
            view.showChoices();
            return;
        }

        GeneralLanguageSettings.setCurrentLanguage(lang);
        view.showChanged(lang);
    }
}

