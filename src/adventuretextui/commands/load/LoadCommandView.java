package adventuretextui.commands.load;

public class LoadCommandView implements mvc.View {

    private boolean visible = true;

    public void showNoSave() {
        // No save file.
        if (!visible) return;
        System.out.println("No save found. Use 'save' first, or pass the full path to 'load'.");
    }

    public void showLookingForSave(String absolutePath) {
        // Print where we look for the file.
        if (!visible) return;
        System.out.println("Looking for save at: " + absolutePath);
    }

    public void showLoadFailed(String reason) {
        // Load failed for a reason.
        if (!visible) return;
        System.out.println("Load failed: " + reason);
    }

    public void showLoadedHero(String name, int level, int hp, int maxHp, String room) {
        // Loaded hero summary.
        if (!visible) return;
        System.out.printf("Loaded hero: %s (Lvl %d) HP %d/%d Room: %s%n", name, level, hp, maxHp, room);
    }

    @Override
    public void hide() {
        // Stop showing view.
        visible = false;
    }

    @Override
    public void show() {
        // Start showing view.
        visible = true;
    }
}

