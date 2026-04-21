package adventuretextui.commands.load;

public class LoadCommandModel implements mvc.Model {

    private final String fileName;

    public LoadCommandModel(String fileName) {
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

