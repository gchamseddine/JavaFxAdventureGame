package adventuretextui.commands.quit;

public class QuitCommandController extends mvc.Controller {

    private final QuitCommandModel model;
    private final QuitCommandView view;

    public QuitCommandController(QuitCommandModel model, QuitCommandView view) {
        // Liaison MVC : modele + vue.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public QuitCommandModel getModel() {
        // Acces type au modele.
        return model;
    }

    @Override
    public QuitCommandView getView() {
        // Acces type a la vue.
        return view;
    }

    public boolean execute() {
        // Affiche un message, puis renvoie true pour arreter la boucle.
        view.showBye();
        return true;
    }
}

