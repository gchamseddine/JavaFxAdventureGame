package audio;

import java.net.URL;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;

public final class BackgroundMusic {

    private static MediaPlayer player;
    private static final String DEFAULT_TRACK_RESOURCE = "/ressources/audio/pirates_of_caribbean.mp3";

    private BackgroundMusic() {}

    /**
     * Starts looping background music if the resource exists.
     * Put your file at: {@value #DEFAULT_TRACK_RESOURCE} (in the classpath).
     */
    public static void startLoop(double volume0to1) {
        if (MusicToggle.isMuted()) {
            return;
        }
        if (player != null) {
            player.play();
            return;
        }

        URL url = BackgroundMusic.class.getResource(DEFAULT_TRACK_RESOURCE);
        if (url == null) {
            // No audio file packaged -> keep silent.
            return;
        }

        try {
            Media media = new Media(url.toExternalForm());
            player = new MediaPlayer(media);
            player.setVolume(Math.max(0.0, Math.min(1.0, volume0to1)));

            // Loop forever.
            player.setOnEndOfMedia(() -> {
                player.seek(Duration.ZERO);
                player.play();
            });

            player.play();
        } catch (RuntimeException e) {
            // If media subsystem isn't available, don't crash the game.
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

