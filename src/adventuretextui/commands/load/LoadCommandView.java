package adventuretextui.commands.load;

public class LoadCommandView implements mvc.View {

    private boolean visible = true;

    public void showNoSave() {
        // No save file.
        if (!visible) return;
        System.out.println("No save found.");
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

