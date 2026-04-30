package adventuretextui.commands.attack;

public class AttackCommandModel implements mvc.Model {

    private final String targetName;

    public AttackCommandModel(String targetName) {
        // Stocke le nom du monstre.
        this.targetName = targetName == null ? "" : targetName;
    }

    @Override
    public void run() {
        // Rien a lancer.
    }

    public String getTargetName() {
        // Nom du monstre cible.
        return targetName;
    }
}

