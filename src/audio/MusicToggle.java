package audio;

/**
 * Petit \"interrupteur\" pour gerer l'etat muet de la musique.
 *
 * <p>L'idee est de garder ca independant de l'UI : on memorise juste si la
 * musique est coupee, et on essaie de demarrer/arreter le lecteur JavaFX sans
 * faire planter le mode console.</p>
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
            // Ne relance que si JavaFX est dispo et que la piste est trouvee.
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
            // Le mode texte peut tourner sans que JavaFX Media soit initialise.
        }
    }

    private static void safeStop() {
        try {
            BackgroundMusic.stop();
        } catch (RuntimeException ignored) {
        }
    }
}

