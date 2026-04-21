package adventuretextui.commands.restart;

public class RestartCommandView implements mvc.View {

    private boolean visible = true;

    public void showRestarting() {
        // Tell the player we restart.
        if (!visible) return;
        System.out.println("Restarting the game...");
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
