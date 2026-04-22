package audio;

/**
 * Small, UI-agnostic place to store music mute state and (when possible)
 * start/stop the JavaFX background player safely.
 */
public final class MusicToggle {

    private static boolean muted = false;
    private static double defaultVolume = 0.25;

    private MusicToggle() {}

    public static boolean isMuted() {
        return muted;
    }

    public static void setMuted(boolean value) {
        muted = value;
        if (muted) {
            safeStop();
        } else {
            // Only resumes if JavaFX is available and a track exists.
            safeStart();
        }
    }

    public static void toggle() {
        setMuted(!muted);
    }

    public static void setDefaultVolume(double volume0to1) {
        defaultVolume = Math.max(0.0, Math.min(1.0, volume0to1));
    }

    private static void safeStart() {
        try {
            BackgroundMusic.startLoop(defaultVolume);
        } catch (RuntimeException ignored) {
            // TextUI can run without JavaFX media properly initialized.
        }
    }

    private static void safeStop() {
        try {
            BackgroundMusic.stop();
        } catch (RuntimeException ignored) {
        }
    }
}

