package adventuretextui.commands.go;

public class GoCommandModel implements mvc.Model {

    private final String direction;

    public GoCommandModel(String direction) {
        // Store direction.
        this.direction = direction == null ? "" : direction;
    }

    @Override
    public void run() {
        // Nothing to run.
    }

    public String getDirection() {
        // Direction word.
        return direction;
    }
}

