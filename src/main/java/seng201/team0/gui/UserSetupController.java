package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import seng201.team0.RaceManager;
import seng201.team0.models.Difficulty;
import seng201.team0.services.NameService;

import java.util.List;


/**
 * The controller class for the UserSetup screen, manages the different elements of the screen and links it with necessary behaviours
 *
 * @author Hannah
 */
public class UserSetupController extends ScreenController {

    /// FXML elements of screen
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
    @FXML
    private Label nameErrorLabel;
    @FXML
    private Label seasonErrorLabel;
    @FXML
    private Label difficultyErrorLabel;
    /// the selected difficulty represented as an index i.e. 0 = easy, 1 = normal, 2 = hard
    private int selectedDifficultyIndex = -1;
    /// the selected season length, how many race the player wants to compete in
    private int selectedSeasonLength = 5; //not sure if this is needed?

    /**
     * Constructs the controller and links it with the race manager
     *
     * @param raceManager - the games hub of player and game flow information
     */
    public UserSetupController(RaceManager raceManager) { super(raceManager); }

    /**
     * sets the selected difficulty index as the button clicked in a list of buttons, and changes visuals to align with selection
     *
     * @param difficultyButtons list of difficulty buttons
     * @param buttonIndex selected button in the list of Buttons
     */
    private void onDifficultyButtonClicked(List<Button> difficultyButtons, int buttonIndex) {
        selectedDifficultyIndex = buttonIndex;
        difficultyErrorLabel.setText("");
        difficultyButtons.forEach(button -> {
            if (button == difficultyButtons.get(buttonIndex)) {
                button.setStyle("-fx-border-color: black; -fx-border-radius: 3; -fx-background-color: yellowgreen;");
            } else {
                button.setStyle("-fx-background-color: white;");
            }
        });
    }

    /**
     * updates the selected season length to the new slider value
     *
     * @param newValue the new value of the slider
     */
    private void onSeasonSliderClicked(int newValue) {
        selectedSeasonLength = newValue;
    }

    /**
     * checks text entered into the {@link TextField} to make sure it is a valid name
     */
    private void onTextEntered() {
        if (NameService.checkName(nameField.getText())) {
            nameErrorLabel.setText("");
            nameField.setStyle("-fx-border-color: darkkhaki");
        } else {
            nameErrorLabel.setText("Name must be between 3-15 characters and not contain any special characters");
            nameField.setStyle("-fx-border-color: red;");
        }
    }

    /**
     * groups related buttons together and links buttons to their behaviours, sets up listeners
     */
    public void initialize() {
        List<Button> difficultyButtons = List.of(easyButton, normalButton, hardButton);
        for (int i = 0; i < difficultyButtons.size(); i++) {
            int buttonIndex = i;
            difficultyButtons.get(i).setOnAction(event -> onDifficultyButtonClicked(difficultyButtons, buttonIndex));
        }
        seasonSlider.valueProperty().addListener((observable, oldValue, newValue) ->
                onSeasonSliderClicked(newValue.intValue()));
        continueButton.setOnAction(event -> onContinueClicked());
        nameField.setOnKeyPressed( event -> {
            if( event.getCode() == KeyCode.ENTER ) {
                onTextEntered();
            }
        } );
    }

    /**
     * checks whether the user has entered all the necessary and correct information, and if yes,
     * asks the race manager to prepare and set up the car setup screen
     */
    public void onContinueClicked() {
        Difficulty.setDifficulty(selectedDifficultyIndex);
        String name = nameField.getText();
        if ((NameService.checkName(name)) & (selectedSeasonLength >= 5) & (selectedDifficultyIndex != -1)) {
            //-> if yes calls method in raceManager for moving to the next window, and pass along the name, season length and difficulty.
            getRaceManager().onUserSetupComplete(nameField.getText(), selectedSeasonLength, selectedDifficultyIndex);
        } else { //needs to check that name is valid, season is chosen, and difficulty is selected -> if no have a pop-up?
            onTextEntered();
            if (selectedDifficultyIndex == -1) {
                difficultyErrorLabel.setText("You must choose a difficulty to play!");
                easyButton.setStyle("-fx-border-color: red;-fx-border-radius: 3");
                normalButton.setStyle("-fx-border-color: red; -fx-border-radius: 3");
                hardButton.setStyle("-fx-border-color: red; -fx-border-radius: 3");
            }
        }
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
