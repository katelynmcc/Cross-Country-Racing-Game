package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import seng201.team0.RaceManager;

import java.io.IOException;

/**
 * Controller for the Starting Page of app; "WelcomeScreen.fxml"
 */

public class WelcomeController extends ScreenController {

    @FXML
    private Button startButton;
    //only attribute

    public WelcomeController(RaceManager raceManager) { super(raceManager); }

    @FXML
    public void onStartClicked() throws IOException {
        getRaceManager().onGameStart();
    }

    public String getFXMLFile() {
        return "/fxml/WelcomeScreen.fxml";
    }

    public String getTitle() {
        return "Start Page";
    }
}
