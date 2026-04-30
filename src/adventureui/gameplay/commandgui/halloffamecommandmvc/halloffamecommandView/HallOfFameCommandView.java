package adventureui.gameplay.commandgui.halloffamecommandmvc.halloffamecommandView;

import persistence.halloffame.HallEntry;
import javafx.scene.control.Alert;
import java.util.List;
import javafx.scene.control.Button;
import mvc.View;

public class HallOfFameCommandView extends Button implements View {

    public HallOfFameCommandView() {
        super("HALL OF FAME");
        setPrefWidth(140);
        setPrefHeight(40);
    }

    public void displayHallOfFame(List<HallEntry> entries) {
        StringBuilder sb = new StringBuilder("=== Hall of Fame ===\n\n");

        int rank = 1;
        for (HallEntry e : entries) {
            sb.append(rank++)
              .append(". ")
              .append(e.name)
              .append(" - ")
              .append(e.score)
              .append(" (")
              .append(e.date)
              .append(")\n");
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(sb.toString());
        alert.showAndWait();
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
}