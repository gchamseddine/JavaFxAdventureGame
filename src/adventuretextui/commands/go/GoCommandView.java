package adventuretextui.commands.go;

public class GoCommandView implements mvc.View {

    private boolean visible = true;

    public void showGoWhere() {
        // Missing direction.
        if (!visible) return;
        System.out.println("Go where?");
    }

    public void showNoRoom() {
        // No current room.
        if (!visible) return;
        System.out.println("No room.");
    }

    public void showNoExit(String dir) {
        // Exit not found.
        if (!visible) return;
        System.out.println("No exit " + dir + ".");
    }

    public void showNeedSecretCodeHint() {
        // Coded door needs a code.
        if (!visible) return;
        System.out.println("That exit needs a secret code. Try: go <place-or-direction> <code>");
    }

    public void showMoved(String roomName) {
        // Move success.
        if (!visible) return;
        System.out.println("Moved to: " + roomName);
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

