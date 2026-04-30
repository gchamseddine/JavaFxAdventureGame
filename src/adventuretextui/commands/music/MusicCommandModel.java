package adventuretextui.commands.music;

public class MusicCommandModel implements mvc.Model {

    private final String arg;

    public MusicCommandModel(String arg) {
        this.arg = arg == null ? "" : arg.trim().toLowerCase();
    }

    @Override
    public void run() {
        // Rien a executer : on ne fait que parser l'argument.
    }

    public boolean isExplicitMute() {
        return arg.equals("mute") || arg.equals("off") || arg.equals("0");
    }

    public boolean isExplicitUnmute() {
        return arg.equals("unmute") || arg.equals("on") || arg.equals("1");
    }

    public boolean hasArg() {
        return !arg.isBlank();
    }
}

