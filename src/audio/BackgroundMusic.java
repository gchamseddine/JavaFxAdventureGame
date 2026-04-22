package audio;

import java.io.File;
import java.net.URL;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaPlayer.Status;
import javafx.util.Duration;

public final class BackgroundMusic {

    private static MediaPlayer player;
    private static final String DEFAULT_TRACK_RESOURCE = "/ressources/audio/pirates_of_caribbean.mp3";
    private static final String DEFAULT_TRACK_FILE = "src/ressources/audio/pirates_of_caribbean.mp3";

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
            if (player.getStatus() != Status.PLAYING) {
                player.play();
            }
            return;
        }

        String source = null;
        URL url = BackgroundMusic.class.getResource(DEFAULT_TRACK_RESOURCE);
        if (url != null) {
            source = url.toExternalForm();
        } else {
            File f = new File(DEFAULT_TRACK_FILE);
            if (f.exists()) {
                source = f.toURI().toString();
            }
        }
        if (source == null) {
            System.err.println("BackgroundMusic: track not found (resource or file).");
            return;
        }

        try {
            Media media = new Media(source);
            player = new MediaPlayer(media);
            player.setVolume(Math.max(0.0, Math.min(1.0, volume0to1)));

            // Loop forever.
            player.setOnEndOfMedia(() -> {
                player.seek(Duration.ZERO);
                player.play();
            });
            player.setOnError(() -> System.err.println("BackgroundMusic error: " + player.getError()));
            media.setOnError(() -> System.err.println("BackgroundMusic media error: " + media.getError()));

            player.play();
        } catch (RuntimeException e) {
            // If media subsystem isn't available, don't crash the game.
            System.err.println("BackgroundMusic: could not start: " + e.getMessage());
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

