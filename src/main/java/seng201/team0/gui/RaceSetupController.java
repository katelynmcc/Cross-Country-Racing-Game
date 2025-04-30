package seng201.team0.gui;

import seng201.team0.RaceManager;
import seng201.team0.models.Race;

public class RaceSetupController extends ScreenController {

    public RaceSetupController(RaceManager raceManager) { super(raceManager); }

    @Override
    protected String getFXMLFile() {
        return "/fxml/RaceSetupScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Race Setup";
    }
}
