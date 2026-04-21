package adventuretextui.commands.attack;

public class AttackCommandView implements mvc.View {

    private boolean visible = true;

    public void showAttackWho() {
        // Ask for a target.
        if (!visible) return;
        System.out.println("Attack who?");
    }

    public void showNoMonster() {
        // No target found.
        if (!visible) return;
        System.out.println("There is no such monster here!");
    }

    public void showCombatStart(String heroName, String monsterName) {
        // Start message.
        if (!visible) return;
        System.out.println("Combat begins between " + heroName + " and " + monsterName + "!");
    }

    public void showNewRound() {
        // Round title.
        if (!visible) return;
        System.out.println("\nNew Round");
    }

    public void showRoundStatus() {
        // Status header for the round.
        if (!visible) return;
        System.out.println("Status:");
    }

    public void showMonsterDefeated(String name) {
        // Monster death message.
        if (!visible) return;
        System.out.println(name + " has been defeated!");
    }

    public void showHeroDefeated(String name) {
        // Hero death message.
        if (!visible) return;
        System.out.println(name + " has been slain...");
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

