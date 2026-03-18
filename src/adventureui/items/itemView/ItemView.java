package adventureui.items.itemView;

import javafx.scene.layout.VBox;

public class ItemView extends VBox {

    private final NameView nameView = new NameView();
    private final DescriptionView descView = new DescriptionView();
    private final ItemImageView imageView = new ItemImageView();

    public ItemView(){
        setSpacing(5);
        getChildren().addAll(
            nameView,
            descView,
            imageView
        );
    }

    public NameView getNameView(){
        return nameView;
    }

    public DescriptionView getDescriptionView(){
        return descView;
    }

    public ItemImageView getImageView() {
        return imageView;
    }
}
