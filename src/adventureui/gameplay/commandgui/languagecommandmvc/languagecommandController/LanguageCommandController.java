package adventureui.gameplay.commandgui.languagecommandmvc.languagecommandController;

import java.util.Optional;

import adventureui.gameplay.commandgui.languagecommandmvc.languagecommandModel.LanguageCommandModel;
import adventureui.gameplay.commandgui.languagecommandmvc.languagecommandView.LanguageCommandView;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceDialog;
import javafx.stage.Stage;
import languagesettings.AppLanguage;
import languagesettings.GeneralLanguageSettings;
import mvc.Controller;

public class LanguageCommandController extends Controller {

    private final LanguageCommandModel model;
    private final LanguageCommandView view;
    private final Stage ownerStage;

    public LanguageCommandController(LanguageCommandModel model, LanguageCommandView view, Stage ownerStage) {
        super(model, view);
        this.model = model;
        this.view = view;
        this.ownerStage = ownerStage;

        initView();
    }

    private void initView() {
        view.setOnAction(e -> onLanguageClicked());
    }

    private void onLanguageClicked() {
        ChoiceDialog<AppLanguage> dialog = new ChoiceDialog<>(
            GeneralLanguageSettings.getCurrentLanguage(),
            AppLanguage.values()
        );

        dialog.initOwner(ownerStage);
        dialog.setTitle(GeneralLanguageSettings.text("lang.title"));
        dialog.setHeaderText(GeneralLanguageSettings.text("lang.title"));
        dialog.setContentText(GeneralLanguageSettings.text("lang.choose"));

        Optional<AppLanguage> result = dialog.showAndWait();

        if (result.isEmpty()) {
            return;
        }

        model.setSelectedLanguage(result.get());
        model.run();

        if (model.isChanged()) {
            showChanged(result.get());
        }

        model.reset();
    }

    private void showChanged(AppLanguage lang) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.initOwner(ownerStage);
        alert.setTitle(GeneralLanguageSettings.text("lang.title"));
        alert.setHeaderText(null);
        alert.setContentText(
            GeneralLanguageSettings.format("lang.changed", lang.code())
        );
        alert.showAndWait();
    }

    @Override
    public LanguageCommandModel getModel() {
        return model;
    }

    @Override
    public LanguageCommandView getView() {
        return view;
    }
}
