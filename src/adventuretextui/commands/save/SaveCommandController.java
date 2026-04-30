package adventuretextui.commands.save;

import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;
import oldgame.domain.location.Location;
import persistence.uiobjects.UiObjectPersistence;

import java.io.File;
import java.util.List;

public class SaveCommandController extends mvc.Controller {

    private final SaveCommandModel model;
    private final SaveCommandView view;

    public SaveCommandController(SaveCommandModel model, SaveCommandView view) {
        // On relie le modele et la vue (MVC).
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public SaveCommandModel getModel() {
        // Acces type au modele.
        return model;
    }

    @Override
    public SaveCommandView getView() {
        // Acces type a la vue.
        return view;
    }

    public void execute(HeroesController hero, List<Location> allLocations, String defaultFileName) {
        // Sauvegarde la partie courante sur le disque.
        if (hero == null) return;
        if (allLocations == null) return;

        String file = model.getFileName().isBlank() ? defaultFileName : model.getFileName();
        String abs = new File(file).getAbsolutePath();

        boolean ok = UiObjectPersistence.save(file, hero.getModel().domainHero(), allLocations);
        if (ok) view.showSaved(abs);
        else view.showSaveFailed(abs);
    }
}
