package audio;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaPlayer.Status;
import javafx.util.Duration;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public final class BackgroundMusic {

    private static MediaPlayer player;
    private static final String DEFAULT_TRACK_RESOURCE = "/ressources/audio/pirates_of_caribbean.mp3";
    private static final String DEFAULT_TRACK_FILE = "src/ressources/audio/pirates_of_caribbean.mp3";

    // Fallback that works on most Windows setups without extra codecs.
    private static final String FALLBACK_WAV_RESOURCE = "/ressources/audio/pirates_of_caribbean.wav";
    private static final String FALLBACK_WAV_FILE = "src/ressources/audio/pirates_of_caribbean.wav";
    private static Clip wavClip;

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
        if (wavClip != null && wavClip.isRunning()) {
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
            // No mp3 available; try wav fallback.
            if (startWavFallback()) return;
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

            // Try WAV fallback (JavaSound) if MP3 failed to create a player.
            startWavFallback();
        }
    }

    public static void stop() {
        try {
            if (player != null) {
                player.stop();
                player.dispose();
            }
        } catch (RuntimeException ignored) {
        } finally {
            player = null;
            stopWavFallback();
        }
    }

    private static boolean startWavFallback() {
        if (wavClip != null) {
            if (!wavClip.isRunning()) {
                wavClip.loop(Clip.LOOP_CONTINUOUSLY);
            }
            return true;
        }

        URL wavUrl = BackgroundMusic.class.getResource(FALLBACK_WAV_RESOURCE);
        File wavFile = wavUrl == null ? new File(FALLBACK_WAV_FILE) : null;
        if (wavUrl == null && (wavFile == null || !wavFile.exists())) {
            return false;
        }

        try (AudioInputStream rawIn = wavUrl != null
                ? AudioSystem.getAudioInputStream(wavUrl)
                : AudioSystem.getAudioInputStream(wavFile)) {

            // Many WAV exports are not directly playable by JavaSound Clip.
            // Convert to PCM_SIGNED 16-bit if needed.
            AudioFormat base = rawIn.getFormat();
            AudioFormat pcm16 = new AudioFormat(
                    AudioFormat.Encoding.PCM_SIGNED,
                    base.getSampleRate(),
                    16,
                    base.getChannels(),
                    base.getChannels() * 2,
                    base.getSampleRate(),
                    false
            );

            AudioInputStream in = AudioSystem.isConversionSupported(pcm16, base)
                    ? AudioSystem.getAudioInputStream(pcm16, rawIn)
                    : rawIn;

            DataLine.Info info = new DataLine.Info(Clip.class, in.getFormat());
            Clip clip = (Clip) AudioSystem.getLine(info);
            clip.open(in);

            // Best-effort volume (still depends on platform/mixer).
            if (clip.isControlSupported(FloatControl.Type.MASTER_GAIN)) {
                FloatControl gain = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
                // Set a conservative gain boost (0 dB) if possible.
                float clamped = Math.max(gain.getMinimum(), Math.min(0.0f, gain.getMaximum()));
                gain.setValue(clamped);
            }

            clip.loop(Clip.LOOP_CONTINUOUSLY);
            wavClip = clip;
            System.err.println("BackgroundMusic: using WAV fallback (" + (wavUrl != null ? "resource" : "file") + ").");
            return true;
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.err.println("BackgroundMusic: WAV fallback failed: " + e.getMessage());
            return false;
        }
    }

    private static void stopWavFallback() {
        if (wavClip == null) return;
        try {
            wavClip.stop();
            wavClip.close();
        } finally {
            wavClip = null;
        }
    }
}

