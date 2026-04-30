package audio;

import java.net.URL;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;

/**
 * Petit utilitaire pour la musique d'ambiance (JavaFX {@link MediaPlayer}).
 *
 * <p>Remarque : il faut le module JavaFX <i>media</i> a l'execution.</p>
 */
public final class BackgroundMusic {

    private static final String TRACK_RESOURCE = "/ressources/audio/pirates_of_carribean2.mp3";
    private static MediaPlayer player;

    private BackgroundMusic() {}

    public static void startLoop(double volume0to1) {
        if (MusicToggle.isMuted()) return;
        if (player != null) {
            player.play();
            return;
        }

        URL url = BackgroundMusic.class.getResource(TRACK_RESOURCE);
        if (url == null) return;

        try {
            Media media = new Media(url.toExternalForm());
            player = new MediaPlayer(media);
            player.setVolume(Math.max(0.0, Math.min(1.0, volume0to1)));
            player.setOnEndOfMedia(() -> {
                player.seek(Duration.ZERO);
                player.play();
            });
            player.play();
        } catch (RuntimeException e) {
            player = null;
        }
    }

    public static void stop() {
        if (player == null) return;
        try {
            player.stop();
            player.dispose();
        } finally {
            player = null;
        }
    }
}

