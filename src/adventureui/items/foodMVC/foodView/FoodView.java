package adventureui.items.foodMVC.foodView;

import adventureui.items.itemView.DescriptionView;
import adventureui.items.itemView.ItemImageView;
import adventureui.items.itemView.NameView;
import javafx.scene.layout.VBox;

public class FoodView extends VBox {

    private final NameView nameView = new NameView();
    private final DescriptionView descView = new DescriptionView();
    private final HealView healView = new HealView();
    private final ItemImageView imageView = new ItemImageView();

    public FoodView(){
        setSpacing(5);
        getChildren().addAll(
            nameView,
            imageView,
            descView,
            healView
        );
    }

    public NameView getNameView(){
        return nameView;
    }

    public DescriptionView getDescriptionView(){
        return descView;
    }
    
    public HealView getHealView(){
        return healView;
    }

    public ItemImageView getImageView() {
    return imageView;
    }
}
