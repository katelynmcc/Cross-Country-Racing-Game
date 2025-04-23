package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import seng201.team0.RaceManager;
import java.util.List;


public class UserSetupController extends ScreenController {


    @FXML
    private TextField nameField;
    @FXML
    private Slider seasonSlider;
    @FXML
    private Button easyButton;
    @FXML
    private Button normalButton;
    @FXML
    private Button hardButton;
    @FXML
    private Button continueButton;
    private int selectedDifficultyIndex = -1;
    private int selectedSeasonLength = -1; //not sure if this is needed?

    public UserSetupController(RaceManager raceManager) { super(raceManager); }

    private void onDifficultyButtonClicked(List<Button> difficultyButtons, int buttonIndex) {
        //outlines the selected button for user. Modified from @author seng201 teaching team
        selectedDifficultyIndex = buttonIndex;
        difficultyButtons.forEach(button -> {
            if (button == difficultyButtons.get(buttonIndex)) {
                //button.setStyle("-fx-background-color: #b3b3b3; -fx-background-radius: 5;");
                button.setStyle("-fx-border-color: black; -fx-border-radius: 5;");
            } else {
                button.setStyle("");
            }
        });
    }

    public void initialize() {
        //here we should put the checkers to make sure everything is as desired; e.g. nameChecker, season selection and difficulty selection
        List<Button> difficultyButtons = List.of(easyButton, normalButton, hardButton);
        for (int i = 0; i < difficultyButtons.size(); i++) {
            int buttonIndex = i; // variables used within lambdas must be final
            difficultyButtons.get(i).setOnAction(event -> onDifficultyButtonClicked(difficultyButtons, buttonIndex));
        }
        continueButton.setOnAction(event -> {onContinueClicked();});
    }

    public void onContinueClicked() {
        //needs to check that name is valid, season is chosen, and difficulty is selected -> if no have a pop-up?
        selectedSeasonLength = (int) seasonSlider.getValue();
        //-> if yes calls method in raceManager for moving to the next window, and pass along the name, season length and difficulty.
        getRaceManager().onUserSetupComplete(nameField.getText(), selectedSeasonLength, selectedDifficultyIndex);
    }

    @Override
    protected String getFXMLFile() {
        return "/fxml/UserSetupScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Setup Screen";
    }


}
