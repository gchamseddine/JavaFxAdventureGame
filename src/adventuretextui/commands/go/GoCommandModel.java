package adventuretextui.commands.go;

public class GoCommandModel implements mvc.Model {

    private final String[] args;

    public GoCommandModel(String[] args) {
        // Store go arguments (place name or direction, optional code).
        this.args = args == null ? new String[0] : args;
    }

    @Override
    public void run() {
        // Nothing to run.
    }

    public String getTarget() {
        // First word: direction or room name.
        return args.length >= 1 ? args[0] : "";
    }

    public Integer getOptionalCode() {
        // Second word: secret code if present.
        if (args.length < 2) return null;
        try {
            return Integer.parseInt(args[1].trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
