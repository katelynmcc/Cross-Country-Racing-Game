package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import seng201.team0.RaceManager;
import seng201.team0.services.NameService;

public class CarSetupController extends ScreenController {

    @FXML
    private Label greetingLabel;
    private final String name = getRaceManager().getName();


    CarSetupController(RaceManager raceManager) { super(raceManager); }

    private void initialize() {
        greetingLabel.setText( NameService.capitalizeName(name) + ", choose you car!");
    }

    @Override
    protected String getFXMLFile() {
        return "/fxml/CarSetupScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Choose your Car!";
    }

}
