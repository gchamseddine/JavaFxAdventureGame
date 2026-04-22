package adventuretextui.commands.language;

import languagesettings.AppLanguage;
import languagesettings.GeneralLanguageSettings;

public class LanguageCommandView implements mvc.View {

    private boolean visible = true;

    public void showChoices() {
        if (!visible) return;

        System.out.println(GeneralLanguageSettings.text("lang.title"));
        AppLanguage[] all = AppLanguage.values();
        for (int i = 0; i < all.length; i++) {
            System.out.printf("%d) %s (%s)%n", i + 1, all[i].label(), all[i].code());
        }
        System.out.println(GeneralLanguageSettings.text("lang.hint"));
    }

    public void showChanged(AppLanguage lang) {
        if (!visible) return;
        System.out.println(GeneralLanguageSettings.format("lang.changed", lang.code()));
    }

    @Override
    public void hide() {
        visible = false;
    }

    @Override
    public void show() {
        visible = true;
    }
}

