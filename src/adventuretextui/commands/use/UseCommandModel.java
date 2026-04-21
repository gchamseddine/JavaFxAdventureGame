package adventuretextui.commands.use;

public class UseCommandModel implements mvc.Model {

    private final String itemName;

    public UseCommandModel(String itemName) {
        // Store item name.
        this.itemName = itemName == null ? "" : itemName;
    }

    @Override
    public void run() {
        // Nothing to run.
    }

    public String getItemName() {
        // Item name.
        return itemName;
    }
}

