package oldgame.domain.util;

/**
 * Log simple pour le domaine (oldgame) sans dependance UI.
 *
 * <p>Par defaut, ca ecrit dans la console. Le mode UI peut remplacer le sink
 * pour afficher les messages dans l'interface.</p>
 */
public final class GameLog {

    @FunctionalInterface
    public interface Sink {
        void log(String message);
    }

    private static volatile Sink sink = msg -> {
        if (msg == null) return;
        System.out.println(msg);
    };

    private GameLog() {}

    public static void setSink(Sink newSink) {
        sink = (newSink == null) ? sink : newSink;
    }

    public static void log(String message) {
        Sink s = sink;
        if (s == null) return;
        s.log(message);
    }
}

