package adventuretextui.combatantsmvc.combatantsview;


public class CombatantView implements mvc.View {

    protected boolean visible = true;

    public void render(String name, int hp, int maxHp, int attack) {
        // Print one simple status line.
        if (!visible) return;
        System.out.printf("%s | HP %d/%d | ATK %d%n", name, hp, maxHp, attack);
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

