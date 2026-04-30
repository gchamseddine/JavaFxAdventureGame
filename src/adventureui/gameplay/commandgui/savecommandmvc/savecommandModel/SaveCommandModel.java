package adventureui.gameplay.commandgui.savecommandmvc.savecommandModel;

import adventureui.gameplay.commandgui.MyCommand;

public class SaveCommandModel implements MyCommand {

    private String fileName = "";
    private boolean saveRequested = false;

    public void setFileName(String fileName) {
        this.fileName = fileName == null ? "" : fileName;
    }

    public String getFileName() {
        return fileName;
    }

    public boolean isSaveRequested() {
        return saveRequested;
    }

    @Override
    public void run() {
        saveRequested = true;
    }

    public void reset() {
        fileName = "";
        saveRequested = false;
    }
}
