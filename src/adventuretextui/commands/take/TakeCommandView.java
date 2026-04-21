package adventuretextui.commands.take;

public class TakeCommandView implements mvc.View {

    private boolean visible = true;

    public void showTakeWhat() {
        // Missing item name.
        if (!visible) return;
        System.out.println("Take what?");
    }

    public void showNoItem() {
        // Item not found.
        if (!visible) return;
        System.out.println("There is no such item here.");
    }

    public void showTaken(String itemName) {
        // Item picked.
        if (!visible) return;
        if (itemName == null || itemName.isBlank()) return;
        System.out.println("Taken: " + itemName);
    }

    @Override
    public void hide() {
        // Stop showing this view.
        visible = false;
    }

    @Override
    public void show() {
        // Start showing this view.
        visible = true;
    }
}

