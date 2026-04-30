package gamemapMVC.view;

import mvc.View;
import locationMVC.view.LocationView;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class GameMapView extends BorderPane implements View {

    private final Label mapName;
    private final Label locationDesc;

    public GameMapView() {
        mapName = new Label();
        mapName.setStyle("-fx-font-size: 18; -fx-font-weight: bold; -fx-text-fill: #ffffff;");

        locationDesc = new Label();
        locationDesc.setStyle("-fx-font-size: 12; -fx-text-fill: #aaaaaa;");

        VBox header = new VBox(4, mapName, locationDesc);
        header.setPadding(new Insets(10));
        header.setStyle("-fx-background-color: #0f0f23;");

        this.setTop(header);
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

    // --- Le controller applique le theme de la map ---
    public void applyTheme(String backgroundColor) {
        this.setStyle("-fx-background-color: " + backgroundColor + ";");
    }

    public void update(String mapDisplayName, String currentLocationDesc) {
        mapName.setText(mapDisplayName);
        locationDesc.setText(currentLocationDesc);
    }

    public void setLocationView(LocationView locationView) {
        this.setCenter(locationView);
    }
}