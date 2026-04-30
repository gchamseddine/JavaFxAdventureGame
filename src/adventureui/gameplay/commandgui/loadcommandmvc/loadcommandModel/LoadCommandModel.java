package adventureui.gameplay.commandgui.loadcommandmvc.loadcommandModel;

import adventureui.gameplay.commandgui.MyCommand;

public class LoadCommandModel implements MyCommand {

    private String fileName = "";

    public void setFileName(String fileName) {
        this.fileName = fileName == null ? "" : fileName;
    }

    public String getFileName() {
        return fileName;
    }

    @Override
    public void run() {
        // no background behavior
    }

    public void reset() {
        fileName = "";
    }
}