package adventuretextui.commands.take;

public class TakeCommandModel implements mvc.Model {

    private final String itemName;

    public TakeCommandModel(String itemName) {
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

