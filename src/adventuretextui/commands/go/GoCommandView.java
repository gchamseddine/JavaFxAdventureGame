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
        System.out.print("This door needs a secret code. Enter code: ");
    }

    public void showBadCodeInput() {
        // Code was not a number.
        if (!visible) return;
        System.out.println("Code must be a number.");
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

