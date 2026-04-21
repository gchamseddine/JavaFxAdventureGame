package adventureui.combatantsmvc.combatantsview;

import javafx.scene.layout.VBox;
import mvc.View;

public abstract class CombatantView extends VBox implements View {

    protected final CombatantImageView imageView;
    protected final NameView nameView;
    protected final HealthBarView healthBarView;
    protected final BaseAttackView attackView;

    protected CombatantView() {
        this.imageView = new CombatantImageView();
        this.nameView = new NameView();
        this.healthBarView = new HealthBarView();
        this.attackView = new BaseAttackView();

        setSpacing(10);
        getChildren().addAll(
            nameView,
            imageView,
            healthBarView,
            attackView
        );
    }

    public CombatantImageView getImageView() {
        return imageView;
    }

    public NameView getNameView() {
        return nameView;
    }

    public HealthBarView getHealthBarView() {
        return healthBarView;
    }

    public BaseAttackView getAttackView() {
        return attackView;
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