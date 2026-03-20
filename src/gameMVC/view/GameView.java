package gameMVC.view;

import mvc.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class GameView extends HBox implements View {

    private final VBox   leftPanel;
    private final VBox   rightPanel;
    private final Button backButton;

    public GameView() {
        // --- Panneau gauche ---
        leftPanel = new VBox();
        leftPanel.setStyle("-fx-background-color: #0a0a1a;");
        HBox.setHgrow(leftPanel, Priority.ALWAYS);

        // --- Bouton retour ---
        backButton = new Button("← Retour");
        backButton.setStyle(
                "-fx-background-color: #2a2a5a;" +
                        "-fx-text-fill: #ffffff;" +
                        "-fx-font-size: 12;" +
                        "-fx-cursor: hand;" +
                        "-fx-border-color: #4a4a8a; -fx-border-width: 1;"
        );

        // --- Panneau droit ---
        Label placeholder = new Label("Infos joueur\n& commandes\n(à venir)");
        placeholder.setStyle("-fx-text-fill: #555577; -fx-font-size: 14; -fx-text-alignment: center;");
        placeholder.setAlignment(Pos.CENTER);

        rightPanel = new VBox(10, backButton, placeholder);
        rightPanel.setAlignment(Pos.TOP_LEFT);
        rightPanel.setStyle("-fx-background-color: #0f0f23; -fx-border-color: #4a4a8a; -fx-border-width: 0 0 0 1;");
        rightPanel.setPadding(new Insets(10));
        HBox.setHgrow(rightPanel, Priority.ALWAYS);

        this.setStyle("-fx-background-color: #0a0a1a;");
    }

    @Override public void show() { this.setVisible(true); }
    @Override public void hide() { this.setVisible(false); }

    public void showFullScreen(Node node) {
        this.getChildren().clear();
        HBox.setHgrow(node, Priority.ALWAYS);
        this.getChildren().add(node);
    }

    public void showWithRightPanel(Node node) {
        leftPanel.getChildren().clear();
        leftPanel.getChildren().add(node);
        VBox.setVgrow(node, Priority.ALWAYS);

        this.getChildren().clear();
        this.getChildren().addAll(leftPanel, rightPanel);
    }

    public Button getBackButton()   { return backButton; }
    public VBox   getLeftPanel()    { return leftPanel; }
    public VBox   getRightPanel()   { return rightPanel; }
}