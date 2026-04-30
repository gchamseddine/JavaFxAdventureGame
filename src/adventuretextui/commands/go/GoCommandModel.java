package adventuretextui.commands.go;

public class GoCommandModel implements mvc.Model {

    private final String[] args;

    public GoCommandModel(String[] args) {
        // Stocke les arguments de go (direction ou salle, code optionnel).
        this.args = args == null ? new String[0] : args;
    }

    @Override
    public void run() {
        // Rien a lancer.
    }

    public String getTarget() {
        // Premier mot : direction ou nom de salle.
        return args.length >= 1 ? args[0] : "";
    }

    public Integer getOptionalCode() {
        // Deuxieme mot : code secret si present.
        if (args.length < 2) return null;
        try {
            return Integer.parseInt(args[1].trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
