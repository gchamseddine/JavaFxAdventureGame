package adventuretextui.commands.talk;

public class TalkCommandView implements mvc.View {

    private boolean visible = true;

    public void showTalkToWhom() {
        // Missing target.
        if (!visible) return;
        System.out.println("Talk to whom?");
    }

    public void showNoOne(String name) {
        // Npc not found.
        if (!visible) return;
        System.out.println("There is no one named " + name + " here.");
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

