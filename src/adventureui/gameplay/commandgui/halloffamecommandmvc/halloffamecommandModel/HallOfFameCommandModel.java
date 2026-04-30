package adventureui.gameplay.commandgui.halloffamecommandmvc.halloffamecommandModel;

import adventureui.gameplay.commandgui.MyCommand;
import persistence.halloffame.HallEntry;
import persistence.halloffame.HallOfFamePersistence;

import java.util.List;

public class HallOfFameCommandModel implements MyCommand {

    private List<HallEntry> entries;

    @Override
    public void run() {
        entries = HallOfFamePersistence.load();
    }

    public List<HallEntry> getEntries() {
        return entries;
    }
}