package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

/**
 * Controller for the Starting Page of app; "WelcomeScreen.fxml"
 */

public class WelcomeController {

    @FXML
    private Button startButton;
    //only attribute

    public void onStartClicked() {
        // for now, exits out of app
        System.exit(0);
    }
}
