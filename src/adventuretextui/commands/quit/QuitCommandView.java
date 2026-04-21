package adventuretextui.commands.quit;

public class QuitCommandView implements mvc.View {

    private boolean visible = true;

    public void showBye() {
        // Exit message.
        if (!visible) return;
        System.out.println("Thanks for playing! See you next time.");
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

