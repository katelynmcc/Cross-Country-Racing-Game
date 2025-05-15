package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import seng201.team0.RaceManager;
import seng201.team0.models.Car;
import seng201.team0.models.Difficulty;
import seng201.team0.models.Part;
import seng201.team0.models.Race;
import seng201.team0.services.NameService;

import java.util.ArrayList;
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
    @FXML
    private Label nameErrorLabel;
    @FXML
    private Label seasonErrorLabel;
    @FXML
    private Label difficultyErrorLabel;
    private int selectedDifficultyIndex = -1;
    private int selectedSeasonLength = -1; //not sure if this is needed?
    private final List<Race> defaultRaces = new ArrayList<>();
    private final List<Car> defaultCars = new ArrayList<>();
    private List<Part> ownedParts;
    private final List<Part> defaultParts = new ArrayList<>();

    public UserSetupController(RaceManager raceManager) { super(raceManager); }

    private void onDifficultyButtonClicked(List<Button> difficultyButtons, int buttonIndex) {
        //outlines the selected button for user. Modified from @author seng201 teaching team
        selectedDifficultyIndex = buttonIndex;
        difficultyErrorLabel.setText("");
        difficultyButtons.forEach(button -> {
            if (button == difficultyButtons.get(buttonIndex)) {
                //button.setStyle("-fx-background-color: #b3b3b3; -fx-background-radius: 5;");
                button.setStyle("-fx-border-color: black; -fx-border-radius: 3; -fx-background-color: yellowgreen;");
            } else {
                button.setStyle("-fx-background-color: white;");
            }
        });
    }

    private void onSeasonSliderClicked(int newValue) {
        selectedSeasonLength = newValue;
        seasonSlider.setStyle("");
        seasonErrorLabel.setText("");
    }

    private void onTextEntered() {
        if (NameService.checkName(nameField.getText())) {
            nameErrorLabel.setText("");
            nameField.setStyle("-fx-border-color: darkkhaki");
        } else {
            nameErrorLabel.setText("Name must be between 3-15 characters and not contain any special characters");
            nameField.setStyle("-fx-border-color: red;");
        }
    }

    public void initialize() {
        List<Button> difficultyButtons = List.of(easyButton, normalButton, hardButton);
        for (int i = 0; i < difficultyButtons.size(); i++) {
            int buttonIndex = i; // variables used within lambdas must be final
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

    public void onContinueClicked() {
        //here we should put the checkers to make sure everything is as desired; e.g. nameChecker, season selection and difficulty selection
 //       selectedSeasonLength = (int) seasonSlider.getValue();
        Difficulty.setDifficulty(selectedDifficultyIndex);
        String name = nameField.getText();
        if ((NameService.checkName(name)) & (selectedSeasonLength >= 5) & (selectedDifficultyIndex != -1)) {
            //-> if yes calls method in raceManager for moving to the next window, and pass along the name, season length and difficulty.
            getRaceManager().onUserSetupComplete(nameField.getText(), selectedSeasonLength, selectedDifficultyIndex);
        } else { //needs to check that name is valid, season is chosen, and difficulty is selected -> if no have a pop-up?
            onTextEntered();
            if (selectedSeasonLength < 5) {
                seasonSlider.setStyle("-fx-border-color: red;");
                seasonErrorLabel.setText("You must choose a season length to play!");
            }
            if (selectedDifficultyIndex == -1) {
                difficultyErrorLabel.setText("You must choose a difficulty to play!");
                easyButton.setStyle("-fx-border-color: red;-fx-border-radius: 3");
                normalButton.setStyle("-fx-border-color: red; -fx-border-radius: 3");
                hardButton.setStyle("-fx-border-color: red; -fx-border-radius: 3");
            }

        }

        /*
        defaultCars.addAll(List.of(new Car("Toyota MR2"), new Car("Mazda Miata"), new Car("Jeep Cherokee"),
                new Car("Chevrolet Camaro"), new Car("Ferrari F40"), new Car("Ford Mustang")));
        defaultParts.addAll(List.of(new Part("Suspension", "reliability", .2),   // needs to be able to handle different data types also may need different print statements that include units.
                new Part("Fuel Tank", "fuel economy", 100),
                new Part("Turbo Boost", "top speed", 60),
                new Part("Tires", "handling", 1)));
         */
        //need to create a default list of parts, cars, and races.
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
