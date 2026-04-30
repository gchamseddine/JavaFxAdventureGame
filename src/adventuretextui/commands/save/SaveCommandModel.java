package adventuretextui.commands.save;

public class SaveCommandModel implements mvc.Model {

    private final String fileName;

    public SaveCommandModel(String fileName) {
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
