package adventuretextui.commands.attack;

public class AttackCommandModel implements mvc.Model {

    private final String targetName;

    public AttackCommandModel(String targetName) {
        // Store the monster name.
        this.targetName = targetName == null ? "" : targetName;
    }

    @Override
    public void run() {
        // Nothing to run.
    }

    public String getTargetName() {
        // Target monster name.
        return targetName;
    }
}

