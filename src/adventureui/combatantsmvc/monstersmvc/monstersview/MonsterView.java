package adventureui.combatantsmvc.monstersmvc.monstersview;

import adventureui.combatantsmvc.combatantsview.BaseAttackView;
import adventureui.combatantsmvc.combatantsview.CombatantImageView;
import adventureui.combatantsmvc.combatantsview.HealthBarView;
import adventureui.combatantsmvc.combatantsview.NameView;
import javafx.scene.layout.VBox;

public class MonsterView extends VBox {

    private final CombatantImageView imageView = new CombatantImageView();
    private final NameView nameView = new NameView();
    private final HealthBarView healthBarView = new HealthBarView();
    private final BaseAttackView attackView = new BaseAttackView();

    private final MonsterXPRewardView xpRewardView = new MonsterXPRewardView();

    public MonsterView() {
        setSpacing(10);
        getChildren().addAll(
                imageView,
                nameView,
                healthBarView,
                attackView,
                xpRewardView
        );
    }

    public CombatantImageView getImageView() { return imageView; }
    public NameView getNameView() { return nameView; }
    public HealthBarView getHealthBarView() { return healthBarView; }
    public BaseAttackView getAttackView() { return attackView; }

    public MonsterXPRewardView getXpRewardView() { return xpRewardView; }
}