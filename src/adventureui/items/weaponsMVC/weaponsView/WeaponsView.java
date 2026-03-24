package adventureui.items.weaponsMVC.weaponsView;

import adventureui.items.itemView.ItemView;

public class WeaponsView extends ItemView {
    
    private final AttackView attackView;

    public WeaponsView(){
        super();

        this.attackView = new AttackView();

        getChildren().addAll(
            attackView
        );
    }

    public AttackView getAttackView(){
        return attackView;
    }
}
