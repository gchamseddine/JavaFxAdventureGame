package adventuretextui.commandmanagermvc.commandmanagermodel;

public interface Command {

    // Name typed by the player.
    String getName();

    // Run and return true to quit.
    boolean execute(String[] args);
}

