package adventureui.gameenginemvc.gameengineview;

import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.control.SplitPane;
import javafx.scene.Node;
import mvc.View;

public class UiGameEngineView extends BorderPane implements View {

    private final BorderPane gamePane = new BorderPane();
    private final TextArea logArea = new TextArea();

    public UiGameEngineView() {
        // Root layout: split vertical (game / logs) so logs are resizable.
        logArea.setEditable(false);
        logArea.setWrapText(true);
        logArea.setPrefRowCount(6);
        logArea.setStyle(
            "-fx-font-family: Consolas, 'Courier New', monospace;" +
            "-fx-font-size: 12;" +
            "-fx-control-inner-background: #0b0f12;" +
            "-fx-text-fill: #d7e3f0;"
        );

        SplitPane split = new SplitPane(gamePane, logArea);
        split.setOrientation(javafx.geometry.Orientation.VERTICAL);
        split.setDividerPositions(0.82);
        setCenter(split);
    }

    public void setGameLeft(Node n) { gamePane.setLeft(n); }
    public void setGameCenter(Node n) { gamePane.setCenter(n); }
    public void setGameRight(Node n) { gamePane.setRight(n); }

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
