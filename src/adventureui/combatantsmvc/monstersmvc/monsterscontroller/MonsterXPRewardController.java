package adventureui.combatantsmvc.monstersmvc.monsterscontroller;


import adventureui.combatantsmvc.monstersmvc.monstersmodel.MonstersModel;
import adventureui.combatantsmvc.monstersmvc.monstersview.MonsterXPRewardView;
import javafx.beans.binding.Bindings;

public class MonsterXPRewardController {

    public MonsterXPRewardController(MonstersModel model, MonsterXPRewardView view) {
        view.textProperty().bind(
                Bindings.format("XP Reward: %d", model.xpRewardProperty())
        );
    }
}