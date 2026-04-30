package adventuretextui.commands.load;

public class LoadCommandModel implements mvc.Model {

    private final String fileName;

    public LoadCommandModel(String fileName) {
        // Stocke le nom du fichier.
        this.fileName = fileName == null ? "" : fileName;
    }

    @Override
    public void run() {
        // Rien a lancer.
    }

    public String getFileName() {
        // Nom du fichier.
        return fileName;
    }
}

