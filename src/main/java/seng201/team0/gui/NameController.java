/*package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import seng201.team0.services.NameService;
import seng201.team0.models.Name;

import java.io.IOException;

public class NameController {

    @FXML
    public Label ChooseANameLabel;
    @FXML
    public Button NameSubmitButton;
    @FXML
    private Label NameErrorLabel;

    @FXML
    private Button NameEnterButton;

    @FXML
    private TextField NameBox;

    private NameService nameService;
    private Name name = new Name();
    private String chosenName;
    private boolean valid = false;

    public void init(Stage stage) {
        nameService = new NameService();
    }

    @FXML
    public void OnNameEnterClicked() { // checks that name is valid. may want to change to only say what the specific problem is e.g. if it is too long or short say that or if it has special characters just mention that
        chosenName = NameBox.getText();
        valid = nameService.checkName(chosenName);
        if (valid) {
            NameErrorLabel.setText("Chosen name: " + chosenName);
        } else {
            NameErrorLabel.setText("Name must be between 3 and 15 characters inclusive and not contain any special characters");
        }



    }

    public void OnNameSubmitClicked() throws IOException { // if name is valid opens next window else prompts user for a valid name
        if (valid) {
            name.setName(chosenName);
            FXMLLoader season = new FXMLLoader();
            season.setLocation(getClass().getResource("/fxml/SelectASeasonLength.fxml"));
            Stage stage = new Stage();
            stage.setScene(new Scene(season.load()));
            stage.setTitle("Season Length");
            stage.show();
        } else {
            NameErrorLabel.setText("Please enter a valid name");
        }

    }
}


 */
