package adventureui.gameplay.commandgui.movecommandmvc.movecommandview;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;

public class MoveCommandView extends HBox {

    private final TextField directionField;
    private final Button goButton;

    public MoveCommandView() {
        this.directionField = new TextField();
        this.goButton = new Button("GO");

        directionField.setPromptText("north / south / east / west");
        directionField.setPrefWidth(180);

        goButton.setPrefWidth(120);
        goButton.setPrefHeight(40);

        setSpacing(10);
        getChildren().addAll(directionField, goButton);
    }

    public TextField getDirectionField() {
        return directionField;
    }

    public Button getGoButton() {
        return goButton;
    }

    public String getEnteredDirection() {
        return directionField.getText();
    }

    public void clearInput() {
        directionField.clear();
    }

    private void popup(Alert.AlertType type, String msg) {
        Alert a = new Alert(type);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

    public void displayMissingDirection() {
        popup(Alert.AlertType.ERROR, "Go where?");
    }

    public void displayInvalidDirection() {
        popup(Alert.AlertType.ERROR, "Impossible direction or exit locked/unavailable.");
    }

    public void displayMoveSuccess(String locationName) {
        popup(Alert.AlertType.INFORMATION, "You moved to: " + locationName);
    }
}