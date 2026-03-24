package adventureui.items.foodMVC.foodView;

import adventureui.items.itemView.ItemView;

public class FoodView extends ItemView {

    private final HealView healView;

    public FoodView(){
        super();

        this.healView = new HealView();

        getChildren().addAll(
            healView
        );
    }
    
    public HealView getHealView(){
        return healView;
    }

}
