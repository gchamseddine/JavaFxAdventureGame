package adventuretextui.commands.save;

public class SaveCommandModel implements mvc.Model {

    private final String fileName;

    public SaveCommandModel(String fileName) {
        // Store file name.
        this.fileName = fileName == null ? "" : fileName;
    }

    @Override
    public void run() {
        // Nothing to run.
    }

    public String getFileName() {
        // File name.
        return fileName;
    }
}
