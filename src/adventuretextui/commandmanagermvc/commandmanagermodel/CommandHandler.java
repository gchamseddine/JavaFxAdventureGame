package adventuretextui.commandmanagermvc.commandmanagermodel;

public interface CommandHandler {

    // Handle a command and return true to quit.
    boolean handle(String[] args);
}

