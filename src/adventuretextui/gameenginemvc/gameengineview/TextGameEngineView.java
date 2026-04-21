package adventuretextui.gameenginemvc.gameengineview;

public class TextGameEngineView implements mvc.View {

    private boolean visible = true;

    public void showBanner() {
        // Start message.
        if (!visible) return;
        System.out.println("Welcome to the Adventure Jungle Game!");
        System.out.println("Type 'help' to see available commands.");
        System.out.println();
    }

    public void showRestartSession() {
        // New session after restart.
        if (!visible) return;
        System.out.println();
        System.out.println("New game session.");
        System.out.println();
    }

    public void showHeroChoice() {
        // Ask the player to pick a hero.
        if (!visible) return;
        System.out.println("Choose your hero type:");
        System.out.println("1) Warrior");
        System.out.println("2) Mage");
        System.out.println("3) Assassin");
        System.out.print("> ");
    }

    public void showInvalidHeroChoice() {
        // Invalid hero selection.
        if (!visible) return;
        System.out.println("Invalid choice. Default hero: Warrior.");
    }

    public void showHeroChosen(String heroName, String roomName) {
        // Confirm chosen hero.
        if (!visible) return;
        System.out.println();
        System.out.println("Starting in: " + roomName);
        System.out.println("Good luck, " + heroName + "!");
        System.out.println();
    }

    public void showQuitSave(String absolutePath, boolean ok) {
        // Auto-save when quitting.
        if (!visible) return;
        if (ok) System.out.println("Game saved to: " + absolutePath);
        else System.out.println("Could not save game to: " + absolutePath);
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

