package adventuretextui.commands.talk;

public class TalkCommandModel implements mvc.Model {

    private final String targetName;

    public TalkCommandModel(String targetName) {
        // Store npc name.
        this.targetName = targetName == null ? "" : targetName;
    }

    @Override
    public void run() {
        // Nothing to run.
    }

    public String getTargetName() {
        // Npc name.
        return targetName;
    }
}

