package adventureui.gameenginemvc.gameengineview;

import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import mvc.View;

public class UiGameEngineView extends BorderPane implements View {

    private final TextArea logArea = new TextArea();

    public UiGameEngineView() {
        // Root layout: left (stats), center (map), right (commands), bottom (logs).
        logArea.setEditable(false);
        logArea.setWrapText(true);
        logArea.setPrefRowCount(6);
        logArea.setStyle(
            "-fx-font-family: Consolas, 'Courier New', monospace;" +
            "-fx-font-size: 12;" +
            "-fx-control-inner-background: #0b0f12;" +
            "-fx-text-fill: #d7e3f0;"
        );
        setBottom(logArea);
    }

    public void appendLog(String text) {
        if (text == null || text.isEmpty()) return;
        logArea.appendText(text);
        if (!text.endsWith("\n")) {
            logArea.appendText("\n");
        }
    }

    public TextArea getLogArea() {
        return logArea;
    }

    @Override
    public void hide() {
        setVisible(false);
        setManaged(false);
    }

    @Override
    public void show() {
        setVisible(true);
        setManaged(true);
    }
}
