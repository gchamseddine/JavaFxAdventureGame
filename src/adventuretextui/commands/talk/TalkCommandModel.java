package adventuretextui.commands.talk;

public class TalkCommandModel implements mvc.Model {

    private final String targetName;

    public TalkCommandModel(String targetName) {
        // Stocke le nom du PNJ.
        this.targetName = targetName == null ? "" : targetName;
    }

    @Override
    public void run() {
        // Rien a lancer.
    }

    public String getTargetName() {
        // Nom du PNJ.
        return targetName;
    }
}

