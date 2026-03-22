package adventureui.combatantsmvc.monstersmvc.monstersview;

import adventureui.combatantsmvc.combatantsview.CombatantView;

public class MonsterView extends CombatantView {

    private final MonsterXPRewardView xpRewardView;

    public MonsterView() {
        super();

        this.xpRewardView = new MonsterXPRewardView();
        getChildren().add(xpRewardView);
    }

    public MonsterXPRewardView getXpRewardView() {
        return xpRewardView;
    }
}