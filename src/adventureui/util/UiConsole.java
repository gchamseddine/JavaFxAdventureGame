package adventureui.util;

import javafx.application.Platform;
import javafx.scene.control.TextArea;

import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 * Petit helper: envoie System.out/System.err dans une TextArea JavaFX.
 *
 * <p>Ca permet de voir les messages du "vieux" domaine (System.out.println)
 * directement dans l'UI, sans toucher tout le code.</p>
 */
public final class UiConsole {

    private UiConsole() {}

    public static void install(TextArea target) {
        if (target == null) return;

        PrintStream ps = new PrintStream(new OutputStream() {
            private final StringBuilder buf = new StringBuilder();

            @Override
            public void write(int b) {
                char c = (char) b;
                buf.append(c);
                if (c == '\n') flushBuf();
            }

            @Override
            public void write(byte[] b, int off, int len) {
                buf.append(new String(b, off, len, StandardCharsets.UTF_8));
                if (buf.indexOf("\n") >= 0) flushBuf();
            }

            private void flushBuf() {
                String s = buf.toString();
                buf.setLength(0);
                if (s.isEmpty()) return;
                Platform.runLater(() -> target.appendText(s));
            }
        }, true, StandardCharsets.UTF_8);

        System.setOut(ps);
        System.setErr(ps);
    }
}

