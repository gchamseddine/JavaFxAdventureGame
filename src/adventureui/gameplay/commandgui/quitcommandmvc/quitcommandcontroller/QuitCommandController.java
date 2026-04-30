package adventureui.gameplay.commandgui.quitcommandmvc.quitcommandcontroller;

import adventureui.gameplay.commandgui.quitcommandmvc.quitcommandmodel.QuitCommandModel;
import adventureui.gameplay.commandgui.quitcommandmvc.quitcommandview.QuitCommandView;
import languagesettings.GeneralLanguageSettings;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;
import mvc.Controller;

public class QuitCommandController extends Controller {

    private final QuitCommandModel model;
    private final QuitCommandView view;
    private final Stage stage;

    public QuitCommandController(QuitCommandModel model, QuitCommandView view, Stage stage) {
        super(model , view);

        this.model = model;
        this.view = view;
        this.stage = stage;

        initView();
    }

    private void initView() {
        view.setOnAction(e -> onQuitClicked());
    }

    private void onQuitClicked() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.initOwner(stage);
        alert.setTitle(GeneralLanguageSettings.text("quit.title"));
        alert.setHeaderText(GeneralLanguageSettings.text("quit.header"));
        alert.setContentText(GeneralLanguageSettings.text("quit.confirm"));

        ButtonType result = alert.showAndWait().orElse(ButtonType.CANCEL);

        if (result == ButtonType.OK) {
            model.run();
            quitGame();
        }
    }

    private void quitGame() {
        stage.close();
    }

    @Override
    public QuitCommandModel getModel() {
        return model;
    }
    
    @Override
    public QuitCommandView getView() {
        return view;
    }
}