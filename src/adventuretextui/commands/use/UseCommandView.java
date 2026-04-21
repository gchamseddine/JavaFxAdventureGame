package adventuretextui.commands.use;

public class UseCommandView implements mvc.View {

    private boolean visible = true;

    public void showUseWhat() {
        // Missing item name.
        if (!visible) return;
        System.out.println("Use what?");
    }

    public void showNoItem() {
        // Item not in bag.
        if (!visible) return;
        System.out.println("You don’t have that item.");
    }

    public void showUsed(String itemName) {
        // Item used.
        if (!visible) return;
        if (itemName == null || itemName.isBlank()) return;
        System.out.println("Used: " + itemName);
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

