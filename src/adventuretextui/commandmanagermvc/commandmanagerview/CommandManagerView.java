package adventuretextui.commandmanagermvc.commandmanagerview;

public class CommandManagerView implements mvc.View {

    private boolean visible = true;

    public void showBanner() {
        // Start text.
        if (!visible) return;
        System.out.println("Text MVC test. Type 'help' for commands.");
    }

    public void showPrompt() {
        // Prompt.
        if (!visible) return;
        System.out.print("> ");
    }

    public void showUnknownCommand() {
        // Unknown command.
        if (!visible) return;
        System.out.println("Unknown command.");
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

