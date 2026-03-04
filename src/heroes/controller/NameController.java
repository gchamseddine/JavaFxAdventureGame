package heroes.controller;

import heroes.model.HeroesModel;
import heroes.view.NameView;

public class NameController {

    private final HeroesModel model;
    private final NameView view;

    public NameController(HeroesModel model, NameView view) {
        this.model = model;
        this.view = view;

        view.textProperty().bind(model.nameProperty());
    }
}