package adventureui.items.itemView;

import javafx.scene.layout.VBox;
import mvc.View;

public abstract class ItemView extends VBox implements View {

    protected final NameView nameView;
    protected final DescriptionView descView;
    protected final ItemImageView imageView;

    public ItemView(){
        this.nameView = new NameView();
        this.descView = new DescriptionView();
        this.imageView = new ItemImageView();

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

    @Override
    public void hide() {
        setVisible(false);
        setManaged(false);
    }

    @Override
    public void show() {
        setVisible(true);
        setManaged(true);
    }
}
