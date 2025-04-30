package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import seng201.team0.RaceManager;
import seng201.team0.models.Race;

public class RaceSetupController extends ScreenController {

    @FXML
    private Button backButton;

    private void onBackClicked() {
        getRaceManager().onReturnToMainRequested();
    }

    public RaceSetupController(RaceManager raceManager) { super(raceManager); }

    public void initialize() {
        backButton.setOnAction(event -> onBackClicked());
    }

    @Override
    protected String getFXMLFile() {
        return "/fxml/RaceSetupScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Race Setup";
    }
}
