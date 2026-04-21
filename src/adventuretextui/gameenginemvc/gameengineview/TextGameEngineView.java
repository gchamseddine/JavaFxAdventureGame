package adventuretextui.gameenginemvc.gameengineview;

public class TextGameEngineView implements mvc.View {

    private boolean visible = true;

    public void showBanner() {
        // Start message.
        if (!visible) return;
        System.out.println("Text MVC game.");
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

