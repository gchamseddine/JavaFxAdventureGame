package adventuretextui.commands.go;

import adventuretextui.combatantsmvc.heroesmvc.heroescontroller.HeroesController;
import domain.location.Location;
import domain.location.exits.Exit;
import domain.location.exits.SecretCodeExit;

import java.util.Scanner;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class GoCommandController extends mvc.Controller {

    private final GoCommandModel model;
    private final GoCommandView view;

    public GoCommandController(GoCommandModel model, GoCommandView view) {
        // Connect model and view.
        super(model, view);
        this.model = model;
        this.view = view;
    }

    @Override
    public GoCommandModel getModel() {
        // Get the model.
        return model;
    }

    @Override
    public GoCommandView getView() {
        // Get the view.
        return view;
    }

    public void execute(HeroesController hero) {
        // Move using a direction, room name, or short typo match.
        if (hero == null) return;

        String target = model.getTarget();
        if (target == null || target.isBlank()) {
            view.showGoWhere();
            return;
        }

        Location loc = hero.getModel().getCurrentLocation();
        if (loc == null) {
            view.showNoRoom();
            return;
        }

        String norm = target.trim().toLowerCase();
        Exit exit = findExit(loc, norm);
        if (exit == null) {
            view.showNoExit(target);
            return;
        }

        if (exit instanceof SecretCodeExit sce && sce.needsCode()) {
            Integer code = model.getOptionalCode();
            if (code == null) {
                view.showNeedSecretCodeHint();
                String line = new Scanner(System.in).nextLine();
                try {
                    code = Integer.parseInt(line.trim());
                } catch (Exception e) {
                    view.showBadCodeInput();
                    return;
                }
            }
            if (!hero.tryUnlock(sce, code)) {
                return;
            }
        }

        boolean ok = hero.tryMove(exit);
        if (!ok) return;

        Location newLoc = hero.getModel().getCurrentLocation();
        view.showMoved(newLoc == null ? "None" : newLoc.getName());
        hero.render();
    }

    private static Exit findExit(Location loc, String norm) {
        // Find an exit by key, destination name, or small typo fix.
        Exit direct = loc.getExit(norm);
        if (direct != null) return direct;

        Map<String, Exit> exits = loc.getExits();
        if (exits == null) return null;

        Exit best = null;
        int bestDist = Integer.MAX_VALUE;
        for (Map.Entry<String, Exit> e : exits.entrySet()) {
            String k = e.getKey();
            if (k == null) continue;
            int d = levenshtein(k, norm);
            if (d < bestDist) {
                bestDist = d;
                best = e.getValue();
            }
        }
        if (bestDist <= 2 && best != null) return best;

        Set<Exit> seen = new HashSet<>();
        best = null;
        bestDist = Integer.MAX_VALUE;
        for (Exit ex : exits.values()) {
            if (ex == null || ex.getDestination() == null) continue;
            if (!seen.add(ex)) continue;
            String dest = ex.getDestination().getName() == null ? "" : ex.getDestination().getName().trim().toLowerCase();
            if (dest.isEmpty()) continue;
            int d = levenshtein(dest, norm);
            if (d < bestDist) {
                bestDist = d;
                best = ex;
            }
        }
        if (bestDist <= 2 && best != null) return best;

        return null;
    }

    private static int levenshtein(String a, String b) {
        // Small edit distance helper.
        if (a == null) a = "";
        if (b == null) b = "";
        int n = a.length();
        int m = b.length();
        int[] prev = new int[m + 1];
        int[] cur = new int[m + 1];
        for (int j = 0; j <= m; j++) prev[j] = j;
        for (int i = 1; i <= n; i++) {
            cur[0] = i;
            char ca = a.charAt(i - 1);
            for (int j = 1; j <= m; j++) {
                int cost = ca == b.charAt(j - 1) ? 0 : 1;
                cur[j] = Math.min(
                        Math.min(cur[j - 1] + 1, prev[j] + 1),
                        prev[j - 1] + cost
                );
            }
            int[] tmp = prev;
            prev = cur;
            cur = tmp;
        }
        return prev[m];
    }
}
