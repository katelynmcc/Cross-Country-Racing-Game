package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import seng201.team0.RaceManager;

/**
 * Controller for the Starting Page of app; "WelcomeScreen.fxml"
 */

public class WelcomeController extends ScreenController {

    @FXML
    private Button startButton;
    //only attribute

    public WelcomeController(RaceManager raceManager) { super(raceManager); }

    public void onStartClicked() {
        // for now, exits out of app
        System.exit(0);
    }

    public String getFXMLFile() {
        return "WelcomeScreen.fxml";
    }

    public String getTitle() {
        return "Welcome!";
    }
}
