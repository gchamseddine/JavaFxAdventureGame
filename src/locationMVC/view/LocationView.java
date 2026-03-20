package locationMVC.view;

import mvc.View;
import locationMVC.model.LocationModel;
import domain.location.exits.Exit;
import domain.items.Item;
import domain.character.combatants.monsters.Monsters;
import domain.character.npcs.Creatures;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;

public class LocationView extends GridPane implements View {

    private static final int GRID_SIZE = LocationModel.GRID_SIZE;
    private static final int CELL_SIZE = 64;

    // --- Thème visuel ---
    private String backgroundColor = "#1a1a2e";
    private String borderColor     = "#4a4a8a";
    private String emptyCellColor  = "#1a1a3a";

    public LocationView() {
        this.setHgap(2);
        this.setVgap(2);
        this.setPadding(new Insets(10));
        applyTheme();
    }

    // --- mvc.View ---

    @Override
    public void show() { this.setVisible(true); }

    @Override
    public void hide() { this.setVisible(false); }

    // --- Thème ---

    public void applyTheme(String backgroundColor, String borderColor, String emptyCellColor) {
        this.backgroundColor = backgroundColor;
        this.borderColor     = borderColor;
        this.emptyCellColor  = emptyCellColor;
        applyTheme();
    }

    private void applyTheme() {
        this.setStyle("-fx-background-color: " + backgroundColor + ";");
    }

    // --- Mise à jour ---

    public void update(LocationModel model) {
        this.getChildren().clear();
        for (int row = 0; row < GRID_SIZE; row++)
            for (int col = 0; col < GRID_SIZE; col++)
                this.add(buildCell(row, col, model.getCellContent(row, col)), col, row);
    }

    // --- Construction d'une case ---

    private StackPane buildCell(int row, int col, Object content) {
        StackPane cell = new StackPane();
        cell.setPrefSize(CELL_SIZE, CELL_SIZE);

        boolean isBorder = (row == 0 || row == GRID_SIZE - 1
                || col == 0 || col == GRID_SIZE - 1);

        String bg = isBorder ? borderColor : emptyCellColor;
        cell.setStyle("-fx-background-color: " + bg + "; -fx-border-color: " + borderColor + "; -fx-border-width: 1;");

        if (content != null) {
            Label label = new Label(getCellText(content));
            label.setWrapText(true);
            label.setAlignment(Pos.CENTER);
            label.setStyle(getCellStyle(content));
            cell.getChildren().add(label);
        }

        return cell;
    }

    private String getCellText(Object content) {
        if (content instanceof Exit)      return "🚪";
        if (content instanceof Item)      return ((Item) content).getName();
        if (content instanceof Monsters)  return ((Monsters) content).getName();
        if (content instanceof Creatures) return ((Creatures) content).getName();
        return "";
    }

    private String getCellStyle(Object content) {
        if (content instanceof Exit)      return "-fx-text-fill: #ffdd44; -fx-font-size: 20;";
        if (content instanceof Item)      return "-fx-text-fill: #44ddaa; -fx-font-size: 10;";
        if (content instanceof Monsters)  return "-fx-text-fill: #ff4444; -fx-font-size: 10;";
        if (content instanceof Creatures) return "-fx-text-fill: #44aaff; -fx-font-size: 10;";
        return "";
    }
}