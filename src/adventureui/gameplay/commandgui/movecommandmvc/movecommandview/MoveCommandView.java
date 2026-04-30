package adventureui.gameplay.commandgui.movecommandmvc.movecommandview;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import mvc.View;

public class MoveCommandView extends VBox implements View {

    private final Button northWestButton = new Button("↖");
    private final Button northButton     = new Button("↑");
    private final Button northEastButton = new Button("↗");

    private final Button westButton      = new Button("←");
    private final Button eastButton      = new Button("→");

    private final Button southWestButton = new Button("↙");
    private final Button southButton     = new Button("↓");
    private final Button southEastButton = new Button("↘");

    private final Button changeLocationButton = new Button("Changer de lieu");

    public MoveCommandView() {
        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(8);
        grid.setAlignment(Pos.CENTER);

        northWestButton.setPrefSize(50, 50);
        northButton.setPrefSize(50, 50);
        northEastButton.setPrefSize(50, 50);
        westButton.setPrefSize(50, 50);
        eastButton.setPrefSize(50, 50);
        southWestButton.setPrefSize(50, 50);
        southButton.setPrefSize(50, 50);
        southEastButton.setPrefSize(50, 50);

        changeLocationButton.setPrefWidth(150);
        changeLocationButton.setPrefHeight(40);

        grid.add(northWestButton, 0, 0);
        grid.add(northButton,     1, 0);
        grid.add(northEastButton, 2, 0);

        grid.add(westButton,      0, 1);
        grid.add(eastButton,      2, 1);

        grid.add(southWestButton, 0, 2);
        grid.add(southButton,     1, 2);
        grid.add(southEastButton, 2, 2);

        setSpacing(10);
        setAlignment(Pos.CENTER);

        getChildren().addAll(grid, changeLocationButton);

        // Cache par defaut: il apparait seulement quand on est pres d'une sortie.
        hideChangeLocationButton();
    }

    @Override
    public void hide() {
        setVisible(false);
        setManaged(false);
        setDisable(true);
    }

    @Override
    public void show() {
        setVisible(true);
        setManaged(true);
        setDisable(false);
    }

    public void hideChangeLocationButton() {
        changeLocationButton.setVisible(false);
        changeLocationButton.setManaged(false);
        changeLocationButton.setDisable(true);
    }

    public void showChangeLocationButton() {
        changeLocationButton.setVisible(true);
        changeLocationButton.setManaged(true);
        changeLocationButton.setDisable(false);
    }

    public Button getNorthWestButton() {
        return northWestButton;
    }

    public Button getNorthButton() {
        return northButton;
    }

    public Button getNorthEastButton() {
        return northEastButton;
    }

    public Button getWestButton() {
        return westButton;
    }

    public Button getEastButton() {
        return eastButton;
    }

    public Button getSouthWestButton() {
        return southWestButton;
    }

    public Button getSouthButton() {
        return southButton;
    }

    public Button getSouthEastButton() {
        return southEastButton;
    }

    public Button getChangeLocationButton() {
        return changeLocationButton;
    }
}