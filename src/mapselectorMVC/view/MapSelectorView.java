package mapselectorMVC.view;

import mvc.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.List;

public class MapSelectorView extends VBox implements View {

    private final HBox buttonsBox;
    private final List<Button> mapButtons = new ArrayList<>();

    public MapSelectorView() {
        Label title = new Label("SELECT YOUR MAP");
        title.setStyle("-fx-font-size: 32; -fx-font-weight: bold; -fx-text-fill: #ffffff;");

        Label subtitle = new Label("Choose your adventure");
        subtitle.setStyle("-fx-font-size: 14; -fx-text-fill: #888888;");

        buttonsBox = new HBox(30);
        buttonsBox.setAlignment(Pos.CENTER);

        this.setAlignment(Pos.CENTER);
        this.setSpacing(20);
        this.setPadding(new Insets(40));
        this.setStyle("-fx-background-color: #0a0a1a;");
        this.getChildren().addAll(title, subtitle, buttonsBox);
    }

    @Override
    public void show() {
        setVisible(true);
        setManaged(true);
        setDisable(false);
    }

    @Override
    public void hide() {
        setVisible(false);
        setManaged(false);
        setDisable(true);
    }

    public void addMapButton(String name, String emptyCellColor, String borderColor) {
        Button btn = new Button(name);
        btn.setPrefSize(180, 80);
        btn.setStyle("-fx-background-color: " + emptyCellColor + "; -fx-text-fill: #ffffff; -fx-font-size: 16; -fx-font-weight: bold; -fx-border-color: " + borderColor + "; -fx-border-width: 2; -fx-cursor: hand;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: " + borderColor + "; -fx-text-fill: #ffffff; -fx-font-size: 16; -fx-font-weight: bold; -fx-border-color: " + borderColor + "; -fx-border-width: 2; -fx-cursor: hand;"));
        btn.setOnMouseExited(e ->  btn.setStyle("-fx-background-color: " + emptyCellColor + "; -fx-text-fill: #ffffff; -fx-font-size: 16; -fx-font-weight: bold; -fx-border-color: " + borderColor + "; -fx-border-width: 2; -fx-cursor: hand;"));
        mapButtons.add(btn);
        buttonsBox.getChildren().add(btn);
    }

    public List<Button> getMapButtons() { return mapButtons; }
}