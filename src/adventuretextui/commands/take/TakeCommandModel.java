package adventuretextui.commands.take;

public class TakeCommandModel implements mvc.Model {

    private final String itemName;

    public TakeCommandModel(String itemName) {
        // Stocke le nom de l'objet.
        this.itemName = itemName == null ? "" : itemName;
    }

    @Override
    public void run() {
        // Rien a lancer.
    }

    public String getItemName() {
        // Nom de l'objet.
        return itemName;
    }
}

